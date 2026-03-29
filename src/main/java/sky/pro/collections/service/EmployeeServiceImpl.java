package sky.pro.collections.service;

import org.springframework.stereotype.Service;
import sky.pro.collections.exceptions.ArraysIsFull;
import sky.pro.collections.exceptions.EmployeeAlreadyAdded;
import sky.pro.collections.exceptions.EmployeeNotFound;
import sky.pro.collections.model.Employee;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final int MAX_SIZE = 5;
    private final ArrayList<Employee> employees = new ArrayList<>();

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

         */

        return foundEmployee;
    }

    @Override
    public List<Employee> getEmployees() {
        return employees;
    }
}
