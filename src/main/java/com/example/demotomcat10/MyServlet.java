package com.example.demotomcat10;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

// Notice the jakarta.servlet.annotation.WebServlet package
@WebServlet(name = "helloServlet", value = "/hello")
public class MyServlet extends HttpServlet {

    // Simple doGet implementation
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.getWriter().write("Hello from a Jakarta EE 10 Servlet on Tomcat 10!");
    }
}