package servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/TempServlet")

public class TempServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        double celsius = Double.parseDouble(
                request.getParameter("celsius"));

        double fahrenheit = (celsius * 9 / 5) + 32;

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h2>Temperature Converter</h2>");
        out.println("<h3>Celsius: " + celsius + " °C</h3>");
        out.println("<h3>Fahrenheit: " + fahrenheit + " °F</h3>");
    }
}