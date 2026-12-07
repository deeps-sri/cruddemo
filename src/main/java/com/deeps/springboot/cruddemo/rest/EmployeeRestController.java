package com.deeps.springboot.cruddemo.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deeps.springboot.cruddemo.dao.EmployeeDAO;
import com.deeps.springboot.cruddemo.entity.Employee;
import com.deeps.springboot.cruddemo.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
 
	@Autowired
	 private EmployeeService empservice;

	 
	public EmployeeRestController(EmployeeService emp_serv) {
		empservice = emp_serv;
		System.out.println("inconstructor"+ empservice);
	}
	 
	 @GetMapping("/employee")
	 public List<Employee> findAll(){
		 return empservice.findAll();
	 }
	 
	 @GetMapping("/employee/{id1}")
	 public Employee findById(@PathVariable int id1) {
		 Employee emp= empservice.findById(id1); 
		 if(emp == null)
			 throw new RuntimeException("Employee id not found-"+ id1);
		 return emp;
	 }
	 
	 @PostMapping("/save")
	 public Employee save(@RequestBody Employee emp) {
		 emp.setId(0);
		 empservice.save(emp);
		 System.out.println("Shobha_RestController"+ emp);
		 return emp;
	 }
	 
	 @PutMapping("/update")
	 public Employee update(@RequestBody Employee emp) {
		 empservice.save(emp);
		 return emp;
	 }
	 
	 @DeleteMapping("/delete/{id1}")
	 public String delete(@PathVariable int id1) {
		 empservice.deleteById(id1);
		 Employee emp=findById(id1);
		 return "deleted employee ID" + emp;
	 }
	 	
}
