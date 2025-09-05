package com.tss.jpa.service;

import com.tss.jpa.dto.CourseRequestDto;
import com.tss.jpa.dto.CourseResponseDto;
import com.tss.jpa.dto.InstructorResponseDto;
import com.tss.jpa.dto.MultipleStudentAssignmentDto;
import com.tss.jpa.dto.StudentResponseWithCourseDto;

public interface CourseService {
	CourseResponseDto addNewCourse(CourseRequestDto dto);
	
	CourseResponseDto assignInstructor(long courseId, long instructorId);
	
	InstructorResponseDto readAllInstructorOfCourse(long courseId);
	
	CourseResponseDto updateCourseFee(long courseId, double fees);
	
	StudentResponseWithCourseDto assignStudent(long courseId, int studentId);
	
	CourseResponseDto assignMultipleStudent(long courseId, MultipleStudentAssignmentDto dto);
}
