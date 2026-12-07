package com.rasith.employee.controller;

import com.rasith.employee.model.ApiResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;

import com.rasith.employee.service.EmployeeService;
import com.rasith.employee.model.Employee;
import com.rasith.employee.util.ResponseUtil;

@WebServlet("/getEmployee")
public class GetEmployeeByIdServlet extends HttpServlet{
    EmployeeService employeeService = new EmployeeService();

    @Override
    public void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException{

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Employee employees = employeeService.getEmployeeById(id);


            if (employees == null) {

                ApiResponse apiResponse = new ApiResponse(
                        false,
                        "Employee not found",
                        null
                );
                ResponseUtil.sendJson(response,HttpServletResponse.SC_NOT_FOUND,apiResponse);
                return;
            }

            ApiResponse apiResponse = new ApiResponse(
                    true,
                    "Employee retrieved Successfully",
                    employees
            );
            ResponseUtil.sendJson(response,HttpServletResponse.SC_OK,apiResponse);
        }
        catch (NumberFormatException e) {

            ApiResponse apiResponse = new ApiResponse(
                    false,
                    "Invalid employee ID",
                    null
            );
            ResponseUtil.sendJson(response,HttpServletResponse.SC_BAD_REQUEST,apiResponse);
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
