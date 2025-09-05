package com.tss.jpa.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class StudentResponseWithCourseDto {
	private String firstName;

	private String lastName;

	private String email;

	private int age;
	
	private List<CourseResponseDto> courses;
 
}
