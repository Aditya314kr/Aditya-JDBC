package com.learning.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoimpl;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
// lec 1..........................................................................................................................
//		jdbc connection banana ka liya b/w sql and java use driver manager
		// her can pass 3 parameter which is url,username,pw	
	
	/*
	  jo connection banayega we use protocal which is jdbc protocal which is
	jdbc:mysql://ipaddress or localhost with port jispe chal raha hawhich is 3306/database(ducat)
		
		note yeh exception deta ha therfore we have to handle it
		

		*/

	
		
		
//		try {
//		Connection connection=	DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","750077");
//		// now query chalane ke liya we use method executeupdate or yeh method ha
//		//	 statement nam ki interface class ka 
//		// connection object dega as iske pass factory method hota ha(jo kisi ka object return karta ha)
//		// jiske pass method ha create statement ka jo statement create karta ha
//		
//		Statement stmt=connection.createStatement();
		
		
//		// therefore create statement object se call kar sakte ha execute update all  here we write our insert query

		
		//		stmt.executeUpdate("insert into employee(id,name,gender,salary) values(8,'lokesh','male',80000);");
//		
//		
//		// to show that hamari query chal gayi 
		
		
//		System.err.println("insert into employee(id,name,gender,salary) values(1,'vikash','male',80000);");
//		System.err.println("congratsss");
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
		
		
		
		//above code 1 line ma karne ke liya
		
//		try {
//			DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","750077").createStatement().executeUpdate("update employee set name='ADITYA'where id=9;");
//			System.err.println("congratsss");
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		
		
		
		//lec2 ...........................................................................................................................................
	
	// employee ka object banayege jisme id name gender salary pass karege 
		
	Employee e= new Employee(14,"riya","female",100000);
	// here we do upcasting
	EmployeeDao edao= new EmployeeDaoimpl();
//	edao.saveEmployee(e);
//	edao.updateEmployee(e);

	
// lec 3 calling printallemployee
	
	edao.printAllEmployee();
	System.out.println(edao.getEmployeeById(8));
	
	System.out.println("congrats........");
	
	}

}
