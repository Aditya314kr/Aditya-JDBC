package com.learning.dao;

import com.learning.entity.Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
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
	public Employee getEmployeeById(int id)throws SQLException {
		Statement statement=connection.createStatement();
		ResultSet resultset= statement.executeQuery("SELECT * FROM EMPLOYEE WHERE ID=" +id);
		System.out.println("SELECT * FROM EMPLOYEE WHERE ID ="+id);
		Employee e= new Employee();
		resultset.next() ;
			e.setId(resultset.getInt(1));
			e.setName(resultset.getString(2));
			e.setGender(resultset.getString(3));
			e.setSalary(resultset.getInt(4));
		
		return e;
	}

	@Override
	public void printAllEmployee() throws SQLException{
		// TODO Auto-generated method stub
		Statement statement=connection.createStatement();
		ResultSet resultset= statement.executeQuery("SELECT * FROM EMPLOYEE");
		System.out.println("SELECT * FROM EMPLOYEE");
		
		while(resultset.next()) {
			// ya dala col wise enter hoga therefore jis col ma ha uska no dalega with getter
			System.out.println("Id ="+ resultset.getInt(1)+"\t Name="+resultset.getString(2)+"\t Gender="
			+resultset.getString(3)+"\t Salary=" +resultset.getInt(4));
		}
	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}



	
}
