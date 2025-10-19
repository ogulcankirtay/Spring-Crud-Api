package com.oglcnkrty.config;

import com.oglcnkrty.entity.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
@Configuration
public class AppConfig {
@Bean
    public List<Employee> employeeList(){
        List<Employee> employeeList= new ArrayList<>();
        employeeList.add(new Employee("1","oglcn","Krty"));
        employeeList.add(new Employee("2","Brl","Krty"));
        employeeList.add(new Employee("3","Hyry","Krty"));
        employeeList.add(new Employee("4","Abdllh","Krty"));
        return employeeList;
    }
}
