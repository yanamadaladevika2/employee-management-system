
package com.employee.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.employee.management.entity.Employee;
import com.employee.management.repository.EmployeeRepository;
import com.employee.management.exception.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmployeeService {
	
	private static final Logger logger =
	        LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Save employee
    public Employee saveEmployee(Employee employee) {

        logger.info("Saving employee: {}", employee.getEmail());

        Employee savedEmployee = employeeRepository.save(employee);

        logger.info("Employee saved successfully with ID: {}", savedEmployee.getId());

        return savedEmployee;
    }
    
    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        logger.debug("DEBUG: Entered getAllEmployees method");

        List<Employee> employees = employeeRepository.findAll();

        logger.info("Total employees fetched: {}", employees.size());

        return employees;
    }

    public Employee getEmployeeById(Long id) {

        logger.info("Fetching employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));

        logger.info("Employee found successfully with ID: {}", id);

        return employee;
    }
    
      public Employee updateEmployee(Long id, Employee employee) {
    	  
    	  logger.info("Updating employee with ID: {}", id);

    	  Employee existingEmployee = employeeRepository.findById(id)
    		        .orElseThrow(() -> new ResourceNotFoundException(
    		                "Employee not found with ID: " + id));

        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());
       // existingEmployee.setJoiningDate(employee.getJoiningDate());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        logger.info("Employee updated successfully with ID: {}", id);
        return updatedEmployee;

    }

    // Delete employee
    public void deleteEmployee(Long id) {
    	logger.info("Deleting employee with ID: {}", id);

        employeeRepository.deleteById(id);
        logger.info("Employee deleted successfully with ID: {}", id);
    }
}
