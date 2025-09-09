package com.karthik.KarthikAssignment.repository;

import com.karthik.KarthikAssignment.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    @Query("Select e.employeeName from Employee e where e.dept.deptId = :deptId")
    List<String> findEmployeeNamesByDepartment(@Param("deptId") Long deptId);
}
