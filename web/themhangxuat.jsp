<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    
    <body>
        <h1>Trang them hang xuat</h1>
        <form action="themhangxuat" method="post">
            <p>
                Ngay xuat:
                <input type="date" name="ngayXuat" required/>
            </p>
            
            <p>
                So luong:
                <input type="number" name="soLuong" required/>
            </p>
            
            <p>
                Gia:
                <input type="number" name="gia" required/>
            </p>
            
            <p>
                Trang thai:
                <input type="number" name="trangThai" required/>
            </p>
            
            <p>
                Ma ND:
                <input type="number" name="maND" required/>
            </p>
            
            <p>
                Ma SP:
                <input type="number" name="maSP" required/>
            </p>
            
            <button type="submit">Them</button>
        </form>
    </body>
</html>
