package com.oglcnkrty.repository;

import com.oglcnkrty.entity.Employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {
    @Autowired
    private List<Employee> employeeList;

    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    public Employee getEmployeeById(String id) {
        Employee employee = null;
        for (Employee e : employeeList) {
            if (e.getId().equals(id)) {
                employee = e;
                break;
            }
        }
        return employee;
    }

    public List<Employee> getEmployeeByWithParams(String firstName, String lastName) {

        List<Employee> employeeListWithParams = new ArrayList();
        if (firstName == null && lastName == null) {
            return employeeList;
        }
        for (Employee e : employeeList) {
            if (firstName != null && lastName != null) {
                if (e.getFirstName().equalsIgnoreCase(firstName) && e.getLastName().equalsIgnoreCase(lastName)) {
                    employeeListWithParams.add(e);
                }
            }
            if (firstName != null && lastName == null) {
                if (e.getFirstName()
                        .equalsIgnoreCase(firstName)) {
                    employeeListWithParams.add(e);
                }
            }
            if (firstName == null && lastName != null) {
                if (e.getLastName().equalsIgnoreCase(lastName)) {
                    employeeList.add(e);
                }
            }
        }
        return employeeListWithParams;
    }

    public Employee saveEmployee(Employee employee) {
        employeeList.add(employee);
        return employee;
    }

    public Boolean deleteEmployee(String id) {
        for (Employee e : employeeList) {
            if (e.getId().equals(id)) {
                employeeList.remove(e);
                return true;
            }
        }
        return false;
    }

    public Employee updateEmployee(Employee employee) {
        for (Employee e : employeeList) {
            if (e.getId().equals(employee.getId())) {
                e.setFirstName(employee.getFirstName());
                e.setLastName(employee.getLastName());
                return employee;
            }
        }
        return null;
    }
}
