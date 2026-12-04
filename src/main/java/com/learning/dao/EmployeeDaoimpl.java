package com.learning.dao;

import com.learning.entity.Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.sql.Statement;
public class EmployeeDaoimpl implements EmployeeDao {
//	java constants jine aage final laga hua ha and use format 
	public static final String INSERT_QUERY="INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALARY)VALUES(%d,'%s','%s',%d)";
	public static final String UPDATE_QUERY="UPDATE EMPLOYEE SET NAME='%s',SALARY =%d WHERE ID=%d";
	
	private static  Connection connection;
	static {
		
		try {
			connection=	DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","750077");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
	}
	
	
	// override sare jo method banaye emplloyee dao ma
	@Override
	public void saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		try(Statement statement=connection.createStatement()){
		// note : here ''-> collon  use to identify string in sql query	
//		statement.executeUpdate("insert into employee(id,name,gender,salary) values("
//	            + employee.getId() + ",'"
//	            + employee.getName() + "','"
//	            + employee.getGender() + "',"
//	            + employee.getSalary() + ")");
		
			
			
			
//			System.err.println("insert into employee(id,name,gender,salary) values("
//		            + employee.getId() + ",'"
//		            + employee.getName() + "','"
//		            + employee.getGender() + "',"
//		            + employee.getSalary() + ")");
			
			
			
			
			
			
			
			
			
			// call javaconstansts formatter
	statement.executeUpdate(String.format(INSERT_QUERY,employee.getId(),employee.getName(),employee.getGender(),employee.getSalary()));
			
			
			
	System.err.println(String.format(INSERT_QUERY,employee.getId(),employee.getName(),employee.getGender(),employee.getSalary()));
			
			
			
			
			
			
			
			
			
			
			
//		
		} catch(SQLException e) {
			e.printStackTrace();
		}
		}
		

	@Override
	public void updateEmployee(Employee employee) throws SQLException{
		// TODO Auto-generated method stub
		Statement statement=connection.createStatement();
		statement.executeUpdate(String.format(UPDATE_QUERY,employee.getName(),employee.getSalary(),employee.getId()));
		
		System.out.println(String.format(UPDATE_QUERY,employee.getName(),employee.getSalary(),employee.getId()));
		
	}

	@Override
	public void deleteEmployeeById(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printAllEmployeeById() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}



	
}
