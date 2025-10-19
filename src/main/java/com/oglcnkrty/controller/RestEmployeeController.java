package com.oglcnkrty.controller;

import com.oglcnkrty.entity.Employee;
import com.oglcnkrty.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/employee")
public class RestEmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping(value = "/list")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/list/{id}")
    public Employee getEmployeeById(@PathVariable(name = "id", required = true) String id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/with-params")
    public List<Employee> getEmployeeByWithParams(@RequestParam(name = "firstName", required = false) String firstName,
                                                  @RequestParam(name = "lastName", required = false) String lastName) {
        return employeeService.getEmployeeByWithParams(firstName, lastName);
    }

    @PostMapping("/save-employee")
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @DeleteMapping("/delete-employee/{id}")
    public Boolean deleteEmployee(@PathVariable(name = "id") String id) {
        return employeeService.deleteEmployee(id);
    }

    @PutMapping("/update-employee/{id}")
    public Employee updateEmployee(@PathVariable(name = "id") String id, @RequestBody Employee employee) {
        return employeeService.updateEmployee(employee);
    }
}
