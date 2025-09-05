package com.tss.jpa.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tss.jpa.dto.CourseRequestDto;
import com.tss.jpa.dto.CourseResponseDto;
import com.tss.jpa.dto.InstructorResponseDto;
import com.tss.jpa.dto.MultipleStudentAssignmentDto;
import com.tss.jpa.dto.StudentResponseWithCourseDto;
import com.tss.jpa.entity.Course;
import com.tss.jpa.entity.Instructor;
import com.tss.jpa.entity.Student;
import com.tss.jpa.exception.StudentApiException;
import com.tss.jpa.repository.CourseRepository;
import com.tss.jpa.repository.InstructorRepository;
import com.tss.jpa.repository.StudentRepository;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseRepository courseRepo;

	@Autowired
	private InstructorRepository instructorRepo;

	@Autowired
	private StudentRepository studentRepo;

	@Autowired
	private ModelMapper mapper;

	@Override
	public CourseResponseDto addNewCourse(CourseRequestDto dto) {

		Course course = mapper.map(dto, Course.class);

		Course response = courseRepo.save(course);
		return mapper.map(response, CourseResponseDto.class);
	}

	@Override
	public CourseResponseDto assignInstructor(long courseId, long instructorId) {

		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new StudentApiException("Course not found with id: " + courseId));

		Instructor instructor = instructorRepo.findById(instructorId)
				.orElseThrow(() -> new StudentApiException("Instructor not found with id: " + instructorId));

		List<Course> dbCourses = instructor.getCourse();

		course.setInstructor(instructor);

		courseRepo.save(course);

		dbCourses.add(course);

		instructor.setCourse(dbCourses);

		instructorRepo.save(instructor);

		return mapper.map(course, CourseResponseDto.class);
	}

	@Override
	public InstructorResponseDto readAllInstructorOfCourse(long courseId) {

		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new StudentApiException("Course not found with id: " + courseId));

		if (course.getInstructor() == null) {
			throw new StudentApiException("No Instructor Assigned To Course");
		}

		Instructor instructor = course.getInstructor();

		return mapper.map(instructor, InstructorResponseDto.class);
	}

	@Override
	public CourseResponseDto updateCourseFee(long courseId, double fees) {

		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new StudentApiException("Course not found with id: " + courseId));

		course.setFees(fees);

		courseRepo.save(course);
		return mapper.map(course, CourseResponseDto.class);
	}

	@Override
	public StudentResponseWithCourseDto assignStudent(long courseId, int studentId) {

		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new StudentApiException("Course Not Found With Id: " + courseId));

		Student student = studentRepo.findById(studentId)
				.orElseThrow(() -> new StudentApiException("Student Not Found With Id: " + studentId));

		List<Student> existingStudents = course.getStudents();
		existingStudents.add(student);

		course.setStudents(existingStudents);
		courseRepo.save(course);

		List<Course> dbCourses = student.getCourses();
		if (dbCourses.contains(course)) {
			throw new StudentApiException("Already Assigned This Course");
		}
		dbCourses.add(course);
		student.setCourses(dbCourses);
		studentRepo.save(student);
		return mapper.map(student, StudentResponseWithCourseDto.class);
	}

	@Override
	public CourseResponseDto assignMultipleStudent(long courseId, MultipleStudentAssignmentDto dto) {

		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new StudentApiException("Course Not Found With Id: " + courseId));

		List<Student> students = course.getStudents();

		List<Integer> studentIds = dto.getStudentIds();

		if (studentIds.isEmpty())
			throw new StudentApiException("No Id Present In List");

		for (Integer studentId : studentIds) {
			Student student = studentRepo.findById(studentId)
					.orElseThrow(() -> new StudentApiException("Student Not Found With Id" + studentId));

			if (student.getCourses().contains(course))
				continue;

			student.setCourses(new ArrayList<>(student.getCourses()) {
				{
					add(course);
				}
			});

			studentRepo.save(student);

			students.add(student);
		}

		course.setStudents(students);
		courseRepo.save(course);

		return mapper.map(course, CourseResponseDto.class);
	}

}
