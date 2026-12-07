package com.rasith.employee.service;
import com.rasith.employee.dao.EmployeeDAO;
import com.rasith.employee.model.Employee;
import java.util.*;

public class EmployeeService {
   private EmployeeDAO employeeDao;

   public EmployeeService(){
       employeeDao = new EmployeeDAO();
   }

   //add employees
   public boolean addEmployee(Employee employee){

       validateEmployee(employee);

       return employeeDao.addEmployee(employee);
   }

    //Get All Employess
    public List<Employee> getAllEmployees(){
        return employeeDao.getAllEmployees();
    }

    //Get Employee By ID
    public Employee getEmployeeById(int id){
       return employeeDao.getEmployeeById(id);
    }

    //Update employee
    public boolean updateEmployee(Employee employee){

       validateEmployee(employee);

        return employeeDao.updateEmployee(employee);
    }

    //Delete Employee
    public boolean deleteEmployee(int id){

       return employeeDao.deleteEmployee(id);
    }

    //validation method
    private void validateEmployee(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException("Employee data is Required");
        }

        if (employee.getName() == null || employee.getName().isBlank()){
            throw new IllegalArgumentException("Name is Required");
        }
        if(employee.getDepartment() == null || employee.getDepartment().isBlank()){
            throw new IllegalArgumentException("Department is Required");
        }
        if(employee.getSalary() <= 0) {
            throw new IllegalArgumentException("Salary must greater than 0");
        }


    }
}
