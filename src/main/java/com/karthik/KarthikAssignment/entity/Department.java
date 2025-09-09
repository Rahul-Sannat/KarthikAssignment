package com.karthik.KarthikAssignment.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deptId;

    private String deptName;
    @OneToMany(mappedBy = "dept")
    private List<Employee> head = new ArrayList<>();

    public Department(Long deptId, String deptName, List<Employee> head) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.head = head;
    }

    public Department() {
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public List<Employee> getHead() {
        return head;
    }

    public void setHead(List<Employee> head) {
        this.head = head;
    }

    @Override
    public String toString() {
        return "Department{" +
                "deptId=" + deptId +
                ", deptName='" + deptName + '\'' +
                ", head=" + head +
                '}';
    }
}
