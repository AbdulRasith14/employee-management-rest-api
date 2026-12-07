package com.rasith.employee.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;

import com.rasith.employee.service.EmployeeService;
import com.rasith.employee.model.ApiResponse;
import com.rasith.employee.util.ResponseUtil;

@WebServlet("/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet{

    EmployeeService employeeService = new EmployeeService();

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response)
        throws ServletException,IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            boolean result = employeeService.deleteEmployee(id);

            if (result) {
                ApiResponse apiResponse = new ApiResponse(
                        true,
                        "Employee deleted Successfully",
                        null
                );
                ResponseUtil.sendJson(response, HttpServletResponse.SC_OK, apiResponse);

            } else {
                ApiResponse apiResponse = new ApiResponse(
                        false,
                        "Employee Not Found",
                        null
                );

                ResponseUtil.sendJson(response, HttpServletResponse.SC_NOT_FOUND, apiResponse);
            }
        } catch (NumberFormatException e) {

            ApiResponse apiResponse = new ApiResponse(
                    false,
                    "Invalid employee ID",
                    null
            );
            ResponseUtil.sendJson(response, HttpServletResponse.SC_BAD_REQUEST, apiResponse);

        } catch (Exception e) {

            e.printStackTrace();

            ApiResponse apiResponse = new ApiResponse(
                    false,
                    "Internal server error",
                    null
            );
            ResponseUtil.sendJson(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, apiResponse);
        }
    }
}
