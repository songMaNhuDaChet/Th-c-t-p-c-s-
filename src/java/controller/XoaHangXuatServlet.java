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
import java.sql.*;
import java.sql.Date;

@WebServlet(name="XoaHangXuatServlet", urlPatterns={"/xoahangxuat"})
public class XoaHangXuatServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet XoaHangXuatServlet</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet XoaHangXuatServlet at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    } 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        HttpSession se = request.getSession();
        if( se == null || (int)se.getAttribute("role") != 2){
            response.sendRedirect("login.jsp");
            return;
        }
        
        DAO d = new DAO();
        int maHX = Integer.parseInt(request.getParameter("maHX"));
        d.xoa(maHX);
        response.sendRedirect("listhangxuat");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
