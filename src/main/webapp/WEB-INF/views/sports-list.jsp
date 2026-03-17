<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <title>Saloplay - Deportes</title>
</head>
<body>
  <h1>Saloplay - Módulo Deportes (Servlets + JSP + JDBC)</h1>

  <c:if test="${not empty error}">
    <p style="color:red;"><b>${error}</b></p>
  </c:if>

  <p>
    <a href="${pageContext.request.contextPath}/sports?action=new">Crear nuevo deporte</a>
  </p>

  <table border="1" cellpadding="6">
    <tr>
      <th>ID</th>
      <th>Nombre</th>
      <th>Acciones</th>
    </tr>

    <c:forEach var="s" items="${sports}">
      <tr>
        <td>${s.id}</td>
        <td>${s.name}</td>
        <td>
          <a href="${pageContext.request.contextPath}/sports?action=edit&id=${s.id}">Editar</a>

          <form action="${pageContext.request.contextPath}/sports" method="post" style="display:inline;">
            <input type="hidden" name="action" value="delete"/>
            <input type="hidden" name="id" value="${s.id}"/>
            <button type="submit" onclick="return confirm('¿Eliminar deporte?');">Eliminar</button>
          </form>
        </td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>