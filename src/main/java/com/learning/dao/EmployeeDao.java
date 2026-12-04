package com.learning.dao;

import java.sql.SQLException;
import java.util.List;

import com.learning.entity.Employee;

public interface EmployeeDao {

//	 abstract method banayege interface ma 
	
	
	public void saveEmployee (Employee employee); // ya employee save kar deta ha jo parameter ma de
	
	public void updateEmployee (Employee employee) throws SQLException;// ya employee update kar deta ha jo parameter ma de
	
	public void deleteEmployeeById ( int id);// ya employee delete kar deta ha 
	
	public Employee  getEmployeeById (int id ) throws SQLException ;// ya return kar dege based on id
	
	public void printAllEmployee ()throws SQLException; // print all employee
	public List<Employee> getAllEmployee();// sare employee ko return karega
}
