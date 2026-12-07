package com.deeps.springboot.cruddemo.dao;

import java.util.List;

import com.deeps.springboot.cruddemo.entity.Employee;

public interface EmployeeDAO {
	
	public List<Employee> findAll();
	
	public Employee findById(int id1);
	
	public void save(Employee emp);
	
	public void deleteById(int id1);

}
