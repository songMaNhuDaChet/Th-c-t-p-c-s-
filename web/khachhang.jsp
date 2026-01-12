<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Danh sach don hang</h1>
        
        <form action="khachhang" method="get">
            <input type="text" name="tenSP" />
            <button type="submit">Tim</button>
        </form>
        
        <table border = 1>
            <tr>
                <th>Ten SP</th>
                <th>Ngay mua</th>
                <th>So luong</th>
                <th>Trang thai</th>
            </tr>

            <c:forEach var="x" items="${DonHang}">
                <tr>
                    <td>${x.tenSP}</td>
                    <td>${x.ngayXuat}</td>
                    <td>${x.soLuong}</td>
                    <td>
                        <c:if test="${x.trangThai == 1}">Da duyet</c:if>
                        <c:if test="${x.trangThai == 2}">Dang giao</c:if>
                        <c:if test="${x.trangThai == 3}">Da giao</c:if>
                        </td>
                    </tr>
            </c:forEach>
        </table>
    </body>
</html>
