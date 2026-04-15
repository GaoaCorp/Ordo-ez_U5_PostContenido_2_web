package com.ejemplo.servlet;

import com.ejemplo.model.CarritoItem;
import com.ejemplo.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gestiona el carrito de compras almacenado en HttpSession.
 *
 * Acciones soportadas (parámetro "accion"):
 *   - agregar   : agrega 1 unidad del idProducto indicado
 *   - limpiar   : vacía el carrito
 *   - confirmar : muestra la vista de confirmación y vacía el carrito
 */
@WebServlet(name = "CarritoServlet", urlPatterns = "/carrito")
public class CarritoServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String accion = req.getParameter("accion");
        HttpSession session = req.getSession();

        Map<Integer, CarritoItem> carrito =
                (Map<Integer, CarritoItem>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new LinkedHashMap<>();
            session.setAttribute("carrito", carrito);
        }

        if ("agregar".equals(accion)) {
            try {
                int idProd = Integer.parseInt(req.getParameter("idProducto"));
                Producto prod = obtenerProducto(idProd);
                if (prod != null) {
                    // Si ya existe, suma cantidad; si no, crea entrada nueva
                    carrito.merge(idProd,
                            new CarritoItem(prod, 1),
                            (existing, nuevo) -> {
                                existing.setCantidad(existing.getCantidad() + 1);
                                return existing;
                            });
                }
            } catch (NumberFormatException ignored) {
                // idProducto inválido: simplemente ignoramos la acción
            }
            resp.sendRedirect(req.getContextPath() + "/catalogo");
            return;
        }

        if ("limpiar".equals(accion)) {
            carrito.clear();
            resp.sendRedirect(req.getContextPath() + "/carrito");
            return;
        }

        if ("confirmar".equals(accion)) {
            // Calculamos el total para mostrarlo en la confirmación
            double total = carrito.values().stream()
                    .mapToDouble(CarritoItem::getSubtotal)
                    .sum();
            int totalItems = carrito.values().stream()
                    .mapToInt(CarritoItem::getCantidad)
                    .sum();

            req.setAttribute("totalPedido", total);
            req.setAttribute("totalItems", totalItems);
            req.setAttribute("items", carrito.values());

            // Limpiamos el carrito una vez confirmado el pedido
            session.removeAttribute("carrito");

            req.getRequestDispatcher("/WEB-INF/views/confirmacion.jsp")
                    .forward(req, resp);
            return;
        }

        // Acción desconocida → volver al catálogo
        resp.sendRedirect(req.getContextPath() + "/catalogo");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Map<Integer, CarritoItem> carrito = (session != null)
                ? (Map<Integer, CarritoItem>) session.getAttribute("carrito")
                : null;

        double total = 0;
        if (carrito != null) {
            total = carrito.values().stream()
                    .mapToDouble(CarritoItem::getSubtotal)
                    .sum();
        }

        req.setAttribute("items", carrito != null
                ? carrito.values()
                : Collections.emptyList());
        req.setAttribute("total", total);

        req.getRequestDispatcher("/WEB-INF/views/carrito.jsp")
                .forward(req, resp);
    }

    /**
     * Busca un producto por id en el catálogo compartido vía ServletContext.
     * Evita acoplamiento directo con CatalogoServlet.
     */
    @SuppressWarnings("unchecked")
    private Producto obtenerProducto(int id) {
        List<Producto> catalogo = (List<Producto>)
                getServletContext().getAttribute(CatalogoInitListener.CATALOGO_ATTR);
        if (catalogo == null) return null;
        return catalogo.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
