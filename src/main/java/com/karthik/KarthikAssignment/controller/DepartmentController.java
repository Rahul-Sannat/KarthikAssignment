package com.karthik.KarthikAssignment.controller;

import com.karthik.KarthikAssignment.entity.Department;
import com.karthik.KarthikAssignment.entity.Employee;
import com.karthik.KarthikAssignment.service.DepartmentService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.retrieveDepartments());
    }

    @PostMapping("/addDepartment")
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        Department departmentAddition = departmentService.addDepartment(department);
        return ResponseEntity.ok(departmentAddition);
    }

    @GetMapping("/getDepartment/{deptId}")
    public ResponseEntity<Department> getDepartmentByDepartmentId(@PathVariable Long deptId) {
        Department departmentById = departmentService.getDepartmentById(deptId);
        return ResponseEntity.ok(departmentById);
    }

    @PutMapping("/modifyDepartment")
    public ResponseEntity<Department> updateDepartment(@RequestBody Department department) {
        Department modifyDepartment = departmentService.modifyDepartment(department);
        return ResponseEntity.ok(modifyDepartment);
    }

    @DeleteMapping("/deleteDepartment/{deptId}")
    public ResponseEntity<Department> deleteDepartment(@PathVariable Long deptId) {
        return ResponseEntity.ok(departmentService.removeDepartment(deptId));
    }

    @GetMapping("/getEmployeesByDepartment/{deptId}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable Long deptId) {
        return ResponseEntity.ok(departmentService.getEmployeesByDepartment(deptId));
    }
}
