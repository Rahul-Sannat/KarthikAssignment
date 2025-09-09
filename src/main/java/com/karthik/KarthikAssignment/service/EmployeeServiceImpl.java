package com.karthik.KarthikAssignment.service;

import com.karthik.KarthikAssignment.dto.EmployeeDTO;
import com.karthik.KarthikAssignment.entity.Department;
import com.karthik.KarthikAssignment.entity.Employee;
import com.karthik.KarthikAssignment.exception.ResourceNotFoundException;
import com.karthik.KarthikAssignment.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;
    @Override
    public Employee addEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public List<EmployeeDTO> retrieveAllEmployees() {
        List<Employee> employeeList = employeeRepo.findAll();
        return employeeList.stream().map(emp -> new EmployeeDTO(emp.getEmployeeId(), emp.getEmployeeName(), emp.getEmployeeEmail(), emp.getDept().getDeptName())).collect(Collectors.toList());
    }

    @Override
    public Employee retrieveEmployee(Long employeeId) {
        return employeeRepo.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    @Override
    public Employee removeEmployee(Long employeeId) {
        Employee existingEmployee = employeeRepo.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        employeeRepo.deleteById(employeeId);
        return existingEmployee;
    }

    @Override
    public Employee modifyEmployeeDetail(Employee employee) {
        Long employeeId = employee.getEmployeeId();
        Employee existingEmployee = employeeRepo.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Resource not foung"));
        existingEmployee.setEmployeeName(employee.getEmployeeName());
        existingEmployee.setEmployeeEmail(employee.getEmployeeEmail());
        return employeeRepo.save(existingEmployee);
    }

    @Override
    public Department getDepartmentByEmployee(Long employeeId) {
        Employee existingEmployee = employeeRepo.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return existingEmployee.getDept();
    }

    @Override
    public List<String> getEmployeeNamesByDepartment(Long deptId) {
        return employeeRepo.findEmployeeNamesByDepartment(deptId);
    }
}
