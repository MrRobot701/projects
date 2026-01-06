package com.core.controller;

import com.core.container.ComponentContainer;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;

public class FrontController extends HttpServlet {

    private ComponentContainer componentContainer;

    @Override
    public void init() {
        this.componentContainer = new ComponentContainer();
    }


    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String result = Arrays.toString(componentContainer.getComponentProvider()
                .getComponentClasses().toArray());
        System.out.println(result);
        componentContainer.resolveGet(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) {

    }
}
