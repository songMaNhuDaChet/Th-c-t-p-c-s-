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

@WebServlet(name = "SuaHangXuatServlet", urlPatterns = {"/suahangxuat"})
public class SuaHangXuatServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SuaHangXuatServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SuaHangXuatServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession se = request.getSession();
        if (se == null || (int) se.getAttribute("role") != 2) {
            response.sendRedirect("login.jsp");
            return;
        }

        DAO d = new DAO();
        int maHX = Integer.parseInt(request.getParameter("maHX"));
        HangXuat hx = d.getHangXuatById(maHX);
        request.setAttribute("hx", hx);
        request.getRequestDispatcher("suahangxuat.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession se = request.getSession();
        if (se == null || (int) se.getAttribute("role") != 2) {
            response.sendRedirect("login.jsp");
            return;
        }

        DAO d = new DAO();
        int maHX = Integer.parseInt(request.getParameter("maHX"));
        int soLuong = Integer.parseInt(request.getParameter("soLuong"));
        double gia = Double.parseDouble(request.getParameter("gia"));
        String ngayXuat01 = request.getParameter("ngayXuat");
        Date ngayXuat = Date.valueOf(ngayXuat01);
        d.sua(maHX, soLuong, gia, ngayXuat);
        response.sendRedirect("listhangxuat");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
