package com.tka.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	int empId;
	String name;
	String department;
	String designation;
	double salary;
	String city;
	String email;
	long phone;
	int age;
	String gender;
	String joiningDate;
	String company;

	public Employee() {
		super();
	}

	public Employee(int empId, String name, String department, String designation, double salary, String city,
			String email, long phone, int age, String gender, String joiningDate, String company) {
		super();
		this.empId = empId;
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.salary = salary;
		this.city = city;
		this.email = email;
		this.phone = phone;
		this.age = age;
		this.gender = gender;
		this.joiningDate = joiningDate;
		this.company = company;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(String joiningDate) {
		this.joiningDate = joiningDate;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + ", department=" + department +
				", designation=" + designation + ", salary=" + salary + ", city=" + city +
				", email=" + email + ", phone=" + phone + ", age=" + age +
				", gender=" + gender + ", joiningDate=" + joiningDate +
				", company=" + company + "]";
	}
}