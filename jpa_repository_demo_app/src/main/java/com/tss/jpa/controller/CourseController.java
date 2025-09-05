package com.tss.jpa.controller;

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

import com.tss.jpa.dto.CourseRequestDto;
import com.tss.jpa.dto.CourseResponseDto;
import com.tss.jpa.dto.InstructorResponseDto;
import com.tss.jpa.dto.MultipleStudentAssignmentDto;
import com.tss.jpa.dto.StudentResponseWithCourseDto;
import com.tss.jpa.service.CourseService;

@RestController
@RequestMapping("/studentapp")
public class CourseController {

	@Autowired
	private CourseService courseService;

	@PostMapping("/courses")
	public ResponseEntity<CourseResponseDto> addNewCourse(@RequestBody CourseRequestDto dto) {
		CourseResponseDto response = courseService.addNewCourse(dto);

		return ResponseEntity.ok(response);
	}

	@PutMapping("/courses/{courseId}/instructors")
	public ResponseEntity<CourseResponseDto> assignInstructor(@PathVariable long courseId,
			@RequestParam long instructorId) {
		CourseResponseDto response = courseService.assignInstructor(courseId, instructorId);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/courses/{courseId}/instructors")
	public ResponseEntity<InstructorResponseDto> readAllInstructorOfCourse(@PathVariable long courseId) {
		return ResponseEntity.ok(courseService.readAllInstructorOfCourse(courseId));
	}

	@PutMapping("/courses/{courseId}")
	public ResponseEntity<CourseResponseDto> updateCourseFees(@PathVariable long courseId, @RequestParam double fees) {
		return ResponseEntity.ok(courseService.updateCourseFee(courseId, fees));
	}

	@PutMapping("/courses/{courseId}/students")
	public ResponseEntity<StudentResponseWithCourseDto> assignStudent(@PathVariable long courseId,
			@RequestParam int studentId) {
		return ResponseEntity.ok(courseService.assignStudent(courseId, studentId));
	}

	@PutMapping("/courses/{courseId}/students/assign")
	public ResponseEntity<CourseResponseDto> assignMultipleStudents(@PathVariable long courseId,
			@RequestBody MultipleStudentAssignmentDto dto) {
		return ResponseEntity.ok(courseService.assignMultipleStudent(courseId, dto));
	}
}
