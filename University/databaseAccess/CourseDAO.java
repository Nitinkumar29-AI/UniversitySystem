package com.University.databaseAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.University.enums.CourseStatus;
import com.University.model.Professor;
import com.University.model.course;
import com.University.util.DBConnection;

public class CourseDAO {

    // 🔹 Get all courses
	public List<course> getAllCourses() 
	    {

	        List<course> courseList = new ArrayList<>();

	        try 
	        {
	            Connection conn = DBConnection.getConnection();

	            String query = "SELECT c.course_code, c.title, c.credits, c.semester, u.name as professor_name FROM courses c JOIN users u ON c.professor_id = u.user_id ";
	            PreparedStatement stmt = conn.prepareStatement(query);

	            ResultSet rs = stmt.executeQuery();

	            while (rs.next()) {
	                String id = rs.getString("course_code");
	                String name = rs.getString("title");
	                int credits = rs.getInt("credits");
	                int semester = rs.getInt("semester");
	                String professor = rs.getString("professor_name");

	                course course = new course(id, name, credits,semester,professor);
	                courseList.add(course);
	            }

	        } 
	        catch (Exception ex) 
	        {
	            ex.printStackTrace();
	        }

	        return courseList;
	    }

    // 🔹 Get courses by semester
	 public List<course> getCoursesBySemester(int semester) 
	    {

	        List<course> courseList = new ArrayList<>();

	        try ( Connection conn = DBConnection.getConnection();)
	        {
	            String query = "SELECT c.course_code, c.title, c.credits, u.name as professor_name FROM courses c JOIN users u ON c.professor_id = u.user_id WHERE c.semester = ?";
	            PreparedStatement stmt = conn.prepareStatement(query);

	            /*
	              SELECT c.course_code, c.title, c.credits, u.name AS professor_name
			FROM courses c
			JOIN users u ON c.professor_id = u.user_id
			WHERE c.semester = ?
	             */
	            stmt.setInt(1, semester);

	            ResultSet rs = stmt.executeQuery();

	            while (rs.next()) 
	            {
	                String id = rs.getString("course_code");
	                String name = rs.getString("title");
	                int credits = rs.getInt("credits");
	                String professor = rs.getString("professor_name");
	                

	                course course = new course(id, name, credits,semester,professor);
	                courseList.add(course);
	            }

	        } 
	        catch (Exception e) 
	        {
	            e.printStackTrace();
	        }

	        return courseList;
	    }
    
    public boolean addCourse(String Course_code, String title, int credits, int semester)
    {
    	try
    	{
    		Connection conn = DBConnection.getConnection();
    		
    		String query = "INSERT INTO courses (course_code, title, credits, semester) VALUES(?, ?, ?, ?)";
    		
    		PreparedStatement stmt = conn.prepareStatement(query);
    		stmt.setString(1,Course_code);
    		stmt.setString(2,title);
    		stmt.setInt(3,credits);
    		stmt.setInt(4,semester);
    		
    		int row = stmt.executeUpdate();
    		return row>0;
    		
    		
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	
    	return false;
    }
    public boolean deleteCourse(String course_code) // main me implement krne pr if condition me krna hai
    {
    	try 
    	{
    		Connection conn = DBConnection.getConnection();
    		
    		String query = "DELETE FROM courses WHERE course_code = ?";
    		
    		PreparedStatement stmt = conn.prepareStatement(query);
    		
    		stmt.setString(1,course_code);
    		
    		
    		int row = stmt.executeUpdate();
    		
    		return row>0;
    		
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	
    	return false;
    }
    
    public boolean assignProfessor(String course_code, int professor_id)
    {
    	try
    	{
    		
    		Connection conn = DBConnection.getConnection();
    		String query = "UPDATE courses SET professor_id = ? WHERE course_code = ?";
    		PreparedStatement stmt = conn.prepareStatement(query);
    		stmt.setInt(1, professor_id);
    		stmt.setString(2, course_code);
    		
    		int row = stmt.executeUpdate();
    		return row>0;
    
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	return false;
    }
    
    //get prerequisites by course code:
    public ArrayList<String> fetchPrerequisites(String course_code) 
    {
    	ArrayList<String> list = new ArrayList<>();
    	
    	String query = "select * from prerequisites where course_code = ?";
    	try(Connection conn = DBConnection.getConnection())
    	{
    		  PreparedStatement stmt = conn.prepareStatement(query);
    		  stmt.setString(1,course_code);
    		  
    		  ResultSet rs = stmt.executeQuery();
    		  
    		  while(rs.next()) {
    			  String pr = rs.getString("prereq_course_code");
    			  list.add(pr);
    		  }
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	return list;
    }
    
    public ArrayList<course> viewCourseAsProfId(Professor prof)
    {
    	ArrayList<course> courseList = new ArrayList<>();
    	String query = "Select * from courses where professor_id = ?";
    	
    	try(Connection conn = DBConnection.getConnection())
    	{
    		PreparedStatement stmt = conn.prepareStatement(query);
  		  	stmt.setInt(1,prof.getId());
  		  	
  		  	ResultSet rs = stmt.executeQuery();
  		  	while(rs.next())
  		  	{
  		  		String id = rs.getString("course_code");
  		  		String name = rs.getString("title");
  		  		int credits = rs.getInt("credits");
  		  		int semester = rs.getInt("semester");
  		  		int enrollmentCount = rs.getInt("enrolled_count");
  		  		course course = new course(id, name, credits,semester,prof.getName(),enrollmentCount);
  		  		
  		  		courseList.add(course);
  		  	}
  		  	
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    	}
    	
    	return courseList;
    }
    
  //get status of a course:
    public CourseStatus fetchCourseStatus(int s_id, String course_code) {
    	String query = "select status from enrollments where student_id = ? and course_id = ?";
    	
    	try(Connection con = DBConnection.getConnection()){
    		PreparedStatement stmt = con.prepareStatement(query);
    		ResultSet rs = stmt.executeQuery();
    		if(rs.next()) {
    			String status = rs.getString("course_id");
    			switch(status) {
    			case "PENDING":
    				return CourseStatus.PENDING;
    			case "ONGOING":
    				return CourseStatus.ONGOING;
    			case "COMPLETED":
    				return CourseStatus.COMPLETED;
    			case "DROPPED":
    				return CourseStatus.DROPPED;
    			}
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	return CourseStatus.UNREGISTERED;
    }
}