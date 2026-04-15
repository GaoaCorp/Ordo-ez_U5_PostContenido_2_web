<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Carrito de Compras</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

<h1>Carrito de Compras</h1>

<div class="nav">
    <a class="link" href="${pageContext.request.contextPath}/catalogo"
       style="background:#6c757d;">← Volver al catálogo</a>
</div>

<c:choose>
    <c:when test="${empty items}">
        <div class="info-box">
            Tu carrito está vacío.
            <a href="${pageContext.request.contextPath}/catalogo">
                Ir al catálogo
            </a> para agregar productos.
        </div>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
                <tr>
                    <th>Producto</th>
                    <th>Categoría</th>
                    <th>Precio Unit.</th>
                    <th>Cantidad</th>
                    <th>Subtotal</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${items}">
                    <tr>
                        <td>${item.producto.nombre}</td>
                        <td>${item.producto.categoria}</td>
                        <td>
                            <fmt:formatNumber value="${item.producto.precio}"
                                              type="currency" currencySymbol="$"
                                              maxFractionDigits="0"/>
                        </td>
                        <td>${item.cantidad}</td>
                        <td>
                            <fmt:formatNumber value="${item.subtotal}"
                                              type="currency" currencySymbol="$"
                                              maxFractionDigits="0"/>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
            <tfoot>
                <tr>
                    <td colspan="4" style="text-align:right;">TOTAL:</td>
                    <td>
                        <fmt:formatNumber value="${total}"
                                          type="currency" currencySymbol="$"
                                          maxFractionDigits="0"/>
                    </td>
                </tr>
            </tfoot>
        </table>

        <div class="nav" style="margin-top:20px;">
            <form method="post"
                  action="${pageContext.request.contextPath}/carrito"
                  style="margin:0;">
                <input type="hidden" name="accion" value="confirmar">
                <button type="submit" class="success">Confirmar pedido</button>
            </form>

            <form method="post"
                  action="${pageContext.request.contextPath}/carrito"
                  style="margin:0;">
                <input type="hidden" name="accion" value="limpiar">
                <button type="submit" class="danger">Limpiar carrito</button>
            </form>
        </div>
    </c:otherwise>
</c:choose>

</body>
</html>
