package com.ejemplo.servlet;

import com.ejemplo.model.Producto;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Inicializa el catálogo de productos al arrancar la aplicación y lo
 * almacena en el ServletContext para que cualquier servlet pueda
 * acceder a la misma lista compartida (lectura).
 *
 * Esta es una forma limpia de evitar duplicar los datos entre servlets
 * y de no tener que acoplar CarritoServlet con CatalogoServlet.
 */
@WebListener
public class CatalogoInitListener implements ServletContextListener {

    public static final String CATALOGO_ATTR = "catalogoProductos";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();

        List<Producto> catalogo = new ArrayList<>(Arrays.asList(
                new Producto(1, "Laptop Dell",       "Computadores", 2500000, 5),
                new Producto(2, "Mouse Logitech",    "Periféricos",    85000, 20),
                new Producto(3, "Teclado Mecánico",  "Periféricos",   220000, 10),
                new Producto(4, "Monitor 24\"",      "Computadores",  650000, 8),
                new Producto(5, "Audífonos Sony",    "Audio",         180000, 15),
                new Producto(6, "Webcam HD",         "Periféricos",    95000, 12)
        ));

        ctx.setAttribute(CATALOGO_ATTR, catalogo);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        sce.getServletContext().removeAttribute(CATALOGO_ATTR);
    }
}
