package cse5c8;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/insertEmployeeServlet")
public class InsertEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            int eid = Integer.parseInt(request.getParameter("eid"));
            String ename = request.getParameter("ename");
            int salary = Integer.parseInt(request.getParameter("salary"));
            int age = Integer.parseInt(request.getParameter("age"));

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/5c8",
                "root",
                "1234"
            );

            Statement st = con.createStatement();

            String insertQuery =
                "INSERT INTO employee VALUES (" +
                eid + ", '" + ename + "', " + salary + ", " + age + ")";

            st.executeUpdate(insertQuery);

            out.println("Employee Inserted Successfully\n");
            out.println("Database selected: 5c8");
            
            ResultSet rs = st.executeQuery("SELECT * FROM employee");

            out.println("EID | ENAME | SALARY | AGE");

            while (rs.next()) {
                out.println(
                    rs.getInt("eid") + " | " +
                    rs.getString("ename") + " | " +
                    rs.getInt("salary") + " | " +
                    rs.getInt("age")
                );
            }

            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}