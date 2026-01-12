package controller;

import dal.DAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.sql.*;
import java.util.*;
import model.ND;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoginServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoginServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String taiKhoan = request.getParameter("taiKhoan");
        String matKhau = request.getParameter("matKhau");

        DAO d = new DAO();
        ND nd = d.login(taiKhoan, matKhau);

        HttpSession se = request.getSession();
        se.setAttribute("acc", nd);
        se.setAttribute("role", nd.getRole());
        se.setAttribute("userId", nd.getMaND());

        int k = nd.getRole();

        if (k == 1) {
            response.sendRedirect("khachhang");
            return;
        } else if (k == 2) {
            response.sendRedirect("nhanvien");
            return;
        } else if (k == 3) {
            response.sendRedirect("quanly");
            return;
        } else {
            response.sendRedirect("login?error=role");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
