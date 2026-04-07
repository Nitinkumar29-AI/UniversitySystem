package com.University.controller;

import java.util.List;
import java.util.Scanner;

import com.University.databaseAccess.CourseDAO;
import com.University.model.course;
import com.University.model.student;
import com.University.model.user;
import com.University.service.ComplaintService;
import com.University.service.CourseService;
import com.University.service.GradeService;
import com.University.service.StudentService;
import com.University.util.sessionManager;

public class StudentMenu 
{
	
	public void showStudentMenu()
	{
		System.out.println("1.View Course");
		System.out.println("2.Register course");
		System.out.println("3.Drop Courses");
		System.out.println("4.View Schedule");
		System.out.println("5.View Performance");
		System.out.println("6.Submit a Complaint");
		System.out.println("7.View all my complaints");
		System.out.println("8.Logout");
		System.out.println("Enter your choice: ");
	}
	
	private Scanner input = new Scanner(System.in);
	private CourseService csc = new CourseService();
	public void studentChoice(int choice,student std)
	{
		ComplaintService compService = new ComplaintService();
		StudentService studentService = new StudentService();
		GradeService gradeservice = new GradeService();
		switch(choice)
		{
			case 1: 
				studentService.viewAvailableCourses(std.getSemester());
				break;
			case 2:
				studentService.registerCourses(std);
				break;
			case 3:
				
				break;
			case 4:
				studentService.viewSchedule(std.getSemester());
				break;
			case 5:
				int Gchoice=-1;
				while(Gchoice!=3) {
					System.out.println("1 -> View CGPA");
					System.out.println("2 -> View SGPA");
					System.out.println("3 -> Back");
					Gchoice = input.nextInt();
					switch(Gchoice) {
					case 1-> gradeservice.CalculateCGPA(std.getId()); 
					case 2->{ int sem;
							 System.out.println("Enter Semester :");
							 sem = input.nextInt();
							 gradeservice.CalculateSGPA(std.getId(), sem);}
					
					}
				}
				
				
				
				
				break;
			case 6:
				System.out.println("----Submit Complaint----");
				System.out.println("Enter you comlpaint description: ");
				String text = input.nextLine();
				//user currentusr =sessionManager.getCurrentUser();
				compService.filecomplaint(std.getId(),text);
				break;
			case 7:
				System.out.println("---Your All complaints---");
				compService.viewMyComplaints(std.getId());
				break;
			case 8:
				 
				break;
			default:
				System.out.println("Invalid input! try again");
		}
	}
	
}
