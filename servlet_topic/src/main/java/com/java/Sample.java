package com.java;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/t")
public class Sample extends GenericServlet {
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("Hi 12345");
		
		String name = req.getParameter("name");
		int age = Integer.parseInt(req.getParameter("age"));
		int mobile = Integer.parseInt(req.getParameter("mobile"));
		
		PrintWriter writer = res.getWriter();
		writer.print("<html><body>");
		writer.print("<h1> Name:" +name+"</h1>");
		writer.print("<h1> Age:" +age+ "</h1>");
		writer.print("<h1> Mobile:" +mobile+ "</h1>");
		writer.print("</html></body>");
	}
}
