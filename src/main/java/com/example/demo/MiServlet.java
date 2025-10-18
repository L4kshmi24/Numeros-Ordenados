package com.example.demo;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class MiServlet extends HttpServlet{
	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
		String num1=req.getParameter("Numero1");
		String num2=req.getParameter("Numero2");
		String num3=req.getParameter("Numero3");
		String num4=req.getParameter("Numero4");
		String num5=req.getParameter("Numero5");
		int[] arr = {
	            Integer.parseInt(num1),
	            Integer.parseInt(num2),
	            Integer.parseInt(num3),
	            Integer.parseInt(num4),
	            Integer.parseInt(num5)
	        };

		
        Arrays.sort(arr);
        List<Integer> numeros = Arrays.stream(arr).boxed().toList();
        String numOr = numeros.toString();
        

        
        String url = req.getContextPath() + "/Resultadoo.html?numOr=" + numOr;
        
        resp.sendRedirect(url);
	}

}
