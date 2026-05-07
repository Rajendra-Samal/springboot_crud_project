package com.pritam.springproject.service;

import com.pritam.springproject.entity.Department;

import java.util.List;

public interface DepartmentService {
   public   Department saveDepartment(Department department);

   public List<Department> fetchDepartmentList();

    public Department fetchDepartmentById(Long departmentId);

    public void DeleteDepartmentById(Long departmentId);

    public Department updateDepartment(Long departmentId, Department department);

    public Department fetchDepartmentByName(String departmentName);
}
