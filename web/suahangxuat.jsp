<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Sua hang xuat</h1>
        <form action="suahangxuat" method="post">
            <input type="hidden" name="maHX" value="${hx.maHX}">
            <p>
                So luong:
                <input type="number" name="soLuong" value="${hx.soLuong}">
            </p>
            
            <p>
                Gia:
                <input type="number" name="gia" value="${hx.gia}">
            </p>
            
            <p>
                Ngay xuat:
                <input type="date" name="ngayXuat" value="${hx.ngayXuat}">
            </p>
            
            <button type="submit">Sua</button>
        </form>
    </body>
</html>
