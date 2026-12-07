package com.rasith.employee.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;

import com.rasith.employee.service.EmployeeService;
import com.rasith.employee.model.Employee;
import com.rasith.employee.model.ApiResponse;
import com.rasith.employee.util.ResponseUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {

    EmployeeService employeeService = new EmployeeService();

    @Override
    public void doPost(HttpServletRequest request,HttpServletResponse response)
        throws ServletException,IOException{

      Employee employee;
      ObjectMapper mapper = new ObjectMapper();

      try {
          employee = mapper.readValue(request.getReader(), Employee.class);

          if (employee.getName() == null || employee.getName().trim().isEmpty()) {

              ApiResponse apiResponse = new ApiResponse(
                      false,
                      "Name is required",
                      null
              );
              ResponseUtil.sendJson(response,HttpServletResponse.SC_BAD_REQUEST,apiResponse);
              return;
          }

          if (employee.getDepartment() == null ||
                  employee.getDepartment().trim().isEmpty()) {

              ApiResponse apiResponse = new ApiResponse(
                      false,
                      "Department is required",
                      null
              );
              ResponseUtil.sendJson(response,HttpServletResponse.SC_BAD_REQUEST,apiResponse);
              return;
          }

          if (employee.getSalary() < 0) {

              ApiResponse apiResponse = new ApiResponse(
                      false,
                      "Salary cannot be negative",
                      null
              );
              ResponseUtil.sendJson(response,HttpServletResponse.SC_BAD_REQUEST, apiResponse);
              return;
          }

          boolean result = employeeService.addEmployee(employee);

          if (result) {

              ApiResponse apiResponse = new ApiResponse(
                      true,
                      "Employee added successfully",
                      employee
              );
              ResponseUtil.sendJson(response,HttpServletResponse.SC_CREATED,apiResponse);

          } else {

              ApiResponse apiResponse = new ApiResponse(
                      false,
                      "Failed to create employee",
                      null
              );
              ResponseUtil.sendJson(response,HttpServletResponse.SC_INTERNAL_SERVER_ERROR,apiResponse);
          }
      }catch(JsonProcessingException e){
          e.printStackTrace();

          ApiResponse apiResponse = new ApiResponse(
                  false,
                  "Invalid JSON request",
                  null
          );
          ResponseUtil.sendJson(response,HttpServletResponse.SC_BAD_REQUEST,apiResponse);
          return;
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
