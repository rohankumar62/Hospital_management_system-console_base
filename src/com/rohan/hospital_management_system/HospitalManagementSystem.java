package com.rohan.hospital_management_system;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import javax.swing.text.DateFormatter;

public class HospitalManagementSystem {
	private static final String url = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String username = "system";
	private static final String password = "1268";
	
	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			Connection connection = DriverManager.getConnection(url,username,password);
			Scanner scanner = new Scanner(System.in) ;
			Patient patient = new Patient(connection, scanner);
			Doctor doctor = new Doctor(connection);
			while(true) {
				System.out.println("HOSPITAL MANAGEMENT SYSTEM");
				System.out.println("1. Add Patient");
				System.out.println("2. View Patients");
				System.out.println("3. View Doctors");
				System.out.println("4. Book Appointement");
				System.out.println("4. Exit");
				
				System.out.print("\nEnter your choise : ");
				int choise = scanner.nextInt();
				
				
				switch(choise){
				case 1 : //add patient
						patient.addPatiant();
						break;
				case 2 : //view patient
						patient.viewPatients();
						break;
				case 3 : //view doctors;
						doctor.viewDoctors();
						break;
				case 4 : // book Appointement
					bookAppointement(patient, doctor, connection, scanner);
					break;
				case 5 : return;
				default : System.err.println("Enter valid choise!!");
					
				}
			}
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
	}
	
	public static void bookAppointement(Patient patient, Doctor doctor, Connection connection, Scanner scanner) {
	    System.out.print("\nEnter patient id : ");
	    int patientId = scanner.nextInt();
	    System.out.print("Enter Doctor id : ");
	    int doctorId = scanner.nextInt();
	    System.out.print("Enter Appointment date (YYYY-MM-DD) : ");
	    String appointementDate = scanner.next();

	    if (patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)) {
	        if (cheakDoctorAvailability(doctorId, appointementDate, connection)) {
	            try {
	                String Query = "INSERT INTO APPOINTEMENTS (PATIENTS_ID, DOCTOR_ID, APPOINTMENT_DATE) VALUES (?, ?, ?)";
	                PreparedStatement preparedStatement = connection.prepareStatement(Query);

	                preparedStatement.setInt(1, patientId);
	                preparedStatement.setInt(2, doctorId);
	                preparedStatement.setDate(3, Date.valueOf(appointementDate));

	                int affectedRow = preparedStatement.executeUpdate();
	                if (affectedRow > 0) {
	                    System.out.println("Appointment Booked!\n");
	                } else {
	                    System.out.println("Failed to Book Appointment!");
	                }
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        } else {
	            System.err.println("Doctor is not available on this date.");
	        }
	    } else {
	        System.err.println("Either doctor or patient doesn't exist!!");
	    }
	}

	
	public static boolean cheakDoctorAvailability(int doctorId, String appointementDate, Connection connection) {
	    try {
	        String query = "SELECT COUNT(*) FROM APPOINTEMENTS WHERE DOCTOR_ID = ? AND APPOINTMENT_DATE = ?";
	        PreparedStatement preparedStatement = connection.prepareStatement(query);
	        preparedStatement.setInt(1, doctorId);
	        preparedStatement.setDate(2, Date.valueOf(appointementDate));

	        ResultSet resultSet = preparedStatement.executeQuery();
	        if (resultSet.next()) {
	            int count = resultSet.getInt(1);
	            return count == 0; // true if no existing appointment
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
}
