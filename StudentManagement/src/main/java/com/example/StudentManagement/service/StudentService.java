package com.example.StudentManagement.service;

import com.example.StudentManagement.model.Student;
import com.example.StudentManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    // CRUD operations
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    // Business logic methods
    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findByMajor(major);
    }
    
    public List<Student> getExcellentStudents() {
        return studentRepository.findByGradeGreaterThanEqual(85.0);
    }
    
    public List<Student> getPassingStudents() {
        return studentRepository.findByGradeGreaterThanEqual(60.0);
    }
    
    public List<Student> getFailingStudents() {
        return studentRepository.findByGradeLessThan(60.0);
    }
    
    public List<Student> getStudentsByGradeRange(Double minGrade, Double maxGrade) {
        return studentRepository.findStudentsByGradeRange(minGrade, maxGrade);
    }
    
    @Transactional
    public int updateGradesForMajor(String major, Double threshold, Double increment) {
        return studentRepository.updateGradesForMajor(major, threshold, increment);
    }
    
    public List<Student> searchStudentsByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
    
    public long getTotalStudents() {
        return studentRepository.count();
    }
    
    public double getAverageGrade() {
        List<Student> students = studentRepository.findAll();
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }
    
    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(studentDetails.getName());
            student.setMajor(studentDetails.getMajor());
            student.setGrade(studentDetails.getGrade());
            return studentRepository.save(student);
        }
        return null;
    }
}