
package com.employee.management.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.employee.management.entity.Employee;
import com.employee.management.exception.ResourceNotFoundException;
import com.employee.management.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testGetAllEmployees() {

        Employee emp1 = new Employee();
        emp1.setFirstName("Devika");
        emp1.setLastName("Yanamadala");

        Employee emp2 = new Employee();
        emp2.setFirstName("John");
        emp2.setLastName("Smith");

        List<Employee> employees = Arrays.asList(emp1, emp2);

        when(employeeRepository.findAll()).thenReturn(employees);

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(2, result.size());
        assertEquals("Devika", result.get(0).getFirstName());
        assertEquals("John", result.get(1).getFirstName());

        verify(employeeRepository, times(1)).findAll();
    }
    

	@Test
	void testSaveEmployee() {
	
	    Employee employee = new Employee();
	    employee.setFirstName("Devika123");
	    employee.setLastName("Yanamadala");
	    employee.setEmail("devika@gmail.com");
	    employee.setDepartment("IT");
	    employee.setSalary(80000.0);
	
	    when(employeeRepository.save(employee)).thenReturn(employee);
	
	    Employee result = employeeService.saveEmployee(employee);
	
	    assertNotNull(result);
	    assertEquals("Devika123", result.getFirstName());
	    assertEquals("devika@gmail.com", result.getEmail());
	
	    verify(employeeRepository, times(1)).save(employee);
	}
	
	@Test
	void testGetEmployeeById() {

	    Employee employee = new Employee();
	    employee.setFirstName("Devika");
	    employee.setLastName("Yanamadala");

	    when(employeeRepository.findById(1L))
	            .thenReturn(java.util.Optional.of(employee));

	    Employee result = employeeService.getEmployeeById(1L);

	    assertNotNull(result);
	    assertEquals("Devika", result.getFirstName());

	    verify(employeeRepository, times(1)).findById(1L);
	}
	
	@Test
	void testGetEmployeeByIdNotFound() {

	    when(employeeRepository.findById(100L))
	            .thenReturn(java.util.Optional.empty());

	    ResourceNotFoundException exception = assertThrows(
	            ResourceNotFoundException.class,
	            () -> employeeService.getEmployeeById(100L));

	    assertEquals("Employee not found with id: 100",
	            exception.getMessage());

	    verify(employeeRepository, times(1)).findById(100L);
	}
	
	@Test
	void testUpdateEmployee() {
	
	    Employee existingEmployee = new Employee();
	    existingEmployee.setFirstName("Devika");
	    existingEmployee.setLastName("Old");
	    existingEmployee.setEmail("old@gmail.com");
	
	    Employee updatedEmployee = new Employee();
	    updatedEmployee.setFirstName("Devika");
	    updatedEmployee.setLastName("Yanamadala");
	    updatedEmployee.setEmail("devika@gmail.com");
	    updatedEmployee.setDepartment("IT");
	    updatedEmployee.setSalary(90000.0);
	
	    when(employeeRepository.findById(1L))
	            .thenReturn(java.util.Optional.of(existingEmployee));
	
	    when(employeeRepository.save(existingEmployee))
	            .thenReturn(existingEmployee);
	
	    Employee result = employeeService.updateEmployee(1L, updatedEmployee);
	
	    assertEquals("Yanamadala", result.getLastName());
	    assertEquals("devika@gmail.com", result.getEmail());
	    assertEquals("IT", result.getDepartment());
	    assertEquals(90000.0, result.getSalary());
	
	    verify(employeeRepository).findById(1L);
	    verify(employeeRepository).save(existingEmployee);
	}


	@Test
	void testUpdateEmployeeNotFound() {

	    Employee updatedEmployee = new Employee();

	    when(employeeRepository.findById(100L))
	            .thenReturn(java.util.Optional.empty());

	    ResourceNotFoundException exception = assertThrows(
	            ResourceNotFoundException.class,
	            () -> employeeService.updateEmployee(100L, updatedEmployee)
	    );

	    assertEquals("Employee not found with ID: 100", exception.getMessage());

	    verify(employeeRepository, never()).save(any(Employee.class));
	}


	@Test
	void testDeleteEmployee() {
	
	    Long employeeId = 1L;
	
	    employeeService.deleteEmployee(employeeId);
	
	    verify(employeeRepository, times(1))
	            .deleteById(employeeId);
	}

}
