package cse5c8;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;


@WebServlet("/updateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            String eidStr = request.getParameter("eid");
            String name = request.getParameter("ename");
            String salaryStr = request.getParameter("salary");
            String ageStr = request.getParameter("age");


            int eid = Integer.parseInt(eidStr);
            int salary = Integer.parseInt(salaryStr);
            int age = Integer.parseInt(ageStr);

            Employee e = new Employee();
            e.setEid(eid);
            e.setEname(name);
            e.setSalary(salary);
            e.setAge(age);

            EmployeeDAO dao = new EmployeeDAO();
            int result = dao.updateEmployee(e);

            if (result > 0) {
                out.println("Employee Updated Successfully\n");
            } else {
                out.println("Employee Not Found\n");
            }
            out.println("Database selected: 5c8");
            out.println("Updated Employee Table:");
            out.println("EID | ENAME | SALARY | AGE");
            for (Employee emp : dao.getAllEmployees()) {
                out.println(
                    emp.getEid() + " | " +
                    emp.getEname() + " | " +
                    emp.getSalary() + " | " +
                    emp.getAge()
                );
            }

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
