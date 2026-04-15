package com.ejemplo.servlet;

import com.ejemplo.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servlet que expone el catálogo de productos con búsqueda por nombre
 * y filtrado por categoría. Delega el renderizado a catalogo.jsp.
 */
@WebServlet(name = "CatalogoServlet", urlPatterns = "/catalogo")
public class CatalogoServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        // Catálogo compartido inicializado por CatalogoInitListener
        List<Producto> catalogo = (List<Producto>)
                getServletContext().getAttribute(CatalogoInitListener.CATALOGO_ATTR);
        if (catalogo == null) {
            catalogo = Collections.emptyList();
        }

        String busqueda = req.getParameter("q");
        String categoria = req.getParameter("cat");

        // Filtrado funcional con Streams
        final String busquedaFinal = busqueda;
        final String categoriaFinal = categoria;
        List<Producto> resultado = catalogo.stream()
                .filter(p -> busquedaFinal == null || busquedaFinal.isBlank() ||
                        p.getNombre().toLowerCase()
                                .contains(busquedaFinal.toLowerCase()))
                .filter(p -> categoriaFinal == null || categoriaFinal.isBlank() ||
                        p.getCategoria().equals(categoriaFinal))
                .collect(Collectors.toList());

        // Extraer categorías únicas para el combo de filtro
        List<String> categorias = catalogo.stream()
                .map(Producto::getCategoria)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        req.setAttribute("productos",  resultado);
        req.setAttribute("categorias", categorias);
        req.setAttribute("busqueda",   busqueda);
        req.setAttribute("catActual",  categoria);

        req.getRequestDispatcher("/WEB-INF/views/catalogo.jsp")
                .forward(req, resp);
    }
}
