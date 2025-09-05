package com.tss.jpa.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseResponseDto {
	
	private int courseId;
	private String courseName;
	
	
	private int duration;
	
	
	private double fees;
}

