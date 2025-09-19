package com.my_first_project.employee_crud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

@Autowired
EmpRepository empRepository;
    public Employee saveEmployee(Employee employee) {
     Employee empSave = empRepository.save(employee);
     return empSave;
    }

    public List<Employee> getAllEmployees() {
        List<Employee> empFetch = empRepository.findAll();
        return empFetch;
    }

    public Employee getEmployeeByContact(Integer contact) {
        Example<? extends Employee> example = Example.of(new Employee(null, null, null, contact));
        boolean exist = empRepository.exists(example);
        if(exist){
            Employee employee = empRepository.findByContactId(contact);
            return employee;
        }
        return null;
    }
}
