package com.example.StudentManagement.repository;

import com.example.StudentManagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Custom query methods
    List<Student> findByNameContainingIgnoreCase(String name);
    List<Student> findByMajor(String major);
    List<Student> findByGradeGreaterThanEqual(Double grade);
    List<Student> findByGradeLessThan(Double grade);
    List<Student> findByMajorAndGradeLessThan(String major, Double grade);
    
    // Custom JPQL query for grade range
    @Query("SELECT s FROM Student s WHERE s.grade BETWEEN :minGrade AND :maxGrade ORDER BY s.grade DESC")
    List<Student> findStudentsByGradeRange(@Param("minGrade") Double minGrade, 
                                          @Param("maxGrade") Double maxGrade);
    
    // Custom update query for bulk grade updates
    @Modifying
    @Query("UPDATE Student s SET s.grade = s.grade + :increment WHERE s.major = :major AND s.grade < :threshold")
    int updateGradesForMajor(@Param("major") String major, 
                            @Param("threshold") Double threshold, 
                            @Param("increment") Double increment);
    
    // Native SQL query example
    @Query(value = "SELECT * FROM student WHERE name LIKE CONCAT('%', :name, '%') ORDER BY grade DESC", 
    	       nativeQuery = true)
    	List<Student> findStudentsByNameNative(@Param("name") String name);
}