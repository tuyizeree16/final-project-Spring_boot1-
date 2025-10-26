package net.javaguide.Employee.service.impl;

import lombok.AllArgsConstructor;
import net.javaguide.Employee.dto.EmployeeDto;
import net.javaguide.Employee.entity.Employee;
import net.javaguide.Employee.exception.ResourseNotFoundException;
import net.javaguide.Employee.mapper.EmployeeMapper;
import net.javaguide.Employee.repository.EmployeeRepository;
import net.javaguide.Employee.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// 1. Removed the 'abstract' keyword to allow Spring to create a bean
@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        // NOTE: Please ensure 'mapToEmplyee' is correctly spelled as 'mapToEmployee' in your mapper class
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()->
                        new ResourseNotFoundException("Employee is not exist:" + employeeId));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    // 2. Added the mandatory implementation for getAllEmployees()
    @Override
    public List<EmployeeDto> getAllEmployees() {

        // Fetch all Employee Entities from the database
        List<Employee> employees = employeeRepository.findAll();

        // Map the L  ist of Employee Entities to a List of Employee DTOs
        // Assuming EmployeeMapper has a static method mapToEmployeeDto
        return employees.stream()
                .map(EmployeeMapper::mapToEmployeeDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                ()-> new ResourseNotFoundException("Employee is not exist to the given ID" +employeeId)
        );
        employee.setFirstname(updatedEmployee.getFirstname());
        employee.setLastname(updatedEmployee.getLastname());
        employee.setEmail(updatedEmployee.getEmail());
        employeeRepository.save(employee);
        Employee updatedEmployeeobj=employeeRepository.save(employee);
        return null;
    }

    @Override
    public void deleteEmployee(Long employeeId) {
            Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                    ()-> new ResourseNotFoundException("Employee is not exist to the given ID" +employeeId)
            );
            employeeRepository.deleteById(employeeId);
    }
}