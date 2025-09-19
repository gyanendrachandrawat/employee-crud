package com.my_first_project.employee_crud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee-details")
public class EmpController {
    @Autowired
    EmployeeService employeeService;


@PostMapping("/saveEmployee")
    public Employee saveEmployee(@RequestBody Employee employee){
    Employee emp = employeeService.saveEmployee(employee);
    return emp;
}

@GetMapping("/getMethod")
    public List<Employee> getAllEmployees(){
    List<Employee> emp = employeeService.getAllEmployees();
    return emp;
}
@GetMapping("/getMethodContact")
    public Employee getEmployeeByContact(@RequestParam Integer contact){
    Employee employeeContact = employeeService.getEmployeeByContact(contact);
    return employeeContact;
}









}
