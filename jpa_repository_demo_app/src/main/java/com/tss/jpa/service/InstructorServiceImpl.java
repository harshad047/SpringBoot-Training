package com.tss.jpa.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tss.jpa.dto.CourseResponseDto;
import com.tss.jpa.dto.InstructorRequestDto;
import com.tss.jpa.dto.InstructorResponseDto;
import com.tss.jpa.dto.InstructorWithCoursesResponseDto;
import com.tss.jpa.dto.MultipleCourseAssignmentDto;
import com.tss.jpa.entity.Course;
import com.tss.jpa.entity.Instructor;
import com.tss.jpa.exception.StudentApiException;
import com.tss.jpa.repository.CourseRepository;
import com.tss.jpa.repository.InstructorRepository;

@Service
public class InstructorServiceImpl implements InstructorService {

	@Autowired
	private InstructorRepository instructorRepo;

	@Autowired
	private CourseRepository courseRepo;

	@Autowired
	private ModelMapper mapper;

	@Override
	public InstructorResponseDto addNewIntructor(InstructorRequestDto dto) {

		Instructor instructor = mapper.map(dto, Instructor.class);
		Instructor dbInstructor = instructorRepo.save(instructor);

		return mapper.map(dbInstructor, InstructorResponseDto.class);
	}

	@Override
	public InstructorResponseDto assignCourse(long instructorId, long courseId) {

		Instructor instructor = instructorRepo.findById(instructorId)
				.orElseThrow(() -> new StudentApiException("Instructor not found with id: " + instructorId));

		List<Course> dbCourses = instructor.getCourse();

		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new StudentApiException("Course not found with id: " + courseId));

		course.setInstructor(instructor);

		courseRepo.save(course);
		;

		dbCourses.add(course);

		instructor.setCourse(dbCourses);

		instructorRepo.save(instructor);

		return mapper.map(instructor, InstructorResponseDto.class);

	}

	@Override
	public List<InstructorResponseDto> readAllInstructor() {
		List<Instructor> dbInstructors = instructorRepo.findAll();

		if (dbInstructors.isEmpty()) {
			throw new StudentApiException("No Instructor Found In List");
		}

		List<InstructorResponseDto> instructors = new ArrayList<>();

		for (Instructor instructor : dbInstructors) {
			InstructorResponseDto responseInstructor = mapper.map(instructor, InstructorResponseDto.class);
			instructors.add(responseInstructor);
		}

		return instructors;
	}

	@Override
	public List<CourseResponseDto> readAllCoursesOfId(long instructorId) {
		
		Instructor instructor = instructorRepo.findById(instructorId)
				.orElseThrow(() -> new StudentApiException("Instructor not found with id: " + instructorId));

		List<Course> dbCourses = instructor.getCourse();
		
		if(dbCourses.isEmpty())
		{
			throw new StudentApiException("No Courses Found");
		}
		
		List<CourseResponseDto> resCourses = new ArrayList<>();
		for(Course dbCourse : dbCourses)
		{
			CourseResponseDto resCourse = mapper.map(dbCourse, CourseResponseDto.class);
			resCourses.add(resCourse);
		}
		return resCourses;
	}

	@Override
	public InstructorWithCoursesResponseDto removeCourse(long instructorId, long courseId) {
		Instructor instructor = instructorRepo.findById(instructorId)
                .orElseThrow(() -> new StudentApiException("Instructor not found with ID: " + instructorId));
        
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new StudentApiException("Course not found with ID: " + courseId));
        
        if (course.getInstructor() == null || course.getInstructor().getInstructorId() != instructorId) {
            throw new StudentApiException("Course is not assigned to this instructor");
        }
        
        course.setInstructor(null);
        courseRepo.save(course);
        
        List<Course> dbCourses = instructor.getCourse();
        dbCourses.remove(course);
        instructor.setCourse(dbCourses);
        instructorRepo.save(instructor);
        
        
        return mapper.map(instructor, InstructorWithCoursesResponseDto.class);
	}

	@Override
	public InstructorWithCoursesResponseDto assignMultipleCourses(long instructorId, MultipleCourseAssignmentDto dto) {
		Instructor instructor = instructorRepo.findById(instructorId)
                .orElseThrow(() -> new StudentApiException("Instructor not found with ID: " + instructorId));
        
        List<Course> dbCourses = instructor.getCourse();
        
        for (Long courseId : dto.getCourseIds()) {
            Course course = courseRepo.findById(courseId)
                    .orElseThrow(() -> new StudentApiException("Course not found with ID: " + courseId));
            
            if (course.getInstructor() != null && course.getInstructor().getInstructorId() != instructorId) {
                throw new StudentApiException("Course with ID " + courseId + " is already assigned to another instructor");
            }
            
            course.setInstructor(instructor);
            courseRepo.save(course);
            
            if (!dbCourses.contains(course)) {
                dbCourses.add(course);
            }
        }
        
        instructor.setCourse(dbCourses);
        instructorRepo.save(instructor);
        
        return mapper.map(instructor, InstructorWithCoursesResponseDto.class);
	}
	
}
