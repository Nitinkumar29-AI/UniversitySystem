package com.University.controller;

import java.util.List;
import java.util.Scanner;

import com.University.databaseAccess.CourseDAO;
import com.University.model.course;
import com.University.model.user;
import com.University.service.ComplaintService;
import com.University.service.CourseService;
import com.University.service.GradeService;
import com.University.util.sessionManager;

public class AdminMenu 
{
	Scanner input = new Scanner(System.in);
	public void showAdminMenu()
	{
		
		System.out.println("1.Add Courses");
		System.out.println("2.Delete Courses");
		System.out.println("3.Assign Professor");
		System.out.println("4.Assign Grades");
		System.out.println("5.Handle Complaints");
		System.out.println("6.View All courses");
		System.out.println("7.Logout");
	}
	
	public void adminChoice(int choice , user usr)
	{
		CourseDAO coursedao = new CourseDAO();
		CourseService courseService = new CourseService();
		GradeService gradeservice = new GradeService();
		ComplaintService complaintservice = new ComplaintService();
		switch(choice)
		{
			case 1:
				System.out.println("\nAdd the new Course");
				System.out.print("Enter course Code: ");
				String course_code = input.nextLine();
				System.out.print("Enter course Title: ");
				String course_Title = input.nextLine();
				System.out.print("Enter course Credits(2 or 4): ");
				int credits = input.nextInt();
				System.out.print("Enter course Semester: ");
				int sem = input.nextInt();
				
				if(coursedao.addCourse(course_code, course_Title, credits, sem))
				{
					System.out.println("course ADDED successfully");
				}
				else
				{
					System.out.println("invalid credentials--");
				}
				break;
			
			case 2:
				System.out.println("\nDelete the course--");
				System.out.println("Enter the course code which you want to delete: ");
				String courseCode = input.nextLine();
				
				if(coursedao.deleteCourse(courseCode))
				{
					System.out.println("Course Deleted successfully--");
				}
				else
				{
					System.out.println("Invalid course code try again with valid code--");
				}
				break;
			case 3: 
				System.out.println("Assign the professor--");
				System.out.println("Enter the professor Id: ");
				int professorId = input.nextInt();
				input.nextLine();
				System.out.println("Enter the Course code: ");
				String coursecode = input.nextLine();
				
				if(coursedao.assignProfessor(coursecode, professorId))
				{
					System.out.println("Professor is assigned---");
				}
				else
				{
					System.out.println("Invalid professorId/courseId try Again--");
				}
				
			case 4:
				System.out.println("Assign the grades: ");
				System.out.println("Enter the Student Id: ");
				int studentId = input.nextInt();
				input.nextLine();
				System.out.println("Enter the Course Id: ");
				int courseId = input.nextInt();
				input.nextLine();
				System.out.println("Enter the Semester: ");
				int semester = input.nextInt();
				input.nextLine();
				System.out.println("Enter the grades: ");
				String grade = input.nextLine();
				gradeservice.assignGrade(studentId, courseId, semester, grade);
				break;
			case 5:
				System.out.println("-----Complaints------");
				System.out.println("1.view All complaints");
				System.out.println("2.Update the Complaint status");
				int cChoice = input.nextInt();
				switch(cChoice)
				{
					case 1:
						complaintservice.viewAllComplaint();
						 break;
					case 2:
						System.out.print("Enter the student Id for whom you want to resolve comlpaint: ");
						studentId = input.nextInt();
						input.nextLine();
						System.out.println("enter resolved text: ");
						String text = input.nextLine();
						complaintservice.resolveComplaint(studentId, text);
						break;
				}
				break;
			case 6: 
				System.out.println("---All courses---");
				List<course> courses = courseService.getAllCourses();
				System.out.println(courses);
				break;
			case 7:
				sessionManager.logout();
				System.out.println("LOGOUT SUCCESSFULLY");
				break;
		}
	}
}
