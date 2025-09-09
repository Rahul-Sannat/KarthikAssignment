package com.karthik.KarthikAssignment.service;

import com.karthik.KarthikAssignment.entity.Department;
import com.karthik.KarthikAssignment.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DepartmentService {

    Department addDepartment(Department department);

    List<Department> retrieveDepartments();

    Department getDepartmentById(Long deptId);

    Department removeDepartment(Long deptId);

    Department modifyDepartment(Department department);

    List<Employee> getEmployeesByDepartment(Long deptId);
}
