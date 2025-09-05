package com.tss.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tss.jpa.dto.AddressRequestDto;
import com.tss.jpa.dto.CourseResponseDto;
import com.tss.jpa.dto.StudentRequestDto;
import com.tss.jpa.dto.StudentResponseDto;
import com.tss.jpa.dto.StudentResponsePage;
import com.tss.jpa.dto.StudentResponseWithCourseDto;
import com.tss.jpa.entity.Student;
import com.tss.jpa.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/studentapp")
public class StudentController {

	@Autowired
	private StudentService studentService;

	// ✅ Get all students with pagination
	@GetMapping("/students")
	public ResponseEntity<StudentResponsePage> readAllStudents(@RequestParam(defaultValue = "5") int pageSize,
			@RequestParam(defaultValue = "0") int pageNo) {

		StudentResponsePage students = studentService.readAllStudents(pageSize, pageNo);
		return ResponseEntity.ok(students);
	}

	// ✅ Add new student
	@PostMapping("/students")
	public ResponseEntity<StudentResponseDto> addNewStudent(@Valid @RequestBody StudentRequestDto student) {
		return ResponseEntity.ok().header("author", "Harshad").body(studentService.addNewStudent(student));
	}

	// ✅ Get student entity by ID (returns full entity)
	@GetMapping("/students/entity")
	public ResponseEntity<Student> readStudentById(@RequestParam int studentId) {
		Student student = studentService.readStudentById(studentId);
		return ResponseEntity.ok(student);
	}

	// ✅ Get student response DTO by ID
	@GetMapping("/students/dto")
	public ResponseEntity<StudentResponseDto> readStudentDtoById(@RequestParam int studentId) {
		StudentResponseDto studentDto = studentService.readStudentDtoById(studentId);
		return ResponseEntity.ok(studentDto);
	}

	// ✅ Update student address using POST + request param
	@PostMapping("/students/address")
	public ResponseEntity<StudentResponseDto> updateStudentAddress(@RequestParam int studentId,
			@Valid @RequestBody AddressRequestDto addressDto) {

		StudentResponseDto updatedStudent = studentService.updateStudentAddress(studentId, addressDto);
		return ResponseEntity.ok(updatedStudent);
	}

	@PutMapping("/students/{studentId}/courses")
	public ResponseEntity<StudentResponseWithCourseDto> assignCourse(@PathVariable int studentId, @RequestParam long courseId) {
		return ResponseEntity.ok(studentService.assignCourse(studentId, courseId));
	}
	
	@GetMapping("/students/{studentId}")
	public ResponseEntity<List<CourseResponseDto>> readAllCourses(@PathVariable int studentId)
	{
		return ResponseEntity.ok(studentService.readAllCourseOfStudent(studentId));
	}
}
