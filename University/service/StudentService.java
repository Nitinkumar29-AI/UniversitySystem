package com.University.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.University.DTO.Schedule;
import com.University.databaseAccess.CourseDAO;
import com.University.databaseAccess.ScheduleDAO;
import com.University.databaseAccess.UserDAO;
import com.University.model.course;
import com.University.model.student;

public class StudentService 
{
	private Scanner input = new Scanner(System.in);
	private UserDAO userDAO = new UserDAO();
	private CourseDAO courseDAO = new CourseDAO();
	private ScheduleDAO scheduleDAO = new ScheduleDAO();
	private EnrollmentService enrollmentService = new EnrollmentService();
	public void viewAvailableCourses(int sem) {		
	    List<course> courses = courseDAO.getCoursesBySemester(sem);

	 // 1. Print the Table Header
	    System.out.println("+----------------------------------------------------------------------------------------------------------------------------------------+");
	    System.out.printf("| %-15s | %-50s | %-7s | %-30s | %-20s |%n", "COURSE CODE", "TITLE", "CREDITS","Professor","Prerequisites");
	    System.out.println("+----------------------------------------------------------------------------------------------------------------------------------------+");

	    // 2. Loop through the list 
	    for (course course : courses) {
	    	ArrayList<String> prereqs = courseDAO.fetchPrerequisites(course.getId());
	    	String prereqsString = prereqs.isEmpty()?"None":String.join(",",prereqs);
	        System.out.printf("| %-15s | %-50s | %-7d | %-30s | %-20s| %n", 
	            course.getId(),
	            course.getCourseName(), 
	            course.getCredits(),
	            course.getProfessor(),
	            prereqsString);
	    }

	    // 3. Print the Table Footer
	    System.out.println("+----------------------------------------------------------------------------------------------------------------------------------------+");
	}
	
	public void registerCourses(student s) {
		System.out.println("\t=======Register Course Menu==========");
		viewAvailableCourses(s.getSemester()+1);
		System.out.println("Enter the course code for which you want to register: ");
		String courseCode = input.nextLine();
		enrollmentService.insertEnrollment(courseCode,s.getId(),s.getSemester()+1);
	}
	
	public void dropCourses() {
		
	}
	
	public void viewSchedule(int sem) {
		System.out.println("+-----+------------+------------+-------------+----------+-------------------+");
		System.out.println("| day | start_time | end_time   | course_code | location | professor         |");
		System.out.println("+-----+------------+------------+-------------+----------+-------------------+");
		List<Schedule> complaintList = scheduleDAO.viewSchedule(sem);
		for(Schedule s : complaintList) {
			System.out.printf("| %-3s | %-10s | %-10s | %-11s | %-8s | %-18s|\n",s.getDay(), s.getStart_time(),s.getEnd_time(),s.getCourse_code(),s.getLocation(),s.getProfessor());
		}
		System.out.println("+-----+------------+------------+-------------+----------+-------------------+");
	}
}