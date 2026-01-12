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
import model.HangXuat;
import model.ND;

@WebServlet(name="KhachHangServlet", urlPatterns={"/khachhang"})
public class KhachHangServlet extends HttpServlet {
   
  
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet KhachHangServlet</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet KhachHangServlet at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        HttpSession se = request.getSession();
        ND nd = (ND)se.getAttribute("acc");
        
        if( nd == null){
            response.sendRedirect("login.jsp");
            return;
        }
        
        DAO d = new DAO();
        String tenSP = request.getParameter("tenSP");
        
        List<HangXuat> l ;
        
        if( tenSP == null || tenSP.trim().isEmpty()){
            l = d.getDonHang(nd.getMaND());
        }else{
            l = d.timKiem(nd.getMaND(), tenSP);
        }
        request.setAttribute("DonHang", l);
        request.getRequestDispatcher("khachhang.jsp").forward(request, response);
    } 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
