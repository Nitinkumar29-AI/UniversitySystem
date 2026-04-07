package com.University.controller;

import java.util.List;

import com.University.DTO.StudentProfDTO;
import com.University.model.Professor;
import com.University.model.course;
import com.University.service.CourseService;
import com.University.service.EnrollmentService;
import com.University.util.sessionManager;

public class ProfessorMenu 
{
	public void showprofessorMenu()
	{
		System.out.println("1.View Your Courses");
		System.out.println("2.update courses");
		System.out.println("3.View Enrolled Students");
		System.out.println("4.Logout");
		System.out.print("Enter your choice: ");
	}
	
	public void ProfessorChoice(int choice, Professor professor)
	{
		EnrollmentService enrollmentService = new EnrollmentService();
		CourseService courseService = new CourseService();
		
		switch(choice)
		{
			case 1:
				List<course> listCourse = courseService.getCoursesForProfessor(professor);
				System.out.println(listCourse);
				break;
			case 2:
				
				break;				
			case 3:
				List<StudentProfDTO> studentprofDTO =enrollmentService.viewEnrolledStudent(professor.getId());
				System.out.println(studentprofDTO);
				break;
			case 4:
				sessionManager.logout();
				break;
			default:
				System.out.println("INVALID input!! TRY AGAIN!!");
				break;
		}
	}
}
