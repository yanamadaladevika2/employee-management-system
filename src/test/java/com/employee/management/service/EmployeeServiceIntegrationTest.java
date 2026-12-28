
package com.employee.management.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.employee.management.entity.Employee;
import com.employee.management.exception.ResourceNotFoundException;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class EmployeeServiceIntegrationTest {

    @Autowired
    private EmployeeService employeeService;

    @Test
    void testSaveAndRetrieveEmployee() {

        Employee employee = new Employee();

        employee.setFirstName("Devika");
        employee.setLastName("Yanamadala");
        employee.setEmail("devika.test@gmail.com");
        employee.setDepartment("IT");
        employee.setSalary(85000.0);

        Employee savedEmployee = employeeService.saveEmployee(employee);

        assertNotNull(savedEmployee.getId());

        Employee retrievedEmployee =
                employeeService.getEmployeeById(savedEmployee.getId());

        assertNotNull(retrievedEmployee);
        assertEquals("Devika", retrievedEmployee.getFirstName());
        assertEquals("devika.test@gmail.com", retrievedEmployee.getEmail());
    }
    
	
	@Test
	void testUpdateEmployee() {
	
	    // Create and save an employee
	    Employee employee = new Employee();
	    employee.setFirstName("John");
	    employee.setLastName("Smith");
	    employee.setEmail("john@gmail.com");
	    employee.setDepartment("HR");
	    employee.setSalary(70000.0);
	
	    Employee savedEmployee = employeeService.saveEmployee(employee);
	
	    // Prepare updated details
	    Employee updatedEmployee = new Employee();
	    updatedEmployee.setFirstName("John");
	    updatedEmployee.setLastName("David");
	    updatedEmployee.setEmail("john.david@gmail.com");
	    updatedEmployee.setDepartment("IT");
	    updatedEmployee.setSalary(90000.0);
	
	    // Update employee
	    Employee result = employeeService.updateEmployee(
	            savedEmployee.getId(), updatedEmployee);
	
	    // Verify updated details
	    assertNotNull(result);
	    assertEquals("David", result.getLastName());
	    assertEquals("john.david@gmail.com", result.getEmail());
	    assertEquals("IT", result.getDepartment());
	    assertEquals(90000.0, result.getSalary());
	}


	@Test
	void testGetAllEmployees() {
	
	    Employee emp1 = new Employee();
	    emp1.setFirstName("John");
	    emp1.setLastName("Smith");
	    emp1.setEmail("john@gmail.com");
	    emp1.setDepartment("HR");
	    emp1.setSalary(70000.0);
	
	    Employee emp2 = new Employee();
	    emp2.setFirstName("David");
	    emp2.setLastName("Williams");
	    emp2.setEmail("david@gmail.com");
	    emp2.setDepartment("IT");
	    emp2.setSalary(85000.0);
	
	    employeeService.saveEmployee(emp1);
	    employeeService.saveEmployee(emp2);
	
	    List<Employee> employees = employeeService.getAllEmployees();
	
	    assertNotNull(employees);
	    assertEquals(2, employees.size());
	}
	

	@Test
	void testDeleteEmployee() {

	    Employee employee = new Employee();

	    employee.setFirstName("John");
	    employee.setLastName("Smith");
	    employee.setEmail("john.delete@gmail.com");
	    employee.setDepartment("HR");
	    employee.setSalary(70000.0);

	    Employee savedEmployee = employeeService.saveEmployee(employee);

	    Long employeeId = savedEmployee.getId();

	    // Delete employee
	    employeeService.deleteEmployee(employeeId);

	    // Verify employee is deleted
	    assertThrows(
	        ResourceNotFoundException.class,
	        () -> employeeService.getEmployeeById(employeeId)
	    );
	}


	@Test
	void testGetEmployeeByIdNotFound() {

	    assertThrows(
	        ResourceNotFoundException.class,
	        () -> employeeService.getEmployeeById(9999L)
	    );
	}

}
