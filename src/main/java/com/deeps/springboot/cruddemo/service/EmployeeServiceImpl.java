package com.deeps.springboot.cruddemo.service;

import java.util.List;

import javax.persistence.EntityManager;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deeps.springboot.cruddemo.dao.EmployeeDAO;
import com.deeps.springboot.cruddemo.entity.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
    private EmployeeDAO empdao;
	
	public EmployeeServiceImpl(EmployeeDAO emp_dao) {
		empdao= emp_dao;
	}
	
	@Override
	@Transactional
	public List<Employee> findAll() {
		return empdao.findAll();		
	}

	@Override
	@Transactional
	public Employee findById(int id1) {
		return empdao.findById(id1);
	}

	@Override
	@Transactional
	public void save(Employee emp) {
		System.out.println("Shobha_Service"+emp);
		empdao.save(emp);
	}

	@Override
	@Transactional
	public void deleteById(int id1) {	
	    empdao.deleteById(id1);
	    //System.out.println("service"+emp);
	    //return emp;
	}
}
