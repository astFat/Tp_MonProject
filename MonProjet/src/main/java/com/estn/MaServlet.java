package com.estn;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import java.io.*;
import java.util.Date;
import jakarta.servlet.http.*;

@WebServlet("/Hello")

public class MaServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Ma Premiere Servlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1 align='center'> Bonjour le monde </h1>");
        out.println("<h2 align='center'> la date d'aujourd'hui " + new Date() + "</h2>");
        out.println("</body>");
        out.println("</html>");
        
	}
}
