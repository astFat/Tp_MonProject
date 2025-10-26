package com.estn;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ActionPage")
public class ActionPage extends HttpServlet {
		
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        
            out.println("<html>");
            out.println("<head><title>Addition</title></head>");
            out.println("<body>");
            out.println("<h2 align='center'>Formulaire d'addition</h2>");
            
            formulaire(out);
            
            out.println("</body>");
            out.println("</html>");
        }
    
	
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        
	            int op1 = Integer.parseInt(req.getParameter("param1"));
	            int op2 = Integer.parseInt(req.getParameter("param2"));

	            int resultat = op1 + op2 ;

	            
	                resp.setContentType("text/html");
	                PrintWriter out = resp.getWriter();
	                
	                out.println("<html>");
	                out.println("<head><title>Addition</title></head>");
	                out.println("<body>");
	                out.println("<h2 align='center'>Formulaire d'addition</h2>");
	                   
	                    formulaire(out);
	                    
	                    out.println("<h2 align='center'>"+ op1 + "+" + op2 + "=" + resultat + "</h2>");
	    	            
	                    out.println("</body>");
	                    out.println("</html>");
	        
	    }
	 
	 
	 public void formulaire(PrintWriter out) {
		 out.println("<form action='ActionPage' method='POST' align='center'>");
         out.println("Valeur 1 : <input type='number' name='param1'><br><br>");
         out.println("Valeur 2 : <input type='number' name='param2'><br><br>");
         out.println("<input type='submit' value='Additionner'>");
         out.println("</form>");
         
		 
	 }
		
}