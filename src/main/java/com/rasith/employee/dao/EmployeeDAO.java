package com.rasith.employee.dao;

import com.rasith.employee.util.DBConnection;
import com.rasith.employee.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.sql.Statement;

public class EmployeeDAO {

    //Add Employee DAO
    public boolean addEmployee(Employee employee) {

        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql,
                     Statement.RETURN_GENERATED_KEYS
             )) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getDepartment());
            ps.setDouble(3, employee.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        employee.setId(rs.getInt(1));
                    }
                }

                return true;
            }

            return false;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //Get All Employees DAO
    //Get Employee By ID DAO

    public List<Employee> getAllEmployees(){
        List<Employee> employees = new ArrayList<>();

        String sql ="SELECT * FROM employees";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){


            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                Employee employee = new Employee(name,department,salary);
                employee.setId(id);
                employees.add(employee);
            }
            rs.close();

            return employees;
        }
        catch(SQLException e){
            e.printStackTrace();
            return employees;
        }
    }
    public Employee getEmployeeById(int id){
        String sql = "SELECT * FROM employees WHERE id = ?";

        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);

            try(ResultSet rs = ps.executeQuery();) {


                if (rs.next()) {

                    int employeeId = rs.getInt("id");
                    String name = rs.getString("name");
                    String department = rs.getString("department");
                    double salary = rs.getDouble("salary");

                    Employee employee = new Employee(name, department, salary);
                    employee.setId(employeeId);

                    return employee;
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();

        }
        return null;
    }

    //Update Employee DAO
    public boolean updateEmployee(Employee employee){
        String sql = "UPDATE employees SET name = ?, department = ?, salary = ? WHERE id = ?";

        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getDepartment());
            ps.setDouble(3, employee.getSalary());
            ps.setInt(4,employee.getId());

            int rows = ps.executeUpdate();

            return rows > 0;

        }
        catch (SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    //Delete Employee By ID DAO
    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);
            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
