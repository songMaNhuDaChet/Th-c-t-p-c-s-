<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Danh sach hang xuat</h1>
        <table border = 1>
            <tr>
                <th>Ten san pham</th>
                <th>So luong</th>
                <th>Ngay xuat</th>
                <th>Gia</th>
                <th>Ma ND</th>
                <th>Ma SP</th>
                <th>Trang thai</th>
                <th>Hanh dong</th>
            </tr>
            
            <c:forEach var="x" items="${listhangxuat}">
                <tr>
                    <td>${x.tenSP}</td>
                    <td>${x.soLuong}</td>
                    <td>${x.ngayXuat}</td>
                    <td>${x.gia}</td>
                    <td>${x.maND}</td>
                    <td>${x.maSP}</td>
                    <td>
                        <c:if test="${x.trangThai == 1}">Da duyet</c:if>
                        <c:if test="${x.trangThai == 2}">Dang giao</c:if>
                        <c:if test="${x.trangThai == 3}">Da giao</c:if>
                    </td>
                    <td>
                        <a href="suahangxuat?maHX=${x.maHX}">Sua</a>
                    </td>
                    
                    <td>
                        <form action="xoahangxuat?maHX=${x.maHX}" method="post">
                            <input type="hidden" name="maHX"/>
                            <button type="submit">Xoa</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
