package com.nikita.EmployeeJDBC.Entity;

public class EmployeeEntity {
private int empId;
private String empName;
private int empAge;
private String empLocation;
public EmployeeEntity() {
	super();
}
public EmployeeEntity(int empId, String empName, int empAge, String empLocation) {
	super();
	this.empId = empId;
	this.empName = empName;
	this.empAge = empAge;
	this.empLocation = empLocation;
}
public int getEmpId() {
	return empId;
}
public void setEmpId(int empId) {
	this.empId = empId;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
public int getEmpAge() {
	return empAge;
}
public void setEmpAge(int empAge) {
	this.empAge = empAge;
}
public String getEmpLocation() {
	return empLocation;
}
public void setEmpLocation(String empLocation) {
	this.empLocation = empLocation;
}
@Override
public String toString() {
	return "EmployeeEntity [empId=" + empId + ", empName=" + empName + ", empAge=" + empAge + ", empLocation="
			+ empLocation + "]";
}


}
