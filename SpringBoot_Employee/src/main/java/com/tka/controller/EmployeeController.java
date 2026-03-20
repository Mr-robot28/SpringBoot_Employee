package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tka.entities.Employee;
import com.tka.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeService service;

	@PostMapping("/addemp")
	public String insertData(@RequestBody Employee e) {
		String msg = service.insertData(e);
		return msg;
	}

	@DeleteMapping("/removeemp/{id}")
	public String deleteData(@PathVariable int id) {
		String msg = service.deleteData(id);
		return msg;
	}

	@PutMapping("/updateemp/{id}")
	public String updateData(@RequestBody Employee e, @PathVariable int id) {
		String msg = service.updateData(e, id);
		return msg;
	}

	@GetMapping("/fetchEmpData")
	public List<Employee> getAllData() {
		List<Employee> list = service.getAllData();
		return list;
	}

	@GetMapping("/singleEmpRecord")
	public Employee getSingleData(@RequestParam int id) {
		Employee e1 = service.getSingleData(id);
		return e1;
	}
}