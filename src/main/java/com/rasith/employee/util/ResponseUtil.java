package com.rasith.employee.util;
import com.rasith.employee.model.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

public class ResponseUtil {
    public static void sendJson(HttpServletResponse response, int statusCode, ApiResponse apiResponse)
      throws IOException
    {
          ObjectMapper mapper = new ObjectMapper();

          response.setContentType("application/json");
          response.setStatus(statusCode);
          mapper.writeValue(response.getWriter(),apiResponse);

    }
}
