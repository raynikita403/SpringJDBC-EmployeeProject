package com.nikita.EmployeeJDBC.Service;

import org.springframework.stereotype.Service;


public interface EmployeeService {
	public void collectForInsertEmployee();
	public void collectForUpdateEmployee();
	public void collectForDeleteEmployee();
	public void collectionForGetEmployeeById();
	public void collectionForGetAllEmployee();

}
