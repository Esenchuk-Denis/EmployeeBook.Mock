package com.homework.homework.service;

import com.homework.homework.exception.EmployeeAlreadyAddedException;
import com.homework.homework.exception.EmployeeNotFoundException;
import com.homework.homework.exception.EmployeeStorageIsFullException;
import com.homework.homework.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    private static final int maxEmployees = 10; // Константа с максимальным количеством сотрудников
    private final List<Employee> employees = new ArrayList<>();  // Коллекция для хранения сотрудников


public Employee addEmployee(String firstName, String lastName, int department, double salary) {
    if (employees.size() >= maxEmployees) {
        throw new EmployeeStorageIsFullException("Превышено максимальное количество сотрудников.");
    }

    Employee employee = new Employee(firstName, lastName, department, salary);
    if (employees.contains(employee)) {
        throw new EmployeeAlreadyAddedException("Сотрудник " + firstName + " " + lastName + " уже добавлен.");
    }

    employees.add(employee);
    return employee;
}

    public Employee removeEmployee(String firstName, String lastName, int department, double salary) {
        Employee employeeToRemove = new Employee(firstName, lastName, department, salary);
        if (!employees.contains(employeeToRemove)) {
            throw new EmployeeNotFoundException("Сотрудник " + firstName + " " + lastName + " не найден.");
        }

        employees.remove(employeeToRemove);
        return employeeToRemove;
    }

    public Employee findEmployee(String firstName, String lastName, int department, double salary) {
        Employee employeeToFind = new Employee(firstName, lastName, department, salary);
        for (Employee employee : employees) {
            if (employee.equals(employeeToFind)) {
                return employee;
            }
        }

        throw new EmployeeNotFoundException("Сотрудник " + firstName + " " + lastName + " не найден.");
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public int getMaxEmployees() {
        return maxEmployees;
    }
}

