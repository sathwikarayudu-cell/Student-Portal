package com.Student.portol.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Student.portol.Entity.Student;
import com.Student.portol.repository.StudentRepository;


	@Service
	public class StudentService {

	    @Autowired
	    private StudentRepository studentRepository;

	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	    public Optional<Student> getStudentById(Long id) {
	        return studentRepository.findById(id);
	    }

	    public Student createStudent(Student student) {
	        return studentRepository.save(student);
	    }

	    public Student updateStudent(Long id, Student updatedStudent) {
	        return studentRepository.findById(id).map(student -> {
	            student.setName(updatedStudent.getName());
	            student.setEmail(updatedStudent.getEmail());
	            student.setCourse(updatedStudent.getCourse());
	            return studentRepository.save(student);
	        }).orElse(null);
	    }

	    public void deleteStudent(Long id) {
	        studentRepository.deleteById(id);
	    }
	}



