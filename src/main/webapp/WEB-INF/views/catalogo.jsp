<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Catálogo de Productos</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

<h1>Catálogo de Productos</h1>

<%-- Cantidad de items en el carrito (se calcula con EL si existe la sesión) --%>
<c:set var="totalItemsCarrito" value="0"/>
<c:if test="${not empty sessionScope.carrito}">
    <c:forEach var="entry" items="${sessionScope.carrito}">
        <c:set var="totalItemsCarrito" value="${totalItemsCarrito + entry.value.cantidad}"/>
    </c:forEach>
</c:if>

<div class="nav">
    <a class="link" href="${pageContext.request.contextPath}/carrito">
        Ver carrito
        <c:if test="${totalItemsCarrito > 0}">
            <span class="badge">${totalItemsCarrito}</span>
        </c:if>
    </a>
</div>

<%-- Barra de búsqueda y filtro de categoría --%>
<form class="toolbar" method="get"
      action="${pageContext.request.contextPath}/catalogo">
    <input type="text" name="q" value="${busqueda}"
           placeholder="Buscar producto por nombre...">

    <select name="cat">
        <option value="">Todas las categorías</option>
        <c:forEach var="cat" items="${categorias}">
            <option value="${cat}" ${cat eq catActual ? 'selected' : ''}>${cat}</option>
        </c:forEach>
    </select>

    <button type="submit">Buscar</button>
    <a class="link" href="${pageContext.request.contextPath}/catalogo"
       style="background:#6c757d;">Limpiar filtros</a>
</form>

<%-- Tabla de productos --%>
<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Categoría</th>
            <th>Precio</th>
            <th>Stock</th>
            <th>Acción</th>
        </tr>
    </thead>
    <tbody>
        <c:choose>
            <c:when test="${empty productos}">
                <tr>
                    <td colspan="6" class="empty">
                        No se encontraron productos con los filtros aplicados.
                    </td>
                </tr>
            </c:when>
            <c:otherwise>
                <c:forEach var="p" items="${productos}">
                    <tr>
                        <td>${p.id}</td>
                        <td>${p.nombre}</td>
                        <td>${p.categoria}</td>
                        <td>
                            <fmt:formatNumber value="${p.precio}"
                                              type="currency"
                                              currencySymbol="$"
                                              maxFractionDigits="0"/>
                        </td>
                        <td>${p.stock}</td>
                        <td>
                            <form method="post"
                                  action="${pageContext.request.contextPath}/carrito"
                                  style="margin:0;">
                                <input type="hidden" name="accion"     value="agregar">
                                <input type="hidden" name="idProducto" value="${p.id}">
                                <button type="submit" class="success">+ Carrito</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </tbody>
</table>

<div class="info-box" style="margin-top:20px;">
    <strong>Resultados:</strong> ${productos.size()} producto(s) encontrado(s).
</div>

</body>
</html>
