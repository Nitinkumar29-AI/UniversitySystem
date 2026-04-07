package com.University.service;

import java.util.List;

import com.University.databaseAccess.CourseDAO;
import com.University.model.Professor;
import com.University.model.course;
import com.University.model.student;

public class CourseService {

    private CourseDAO courseDAO = new CourseDAO();

    //Get all courses
    public List<course> getAllCourses() 
    {
        return courseDAO.getAllCourses();
    }

    //Get courses by semester
    public List<course> getCoursesBySemester(int semester) 
    {
        return courseDAO.getCoursesBySemester(semester);
    }

    public List<course> getCoursesForStudent(student student) 
    {

        int semester = student.getSemester();
        
        return courseDAO.getCoursesBySemester(semester);
    }
    
    public List<course> getCoursesForProfessor(Professor prof) 
    {

        return courseDAO.viewCourseAsProfId(prof);
    }
    
}
