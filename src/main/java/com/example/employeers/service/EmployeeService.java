package com.example.employeers.service;

import com.example.employeers.model.Employee;
import com.example.employeers.exception.InvalidInputException;
import com.example.employeers.model.Employee;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static org.apache.commons.lang3.StringUtils.isAlpha;

@Service
public class EmployeeService {

    private static final int MAX_EMPLOYEES = 10;
    private static final Map<String, Employee> employees = new HashMap<>();

    public EmployeeService() {
        employees.put("Kentucky Fried", new Employee("Kentucky", "Fried", 1, 5000));
        employees.put("Bugha", new Employee("Kyle", "Bugha", 2, 60000));
        employees.put("Mongraal", new Employee("Kyle", "Mongraal", 3, 550000));
        employees.put("Ninja", new Employee("Tyler", "Ninja", 4, 450000));
        employees.put("Tfue", new Employee("Turner", "Tfue", 5, 775000));
        employees.put("Clix", new Employee("Cody", "Clix", 6, 30000));
        employees.put("MrSavage", new Employee("Martin", "MrSavage", 7, 500000));
        employees.put("Mitro", new Employee("Diman", "Mitro", 8, 900000));
        employees.put("Benjyfishy", new Employee("Davidka", "Benjyfishy", 9, 800000));
        employees.put("Dakotaz", new Employee("Brett", "Dakotaz", 10, 85000));
    }

    public Map<String, Employee> getEmployees() {
        return employees;
    }

    public int getMaxEmployees() {
        return MAX_EMPLOYEES;
    }

    public Employee findEmployee(String firstName, String lastName) {
        validateInput(firstName, lastName);
        String fullName = firstName + " " + lastName;
        return employees.get(fullName);
    }

    public boolean removeEmployee(String firstName, String lastName) {
        validateInput(firstName, lastName);
        String fullName = firstName + " " + lastName;
        if (employees.containsKey(fullName)) {
            employees.remove(fullName);
            return true;
        }
        return false;
    }

    public boolean addEmployee(String firstName, String lastName, int department, int salary) {
        validateInput(firstName, lastName);

        if (employees.size() >= MAX_EMPLOYEES) return false;
        String fullName = firstName + " " + lastName;
        if (employees.containsKey(fullName)) return false;

        employees.put(fullName, new Employee(firstName, lastName, department, salary));
        return true;
    }

    private void validateInput(String firstName, String lastName) {
        if (!isAlpha(firstName) || !isAlpha(lastName)) {
            throw new InvalidInputException();
        }
    }

}