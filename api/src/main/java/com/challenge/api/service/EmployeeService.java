package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        EmployeeImpl emp1 = new EmployeeImpl();
        emp1.setUuid(UUID.randomUUID());
        emp1.setFirstName("Jack");
        emp1.setLastName("Ferreri");
        emp1.setFullName("Jack Ferreri");
        emp1.setSalary(130000);
        emp1.setAge(21);
        emp1.setJobTitle("Software Engineer");
        emp1.setEmail("jack.ferreri@example.com");
        emp1.setContractHireDate(Instant.now());
        employees.add(emp1);

        EmployeeImpl emp2 = new EmployeeImpl();
        emp2.setUuid(UUID.randomUUID());
        emp2.setFirstName("Jimmy");
        emp2.setLastName("Rose");
        emp2.setFullName("Jimmy Rose");
        emp2.setSalary(100000);
        emp2.setAge(30);
        emp2.setJobTitle("Software Engineer");
        emp2.setEmail("jimmy.rose@example.com");
        emp2.setContractHireDate(Instant.now());
        employees.add(emp2);

        EmployeeImpl emp3 = new EmployeeImpl();
        emp3.setUuid(UUID.randomUUID());
        emp3.setFirstName("Ana");
        emp3.setLastName("Abalo");
        emp3.setFullName("Ana Abalo");
        emp3.setSalary(85000);
        emp3.setAge(30);
        emp3.setJobTitle("Software Engineer");
        emp3.setEmail("ana.abalo@example.com");
        emp3.setContractHireDate(Instant.now());
        employees.add(emp3);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        for (Employee employee : employees) {
            if (employee.getUuid().equals(uuid)) {
                return employee;
            }
        }
        return null;
    }

    public Employee createEmployee(Employee employee) {
        employee.setUuid(UUID.randomUUID());
        employees.add(employee);
        return employee;
    }
}
