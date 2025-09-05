package com.tss.jpa.service;

import java.util.List;

import com.tss.jpa.dto.CourseResponseDto;
import com.tss.jpa.dto.InstructorRequestDto;
import com.tss.jpa.dto.InstructorResponseDto;
import com.tss.jpa.dto.InstructorWithCoursesResponseDto;
import com.tss.jpa.dto.MultipleCourseAssignmentDto;

public interface InstructorService {
	
	InstructorResponseDto addNewIntructor(InstructorRequestDto dto);
	
	InstructorResponseDto assignCourse(long instructorId, long courseId);
	
	List<InstructorResponseDto> readAllInstructor();
	
	List<CourseResponseDto> readAllCoursesOfId(long instructorId);
	
	
	InstructorWithCoursesResponseDto assignMultipleCourses(long instructorId, MultipleCourseAssignmentDto dto);

	InstructorWithCoursesResponseDto removeCourse(long instructorId, long courseId);

}
