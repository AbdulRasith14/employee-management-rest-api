package com.rasith.employee.controller;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;

import com.rasith.employee.service.EmployeeService;
import com.rasith.employee.model.Employee;
import com.rasith.employee.model.ApiResponse;
import com.rasith.employee.util.ResponseUtil;

@WebServlet("/getAllEmployees")
public class EmployeeServlet extends HttpServlet {

    EmployeeService employeeService = new EmployeeService();

     @Override
    public void doGet(HttpServletRequest request,HttpServletResponse response)
             throws ServletException,IOException{

         try {
            List<Employee> employees = employeeService.getAllEmployees();

            ApiResponse apiResponse = new ApiResponse(
                    true,
                    " Employee Retrieved Successfully",
                    employees
            );
            ResponseUtil.sendJson(response,HttpServletResponse.SC_OK,apiResponse);
        }
        catch (Exception e) {

            e.printStackTrace();

            ApiResponse apiResponse = new ApiResponse(
                    false,
                    "Internal server error",
                    null
            );

            ResponseUtil.sendJson(response,HttpServletResponse.SC_INTERNAL_SERVER_ERROR,apiResponse);
        }

   }
}
