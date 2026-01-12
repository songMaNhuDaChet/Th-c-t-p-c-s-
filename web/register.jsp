<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Dang ky</h1>
        <form action="register" method="post">
            <p>
                Tai khoan:
                <input type="text" name="taiKhoan" required/>
            </p>
            
            <p>
                Mat khau:
                <input type="password" name="matKhau" required/>
            </p>
            
            <p>
                Ngay sinh:
                <input type="date" name="ngaySinh" required/>
            </p>
            
            <p>
                Ten ND:
                <input type="text" name="tenND" required/>
            </p>
            
            <button type="submit">Dang ky</button>
        </form>
    </body>
</html>
