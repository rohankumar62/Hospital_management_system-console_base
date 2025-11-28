package com.rohan.hospital_management_system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor 
{
	private Connection connection;
	
	public Doctor(Connection connection) {
		super();
		this.connection = connection;
	}
	
	
	
	public void viewDoctors() 
	{
		
		try {
			String Query = "SELECT * FROM doctors";
			PreparedStatement preparedStatement = connection.prepareStatement(Query);
			ResultSet resultSet = preparedStatement.executeQuery();
			
			System.out.println("doctors Data : ");
			System.out.println("+-----------+------------------+------------------+");
			System.out.println("| Doctor Id | Name             | Specilization    |");
			System.out.println("+-----------+------------------+------------------+");
			while(resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				String specialization = resultSet.getString("specialization");
				System.out.printf("|%-11s|%-18s|%-18s|\n",id,name,specialization);
				System.out.println("+-----------+------------------+------------------+");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean getDoctorById(int id)
	{
		boolean rtn = false;
		try {
			String query = "select * from doctors where id = ?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			preparedStatement.setInt(1, id);
			ResultSet resultSet = preparedStatement.executeQuery();
			if(resultSet.next())
			{
				rtn = true;
			}
			else {
				rtn = false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return rtn;
	}

}
