package com.karthik.KarthikAssignment.service;

import com.karthik.KarthikAssignment.entity.Department;
import com.karthik.KarthikAssignment.entity.Employee;
import com.karthik.KarthikAssignment.exception.ResourceNotFoundException;
import com.karthik.KarthikAssignment.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DepartmentServiceImpl implements DepartmentService{

    @Autowired
    private DepartmentRepo departmentRepo;
    @Override
    public Department addDepartment(Department department) {
        return departmentRepo.save(department);
    }

    @Override
    public List<Department> retrieveDepartments() {
        return departmentRepo.findAll();
    }

    @Override
    public Department getDepartmentById(Long deptId) {
        Department existingDept = departmentRepo.findById(deptId).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return existingDept;
    }

    @Override
    public Department removeDepartment(Long deptId) {
        Department existingDept = departmentRepo.findById(deptId).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        departmentRepo.deleteById(deptId);
        return existingDept;
    }

    @Override
    public Department modifyDepartment(Department department) {
        Department existingDept = departmentRepo.findById(department.getDeptId()).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        existingDept.setDeptName(existingDept.getDeptName());
        existingDept.setHead(existingDept.getHead());
        return existingDept;
    }

    @Override
    public List<Employee> getEmployeesByDepartment(Long deptId) {
        Department existingDept = departmentRepo.findById(deptId).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return existingDept.getHead();
    }
}
