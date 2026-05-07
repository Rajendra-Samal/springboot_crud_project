package com.pritam.springproject.Controller;

import com.pritam.springproject.entity.Department;
import com.pritam.springproject.service.DepartmentService;
import com.pritam.springproject.service.DepartmentServiceImplmp;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    private final Logger LOGGER = (Logger) LoggerFactory.getLogger(DepartmentController.class);

    @PostMapping("/department")
    public Department SaveDepartment(@RequestBody Department department){
        return departmentService.saveDepartment(department);
    }
   @GetMapping("/department")
    public List<Department> fetchDepartmentList(){

       return departmentService.fetchDepartmentList();
   }
    @GetMapping("/departments{id}")
   public Department fetchDepartmentById(@PathVariable("id") Long departmentId){

        return departmentService.fetchDepartmentById(departmentId);
    }
     @DeleteMapping("/departments{id}")
    public String deleteDepartmentById(@PathVariable("id") Long departmentId){
       departmentService.DeleteDepartmentById(departmentId);
      return "department deleted successfully!";
    }
    @PutMapping("/departments{id}")
    public Department updateDepartment(@PathVariable("id") Long departmentId,
                                       @RequestBody Department department){
        return departmentService.updateDepartment(departmentId, department);

    }
    @GetMapping("/departments/name/{name}")
    public Department fetchDepartmentByName(@PathVariable("name") String departmentName){
       return departmentService.fetchDepartmentByName(departmentName);
    }

}
