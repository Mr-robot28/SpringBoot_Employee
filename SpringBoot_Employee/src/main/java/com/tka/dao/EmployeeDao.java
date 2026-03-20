package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entities.Employee;

@Repository
public class EmployeeDao {

	@Autowired
	SessionFactory factory;

	public String insertData(Employee e) {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		session.persist(e);
		session.close();
		tr.commit();

		return "Data is inserted...";
	}

	public String deleteData(int id) {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		Employee e = session.get(Employee.class, id);
		session.remove(e);
		session.close();
		tr.commit();

		return "Data is deleted...";
	}

	public String updateData(Employee e, int id) {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		Employee emp = session.get(Employee.class, id);

		emp.setName(e.getName());
		emp.setDepartment(e.getDepartment());
		emp.setDesignation(e.getDesignation());
		emp.setSalary(e.getSalary());
		emp.setCity(e.getCity());
		emp.setEmail(e.getEmail());
		emp.setPhone(e.getPhone());
		emp.setAge(e.getAge());
		emp.setGender(e.getGender());
		emp.setJoiningDate(e.getJoiningDate());
		emp.setCompany(e.getCompany());

		session.merge(emp);
		session.close();
		tr.commit();

		return "Data is updated...";
	}

	public List<Employee> getAllData() {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		String hqlQuery = "from Employee";
		Query<Employee> query = session.createQuery(hqlQuery);
		List<Employee> list = query.getResultList();

		session.close();
		tr.commit();

		return list;
	}

	public Employee getSingleRecord(int id) {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		String hqlQuery = "from Employee where empId = :id";
		Query<Employee> query = session.createQuery(hqlQuery);
		query.setParameter("id", id);

		Employee e1 = query.getSingleResult();

		session.close();
		tr.commit();

		return e1;
	}
}