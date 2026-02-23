package Service;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import Entity.StudentEntity;
import Driver.StudentDriver;

@WebServlet("/student")
public class StudentService extends HttpServlet {

    private StudentDriver dao;

    public void init() {
        dao = new StudentDriver();
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {

                case "new":
                    request.getRequestDispatcher("register.jsp")
                            .forward(request, response);
                    break;

                case "insert":
                    insertStudent(request, response);
                    break;

                case "delete":
                    deleteStudent(request, response);
                    break;

                case "edit":
                    showEditForm(request, response);
                    break;

                case "update":
                    updateStudent(request, response);
                    break;

                case "list":
                default:
                    listStudents(request, response);
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    // ================= INSERT =================
    private void insertStudent(HttpServletRequest request,
                               HttpServletResponse response)
            throws Exception {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        // Validation
        if (name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                address == null || address.trim().isEmpty()) {

            request.setAttribute("errorMessage", "All fields are required!");
            request.getRequestDispatcher("register.jsp")
                    .forward(request, response);
            return;
        }

        dao.insertStudent(new StudentEntity(name, email, address));

        response.sendRedirect("index.jsp");
    }

    // ================= DELETE =================
    private void deleteStudent(HttpServletRequest request,
                               HttpServletResponse response)
            throws Exception {

        int id = Integer.parseInt(request.getParameter("id"));
        dao.deleteStudent(id);

        response.sendRedirect("student?action=list");
    }

    // ================= EDIT PAGE =================
    private void showEditForm(HttpServletRequest request,
                              HttpServletResponse response)
            throws Exception {

        int id = Integer.parseInt(request.getParameter("id"));
        StudentEntity s = dao.selectStudent(id);

        request.setAttribute("student", s);
        request.getRequestDispatcher("edit.jsp")
                .forward(request, response);
    }

    // ================= UPDATE =================
    private void updateStudent(HttpServletRequest request,
                               HttpServletResponse response)
            throws Exception {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        // Validation
        if (name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                address == null || address.trim().isEmpty()) {

            request.setAttribute("errorMessage", "All fields are required!");

            StudentEntity s = new StudentEntity(id, name, email, address);
            request.setAttribute("student", s);

            request.getRequestDispatcher("edit.jsp")
                    .forward(request, response);
            return;
        }

        dao.updateStudent(new StudentEntity(id, name, email, address));

        response.sendRedirect("student?action=list");
    }

    // ================= LIST =================
    private void listStudents(HttpServletRequest request,
                              HttpServletResponse response)
            throws Exception {

        List<StudentEntity> list = dao.selectAllStudents();
        request.setAttribute("list", list);

        request.getRequestDispatcher("student.jsp")
                .forward(request, response);
    }
}