package cse5c8;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/getEmployeeServlet")
public class GetEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            EmployeeDAO dao = new EmployeeDAO();
            List<Employee> list = dao.getAllEmployees();

            if (list.isEmpty()) {
                out.println("No employees found in table");
                return;
            }
            out.println("Database selected: 5c8");
            out.println("EID | ENAME | SALARY | AGE");

            for (Employee e : list) {
                out.println(
                    e.getEid() + " | " +
                    e.getEname() + " | " +
                    e.getSalary() + " | " +
                    e.getAge()
                );
            }

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}