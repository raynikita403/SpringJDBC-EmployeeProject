package com.nikita.EmployeeJDBC.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.nikita.EmployeeJDBC.Entity.EmployeeEntity;
@Component
public class EmployeeDAOImplimentation implements EmployeeDAO {
	@Autowired
	JdbcTemplate template;
	 
	RowMapper<EmployeeEntity> rm = new BeanPropertyRowMapper<EmployeeEntity>(EmployeeEntity.class);
	@Override
	public void insertEmployee(EmployeeEntity e) {
		String sql="insert into employee values (?,?,?,?)";
		System.out.println(template);
		int row =template.update(sql,e.getEmpId(),e.getEmpName(),e.getEmpAge(),e.getEmpLocation());
		System.out.println(row + " : row inserted successfully");
		
	}

	@Override
	public void updateEmployee(EmployeeEntity e) {
	    String sql = "UPDATE employee SET empName=?, empAge=?, empLocation=? WHERE empId=?";
	    int row = template.update(sql, e.getEmpName(), e.getEmpAge(), e.getEmpLocation(), e.getEmpId());
	    System.out.println(row + " row updated successfully");
	}

	//for checking employee is exist or not 
	public boolean isEmployeeExists(int id) {
	    String sql = "SELECT COUNT(*) FROM Employee WHERE empId=?";
	    Integer count = template.queryForObject(sql, Integer.class, id);
	    return count != null && count > 0;
	}
	
	@Override
	public void deleteEmployee(int id) {
		if (isEmployeeExists(id)) { 
			 String sql = "DELETE FROM employee WHERE empId = ?";
		int row = template.update(sql, id);
		System.out.println(row + " : row deleted successfully");
		}
		else {
			 System.out.println("Employee with id " + id + " does not exist, so cannot delete.");
		}
		}
		
	

	  @Override
	    public EmployeeEntity getEmployeeById(int id) {
	        if (isEmployeeExists(id)) {
	            String sql = "SELECT * FROM employee WHERE empId = ?";
	            EmployeeEntity employee = template.queryForObject(sql, rm, id);
	            System.out.println("Employee fetched successfully: "+employee.getEmpId() + employee.getEmpName() +employee.getEmpAge()+employee.getEmpLocation());
	            return employee;
	        } else {
	            System.out.println("Employee with id " + id + " does not exist.");
	            return null;
	        }
	    }

	  @Override
	    public List<EmployeeEntity> getAllEmployees() {
	        String sql = "SELECT * FROM employee";
	        List<EmployeeEntity> employees = template.query(sql, rm);
	        System.out.println(employees.size() + " employees fetched successfully.");
	        return employees;
	    }

}
