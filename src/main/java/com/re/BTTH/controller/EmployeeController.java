package com.re.BTTH.controller;

import com.re.BTTH.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public String showEmployeeList(Model model) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(1, "Nguyen Van A", "IT", 12000));
        employeeList.add(new Employee(2, "Tran Thi B", "HR", 8500));
        employeeList.add(new Employee(3, "Le Van C", "Finance", 15000));

        model.addAttribute("employees",employeeList);
        return "employee-list";
    }
}
