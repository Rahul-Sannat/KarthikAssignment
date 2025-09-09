package com.karthik.KarthikAssignment.service;

import com.karthik.KarthikAssignment.dto.EmployeeDTO;
import com.karthik.KarthikAssignment.entity.Department;
import com.karthik.KarthikAssignment.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {
    Employee addEmployee(Employee employee);

    List<EmployeeDTO> retrieveAllEmployees();

    //Get Employee by Employee ID
    Employee retrieveEmployee(Long employeeId);

    Employee removeEmployee(Long employeeId);

    Employee modifyEmployeeDetail(Employee employee);

    Department getDepartmentByEmployee(Long employeeId);

    List<String> getEmployeeNamesByDepartment(Long deptId);
}
