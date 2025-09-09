package com.karthik.KarthikAssignment.controller;

import com.karthik.KarthikAssignment.dto.EmployeeDTO;
import com.karthik.KarthikAssignment.entity.Department;
import com.karthik.KarthikAssignment.entity.Employee;
import com.karthik.KarthikAssignment.service.EmployeeService;
import com.karthik.KarthikAssignment.service.EmployeeServiceImpl;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/allEmployees")
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.retrieveAllEmployees();
    }

    @PostMapping("/addEmployee")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        Employee employeeDetails = employeeService.addEmployee(employee);
        return ResponseEntity.ok(employeeDetails);
    }

    @GetMapping("/getEmployee/{employeeId}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long employeeId) {
        Employee employeeDetail = employeeService.retrieveEmployee(employeeId);
        return ResponseEntity.ok(employeeDetail);
    }

    @PutMapping("/update")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee) {
        Employee employeeDetailUpdate = employeeService.modifyEmployeeDetail(employee);
        return ResponseEntity.ok(employeeDetailUpdate);
    }

    @DeleteMapping("/delete/{employeeId}")
    public ResponseEntity<Employee> deleteEmployee(@PathVariable Long employeeId) {
        Employee employeeRemove = employeeService.removeEmployee(employeeId);
        return ResponseEntity.ok(employeeRemove);
    }

    @GetMapping("/getDepartmentByEmployee/{employeeId}")
    public ResponseEntity<Department> getDepartmentByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeService.getDepartmentByEmployee(employeeId));
    }

    @GetMapping("/getEmployeeNameByDepartment/{deptId}")
    public List<String> getEmployeeNameByDepartment(@PathVariable Long deptId) {
        return employeeService.getEmployeeNamesByDepartment(deptId);
    }
}
