package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class CalculatorServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            // Get parameters from the form
            String firstNumberStr = request.getParameter("firstNumber");
            String secondNumberStr = request.getParameter("secondNumber");
            String ageStr = request.getParameter("age");
            
            // Parse input to numbers
            double firstNumber = Double.parseDouble(firstNumberStr);
            double secondNumber = Double.parseDouble(secondNumberStr);
            int age = Integer.parseInt(ageStr);
            
            // Calculate sum
            double sum = firstNumber + secondNumber;
            
            // Check if sum is big or small
            String numberStatus = (sum > 100) ? "Big number!" : "Small number!";
            
            // Check age status
            String ageStatus = (age >= 18) ? "You are adult" : "You are minor";
            
            // Output results
            out.println("<html><body>");
            out.println("<h1>Calculation Result</h1>");
            out.println("<p>The result is " + sum + " → " + numberStatus + "</p>");
            out.println("<p>" + ageStatus + "</p>");
            out.println("<a href='index.jsp'>Back to Calculator</a>");
            out.println("</body></html>");
            
        } catch (NumberFormatException e) {
            out.println("<html><body>");
            out.println("<h1>Error</h1>");
            out.println("<p>Please enter valid numbers.</p>");
            out.println("<a href='index.jsp'>Back to Calculator</a>");
            out.println("</body></html>");
        }
    }
}
// Minimal commit at 2025-08-20 14:15:00 - Commit #2
// Minimal commit at 2025-10-10 14:30:00 - Commit #9
// Style: Apply consistent coding standards
// Documentation: Update API documentation
// Style: Improve code formatting and structure
// Test: Add unit tests for student service