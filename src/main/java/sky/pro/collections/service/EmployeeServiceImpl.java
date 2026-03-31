package sky.pro.collections.service;

import org.springframework.stereotype.Service;
import sky.pro.collections.exceptions.ArraysIsFull;
import sky.pro.collections.exceptions.EmployeeAlreadyAdded;
import sky.pro.collections.exceptions.EmployeeNotFound;
import sky.pro.collections.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final int MAX_SIZE = 5;
    //private final ArrayList<Employee> employees = new ArrayList<>();
    private final Map<String, Employee> employees = new HashMap<>();

    @Override
    public Employee addEmployee(String firstName, String lastName) {
        Employee addedEmployee = new Employee(firstName, lastName);
        if (employees.containsValue(addedEmployee)) {
            throw new EmployeeAlreadyAdded("Такой сотрудник уже есть в списке");
        }
        String key = getKey(firstName, lastName);
        if (employees.size() >= MAX_SIZE) {
            throw new ArraysIsFull("Список переполнен");
        }
        employees.put(key, addedEmployee);
        return addedEmployee;
    }

    @Override
    public Employee removeEmployee(String firstName, String lastName) {
        Employee removedEmployee = new Employee(firstName, lastName);
        if(!employees.containsValue(removedEmployee)) {
            throw new EmployeeNotFound("Такого сотрудника нет в списке");
        }
        String key = getKey(firstName, lastName);
        employees.remove(key, removedEmployee);
        return removedEmployee;
    }

    @Override
    public Employee findEmployee(String firstName, String lastName) {
        Employee foundEmployee = new Employee(firstName, lastName);
        if(!employees.containsValue(foundEmployee)) {
            throw new EmployeeNotFound("Такого сотрудника нет в списке");
        }
        return foundEmployee;
    }

    @Override
    public Map<String, Employee> getEmployees() {
        return employees;
    }

    public static String getKey(String firstName, String lastName) {
        return firstName + lastName;
    }
}
    /*
    @Override
    public Employee addEmployee(String firstName, String lastName) {
        Employee addedEmployee = new Employee(firstName, lastName);
        if(employees.contains(addedEmployee)) {
            throw new EmployeeAlreadyAdded("Такой сотрудник уже есть в списке");
        }
        if(employees.size() >= MAX_SIZE) {
            throw new ArraysIsFull("Список переполнен");
        }
        employees.add(addedEmployee);
        return addedEmployee;
    }

    @Override
    public Employee removeEmployee(String firstName, String lastName) {
        Employee removedEmployee = new Employee(firstName, lastName);
        if(!employees.contains(removedEmployee)) {
            throw new EmployeeNotFound("Такого сотрудника нет в списке");
        }
        employees.remove(removedEmployee);
        return removedEmployee;
    }

    @Override
    public Employee findEmployee(String firstName, String lastName) {
        Employee foundEmployee = new Employee(firstName, lastName);
        if(!employees.contains(foundEmployee)) {
            throw new EmployeeNotFound("Такого сотрудника нет в списке");
        }
        /*
        Employee result = null;
        for (Employee employee : employees) {
            if(employee.equals(findedEmployee)) {
                return findedEmployee;
            }
        }
        return result;


        return foundEmployee;
    }

    @Override
    public List<Employee> getEmployees() {
        return employees;
    }

     */
