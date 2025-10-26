package com.estn;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;


@WebServlet("/SimpleServlet")
public class SimpleServlet implements Servlet {

	@Override
	public void destroy() {	
	}
	
	@Override
	public ServletConfig getServletConfig() {
		return null;
		
	}
	
	@Override
	public String getServletInfo() {
		
		return null;
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		
	}

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		arg1.setContentType("text/html");
        PrintWriter out = arg1.getWriter();
        
        out.println("<html>");
        out.println("<head>");
        out.println("<title>TP 2</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1 align='center'> Simple Servlet </h1>");
        
        for(Enumeration<String> paramss = arg0.getServletContext().getInitParameterNames();paramss.hasMoreElements();) {
        	String param = paramss.nextElement();
        	out.println("<p align='center'>" + param + " : " + arg0.getServletContext().getInitParameter(param) + "</p>");
        }
        
        out.println("</body>");
        out.println("</html>");
	}
}




