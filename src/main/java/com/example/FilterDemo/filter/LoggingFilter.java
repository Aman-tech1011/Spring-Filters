package com.example.FilterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
public class LoggingFilter implements Filter {
    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain) throws IOException, ServletException {

               System.out.println("Logging request enterred");
               chain.doFilter(request,response);
               System.out.println("request existing");

   // request logs
        HttpServletRequest request1=(HttpServletRequest) request;
        System.out.println("Request Method : "+request1.getMethod());
        System.out.println("Request URI : " +request1.getRequestURI());
   // response logs
        HttpServletResponse response1=(HttpServletResponse) response;
        System.out.println("Response Code : "+response1.getStatus());

    }
}
