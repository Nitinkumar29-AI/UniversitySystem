package com.University.service;

import java.util.List;

import com.University.DTO.StudentProfDTO;
import com.University.databaseAccess.EnrollmentDAO;

public class ProfessorService 
{
	//	if you want to this in controller layer do this 
	public void printStudentsForProfessor(int professorId) {
		
		EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
	    List<StudentProfDTO> list = enrollmentDAO.getStudentsByProfessor(professorId);

	    if (list.isEmpty()) {
	        System.out.println("No students found for this professor.");
	        return;
	    }
	    
	    System.out.println("---- Student List ----");

	    for (StudentProfDTO s : list) {
	        System.out.println(
	            "ID: " + s.getId() +
	            ", Name: " + s.getName() +
	            ", Email: " + s.getEmail() +
	            ", Semester: " + s.getSemester() +
	            ", Credits: " + s.getCredits() +
	            ", Course: " + s.getCourseCode() +
	            " (" + s.getCourseTitle() + ")"
	        );
	    }
	}
}
