package com.example.controllers;

import com.core.annotation.MyComponent;
import com.core.annotation.RequestMapping;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@MyComponent
public class DummyController {

    @RequestMapping(value = "/hello", method = "GET", headers = {"key=val"})
    public void doSomething(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("Wow I'm inside dummy controller yay!");
        response.setContentType("text/plain");
        PrintWriter writer = response.getWriter();
        writer.println("Hello Bitch");
        writer.flush();
    }

    @RequestMapping("/fuck")
    public void doAnotherShit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }
}
