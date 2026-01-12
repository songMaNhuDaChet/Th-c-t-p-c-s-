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
import model.HangXuat;
import java.sql.Date;
import java.sql.*;
import java.util.*;

@WebServlet(name="ThemHangXuatServlet", urlPatterns={"/themhangxuat"})
public class ThemHangXuatServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ThemHangXuatServlet</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ThemHangXuatServlet at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        request.getRequestDispatcher("themhangxuat.jsp").forward(request, response);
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
        HangXuat hx = new HangXuat();
        String ngayXuat01 = request.getParameter("ngayXuat");
        Date ngayXuat = Date.valueOf(ngayXuat01);
        hx.setNgayXuat(ngayXuat);
        hx.setSoLuong(Integer.parseInt(request.getParameter("soLuong")));
        hx.setGia(Double.parseDouble(request.getParameter("gia")));
        hx.setTrangThai(Integer.parseInt(request.getParameter("trangThai")));
        hx.setMaND(Integer.parseInt(request.getParameter("maND")));
        hx.setMaSP(Integer.parseInt(request.getParameter("maSP")));
        d.themHangXuat(hx);
        response.sendRedirect("listhangxuat");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
