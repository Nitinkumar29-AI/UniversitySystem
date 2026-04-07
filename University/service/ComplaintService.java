package com.University.service;

import java.util.List;

import com.University.databaseAccess.ComplaintDAO;
import com.University.model.complaint;

public class ComplaintService 
{
	
	ComplaintDAO complaintdao = new ComplaintDAO();
	public void viewMyComplaints(int studentId) 
	{
		
	    List<complaint> list=null;
		try 
		{
			list = complaintdao.getComplaintsByStudent(studentId);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    for (complaint com : list) 
	    {
	        System.out.println(
	            com.getComplaintId() + " | " +
	            com.getDescription() + " | " +
	            com.getStatus() + " | " + (com.getResolution() == null ? "No response yet" : com.getResolution()));
	    }
	}
	
	public void filecomplaint(int studentId, String description)
	{
		if(complaintdao.addComplaint(studentId, description))
		{
			System.out.println("Complaint filed Successfully ");
		}
		else
		{
			System.out.println("Student Id/Input type is not correct");
		}
	}
	
	public void resolveComplaint(int studentId, String resolutionText)
	{
		if(complaintdao.resolveComplaint(studentId, resolutionText))
		{
			System.out.println("Resolution saved into record");
		}
		else
		{
			System.out.println("Invalid studentId");
		}
	}
	
	public void viewAllComplaint()
	{
		List<complaint> allComplaint = null;
		try
		{
			allComplaint = complaintdao.getAllComplaints();
			if(allComplaint.isEmpty())
			{
				System.out.println("---Complaint Box is empty ---");
				return;
			}
			for(complaint com : allComplaint)
			{
				System.out.println(com);
			}
					
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
}
