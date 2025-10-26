package com.estn;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Enumeration;

@WebServlet("/InfoServlet")
public class InfoServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		    response.setContentType("text/html");
	        PrintWriter out = response.getWriter();
	        
	        out.println("<html>");
	        out.println("<head>");
	        out.println("<title>TP 1</title>");
	        out.println("</head>");
	        out.println("<body>");
	        out.println("<h1 align='center'> Les informations du client </h1>");
	        
	        out.println("<h5 align='center'> Type mime de la requête :  " + request.getContentType() + "</h5>");
	        out.println("<h5 align='center'>  Protocole de la requête :  " + request.getProtocol() + "</h5>");
	        out.println("<h5 align='center'>  Adresse IP du client :  " + request.getRemoteAddr() + "</h5>");
	        out.println("<h5 align='center'>  Nom du client :  " + request.getRemoteHost() + "</h5>");
	        out.println("<h5 align='center'> Nom du serveur qui a reçu la requête :  " + request.getServerName() + "</h5>");
	        out.println("<h5 align='center'>  port du serveur qui a reçu la requête :  " + request.getServerPort() + "</h5>");
	        out.println("<h5 align='center'> scheme :  " + request.getScheme() + "</h5>");
	         
	        out.println("<h4 align='center'> Liste des parametres </h4>");
	        
	        for(Enumeration<String> params = request.getParameterNames();params.hasMoreElements();) {
	        	String param = params.nextElement();
	        
	        	out.println("<p align='center'>" + param + " : " + request.getParameter(param) + "</p>");
	        }
	        
	        out.println("</body>");
	        out.println("</html>");
	}
}
