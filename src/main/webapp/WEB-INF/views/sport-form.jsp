<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <title>Formulario Deporte</title>
</head>
<body>
  <h2>
    <c:choose>
      <c:when test="${not empty sport}">Editar deporte</c:when>
      <c:otherwise>Crear deporte</c:otherwise>
    </c:choose>
  </h2>

  <c:if test="${not empty error}">
    <p style="color:red;"><b>${error}</b></p>
  </c:if>

  <form action="${pageContext.request.contextPath}/sports" method="post">
    <c:choose>
      <c:when test="${not empty sport}">
        <input type="hidden" name="action" value="update"/>
        <input type="hidden" name="id" value="${sport.id}"/>
      </c:when>
      <c:otherwise>
        <input type="hidden" name="action" value="create"/>
      </c:otherwise>
    </c:choose>

    <label>Nombre del deporte:</label><br/>
    <input type="text" name="name" value="${sport.name}" maxlength="50" required/><br/><br/>

    <button type="submit">Guardar</button>
    <a href="${pageContext.request.contextPath}/sports">Cancelar</a>
  </form>
</body>
</html>