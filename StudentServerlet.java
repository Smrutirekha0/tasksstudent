import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class StudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String roll = request.getParameter("roll");
        String course = request.getParameter("course");

        out.println("<h2>Student Details</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Roll No: " + roll + "<br>");
        out.println("Course: " + course);
    }
}