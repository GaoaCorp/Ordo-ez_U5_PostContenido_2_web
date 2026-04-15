<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Pedido Confirmado</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

<h1>¡Pedido Confirmado!</h1>

<div class="success-box">
    <strong>Gracias por tu compra.</strong><br>
    Tu pedido ha sido registrado correctamente. A continuación se muestra el resumen.
</div>

<h2>Resumen del pedido</h2>

<c:choose>
    <c:when test="${empty items}">
        <div class="info-box">No hay items para mostrar.</div>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
                <tr>
                    <th>Producto</th>
                    <th>Cantidad</th>
                    <th>Precio Unit.</th>
                    <th>Subtotal</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${items}">
                    <tr>
                        <td>${item.producto.nombre}</td>
                        <td>${item.cantidad}</td>
                        <td>
                            <fmt:formatNumber value="${item.producto.precio}"
                                              type="currency" currencySymbol="$"
                                              maxFractionDigits="0"/>
                        </td>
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
                    <td colspan="3" style="text-align:right;">
                        Total de items: ${totalItems} — TOTAL A PAGAR:
                    </td>
                    <td>
                        <fmt:formatNumber value="${totalPedido}"
                                          type="currency" currencySymbol="$"
                                          maxFractionDigits="0"/>
                    </td>
                </tr>
            </tfoot>
        </table>
    </c:otherwise>
</c:choose>

<div class="nav" style="margin-top:24px;">
    <a class="link" href="${pageContext.request.contextPath}/catalogo">
        Volver al catálogo
    </a>
</div>

</body>
</html>
