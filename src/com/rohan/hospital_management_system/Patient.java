package com.rohan.hospital_management_system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient 
{
	private Connection connection;
	private Scanner scanner;
	
	public Patient(Connection connection, Scanner scanner) {
		super();
		this.connection = connection;
		this.scanner = scanner;
	}
	
	public void addPatiant()
	{
		System.out.print("Enter patiant name  : ");
		String name = scanner.next();
		System.out.print("Enter patiant age   : ");
		int age = scanner.nextInt();
		System.out.print("Enter patiant gender: ");
		String gender = scanner.next();
		
		try {
			String Query = "INSERT INTO patients(name, age, gender) VALUES(?,?,?)";
			PreparedStatement preparedStatement = connection.prepareStatement(Query);
			preparedStatement.setString(1, name);
			preparedStatement.setInt(2, age);
			preparedStatement.setString(3, gender);
			
			int affectedRows = preparedStatement.executeUpdate();
			if(affectedRows>=0) {
				System.out.println("Patients added Successfully!!");
			}
			else
			{
				System.out.println("Failed to add Patients!!");
			}
		} catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	public void viewPatients() 
	{
		
		try {
			String Query = "SELECT * FROM patients";
			PreparedStatement preparedStatement = connection.prepareStatement(Query);
			ResultSet resultSet = preparedStatement.executeQuery();
			
			System.out.println("Patients Data : ");
			System.out.println("+------------+--------------+-------+---------+");
			System.out.println("| Patient Id | Name         | Age   | Gender  |");
			System.out.println("+------------+--------------+-------+---------+");
			while(resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				int age = resultSet.getInt("age");
				String gender = resultSet.getString("gender");
				System.out.printf("|%-12s|%-14s|%-7s|%-9s|\n",id,name,age,gender);
				System.out.println("+------------+--------------+-------+---------+");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean getPatientById(int id)
	{
		boolean rtn = false;
		try {
			String query = "select * from patients where id = ?";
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
