package com.deeps.springboot.cruddemo.dao;

import java.util.List;

import javax.persistence.*;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.deeps.springboot.cruddemo.entity.Employee;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

	@Autowired
	private EntityManager entityManager;
	
	public EmployeeDAOImpl(EntityManager em) {
		entityManager= em;
	}
	
	@Override
	public List<Employee> findAll() {
		
		Session cs= entityManager.unwrap(Session.class);
		
		Query<Employee> q= cs.createQuery("from Employee", Employee.class);
		
		List<Employee> e= q.list();
		return e;
	}

	@Override
	public Employee findById(int id1) {
		
		Session cs= entityManager.unwrap(Session.class);
		
		Employee e =cs.get(Employee.class, id1);
		return e;
	}

	@Override
	public void save(Employee emp) {
		System.out.println("ShobhaDAO"+emp);
		Session cs= entityManager.unwrap(Session.class);
		cs.saveOrUpdate(emp);
	
	}

	@Override
	public void deleteById(int id1) {
		
		Session cs= entityManager.unwrap(Session.class);
		// Employee emp=findById(id1);
		//System.out.println("DAO 1"+ emp);
		Query q= cs.createQuery("delete from Employee where id=:employeeId");
		q.setParameter("employeeId", id1);
		q.executeUpdate();
		// System.out.println("DAO 2"+ emp);
		//return emp;
		
	}

}
