package com.kodnest.jdbc.insert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DemoInsert {

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;
		String sql = "insert into employe values (?,?,?,?)";
		Scanner scan = new Scanner(System.in);
		String dPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/kodnest";
		String user = "root";
		String password = "Rishitha@123";
		
	    try {
	    	// Step-1
	    	Class.forName(dPath);
	    	//Step - 2
	    	Connection con1 = DriverManager.getConnection(url, user, password);
	    	
	    	//Step - 3
	    	ps = con1.prepareStatement(sql);
	    	System.out.println("Enter id, name, gender & salary");
	    	int id = scan.nextInt();
	    	String name = scan.next();
	    	String gender = scan.next();
	    	int salary = scan.nextInt();
	    	ps.setInt(1, id);
	    	ps.setString(2, name);
	    	ps.setString(3, gender);
	    	ps.setInt(4, salary);
	    	
	    	//step - 4
	    	
	    	int nora = ps.executeUpdate();
	    	
	    	//step - 5
	    	System.out.println(nora+ " row(s) inserted");
	    } catch (Exception e) {
	    	e.printStackTrace();
	    } finally {
	    	try {
	    		if (con != null) con.close();
	    		if (ps != null) ps.close();
	    		if (scan != null) scan.close();
	    	} catch (Exception e) {
	    		e.printStackTrace();
	    	}
	    }

	}

}
