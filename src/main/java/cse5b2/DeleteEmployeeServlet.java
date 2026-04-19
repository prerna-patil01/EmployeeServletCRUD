package cse5b2;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            int eid = Integer.parseInt(request.getParameter("eid"));

            EmployeeDAO dao = new EmployeeDAO();
            int result = dao.deleteEmployee(eid);

            if (result > 0) {
                out.println("Employee Deleted Successfully\n");
            } else {
                out.println("Employee Not Found\n");
            }
            out.println("Database selected: 5c8");
            out.println("Updated Employee Table:");

            List<Employee> list = dao.getAllEmployees();

            if (list.isEmpty()) {
                out.println("No employees found in table");
            } else {
                out.println("EID | ENAME | SALARY | AGE");

                for (Employee e : list) {
                    out.println(
                        e.getEid() + " | " +
                        e.getEname() + " | " +
                        e.getSalary() + " | " +
                        e.getAge()
                    );
                }
            }

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}