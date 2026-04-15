# Catálogo Web — Post-Contenido 2 (Unidad 5)

Aplicación Java Web que implementa un **catálogo de productos con carrito de compras** usando **Servlets, JSP, JSTL y Expression Language**, con gestión de **sesión HTTP**, recursos estáticos (CSS) y arquitectura MVC.

> Asignatura: **Programación Web** — Ingeniería de Sistemas — Universidad de Santander (UDES) — 2026

---

## 📋 Características

- ✅ **Catálogo de 6 productos** cargados al iniciar la aplicación.
- ✅ **Búsqueda por nombre** (case-insensitive) vía formulario GET.
- ✅ **Filtrado por categoría** con combo poblado dinámicamente.
- ✅ **Carrito en sesión** (`HttpSession`) con `LinkedHashMap` para preservar el orden.
- ✅ **Acumulación inteligente**: agregar el mismo producto incrementa la cantidad en lugar de duplicar la fila.
- ✅ **Confirmación de pedido** con cálculo de total y limpieza de sesión.
- ✅ **Vistas JSP** dentro de `/WEB-INF/views/` (no accesibles directamente desde el navegador).
- ✅ **JSTL Core + FMT** para iteración, condicionales y formato de moneda.
- ✅ **CSS** externo para estilizar tablas, formularios y mensajes.
- ✅ **Patrón Front Controller / MVC** con Servlets como controladores.

---

## 🛠️ Requisitos

| Herramienta | Versión |
|---|---|
| JDK | 17 o superior |
| Apache Tomcat | 10.x (compatible con Jakarta EE 10) |
| Maven | 3.6+ |
| IntelliJ IDEA | Community o Ultimate (recomendado) |

> ⚠️ **Importante:** se usa **Tomcat 10.x** porque las dependencias son `jakarta.servlet.*` (no `javax.servlet.*`). Tomcat 9 **no funciona** con este proyecto.

---

## 📁 Estructura del proyecto

```
catalogo-web/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── com/ejemplo/
        │       ├── model/
        │       │   ├── Producto.java
        │       │   └── CarritoItem.java
        │       └── servlet/
        │           ├── CatalogoInitListener.java
        │           ├── CatalogoServlet.java
        │           └── CarritoServlet.java
        └── webapp/
            ├── WEB-INF/
            │   ├── web.xml
            │   └── views/
            │       ├── catalogo.jsp
            │       ├── carrito.jsp
            │       └── confirmacion.jsp
            ├── css/
            │   └── estilos.css
            └── index.jsp
```

---

## 🚀 Cómo ejecutar el proyecto

### Opción 1 — Desde IntelliJ IDEA

1. **Abrir** el proyecto: `File → Open → catalogo-web/pom.xml` → *Open as Project*.
2. Esperar a que Maven descargue las dependencias.
3. **Configurar Tomcat 10:**
   - `Run → Edit Configurations → + → Tomcat Server → Local`.
   - En *Application server*, seleccionar la instalación de Tomcat 10.
   - Pestaña **Deployment**: `+ → Artifact → catalogo-web:war exploded`.
   - *Application context*: `/catalogo-web` (o `/`).
4. **Run** ▶️. El navegador abrirá `http://localhost:8080/catalogo-web/`.

### Opción 2 — Desde la línea de comandos

```bash
# 1. Compilar y empaquetar
mvn clean package

# 2. Copiar el WAR a Tomcat
cp target/catalogo-web.war $CATALINA_HOME/webapps/

# 3. Arrancar Tomcat
$CATALINA_HOME/bin/startup.sh   # Linux/Mac
$CATALINA_HOME/bin/startup.bat  # Windows

# 4. Abrir en el navegador
# http://localhost:8080/catalogo-web/
```

---

## 🔗 Endpoints disponibles

| URL | Método | Descripción |
|---|---|---|
| `/` | GET | Redirige al catálogo |
| `/catalogo` | GET | Lista productos (con `?q=` y `?cat=` opcionales) |
| `/carrito` | GET | Muestra el carrito actual de la sesión |
| `/carrito` | POST | Acciones: `agregar`, `limpiar`, `confirmar` |

---

## ✅ Checkpoints de verificación

1. **Build:** `mvn clean package` termina sin errores → genera `target/catalogo-web.war`.
2. **Despliegue:** Tomcat arranca sin excepciones en el log.
3. **Catálogo:** `GET /catalogo` muestra los 6 productos.
4. **Búsqueda:** escribir "mouse" filtra solo el Mouse Logitech.
5. **Filtro:** seleccionar "Periféricos" muestra Mouse, Teclado y Webcam.
6. **Agregar:** clic en "+ Carrito" sobre Laptop Dell → aparece en `/carrito` con cantidad 1.
7. **Acumular:** clic 2 veces sobre el mismo producto → cantidad pasa a 2 (no se duplica fila).
8. **Limpiar:** botón "Limpiar carrito" deja el carrito vacío.
9. **Confirmar:** botón "Confirmar pedido" muestra `confirmacion.jsp` con el total y vacía la sesión.

---

## 📸 Capturas de pantalla

### 1. Catálogo de productos
Vista inicial con los 6 productos, la barra de búsqueda y el filtro de categorías.

![Catálogo](docs/01-catalogo.png)

### 2. Búsqueda y filtrado
Búsqueda por texto "mouse" combinada con el filtro de categoría "Periféricos".

![Búsqueda](docs/02-busqueda.png)

### 3. Carrito de compras
Carrito con varios productos (incluyendo uno con cantidad 2 por haber sido agregado dos veces) mostrando subtotales y total.

![Carrito](docs/03-carrito.png)

### 4. Pedido confirmado
Vista de confirmación tras presionar "Confirmar pedido" — la sesión del carrito se vacía.

![Confirmación](docs/04-confirmacion.png)

---

## 🧠 Decisiones de diseño

- **Catálogo en `ServletContext`:** se inicializa una sola vez vía `CatalogoInitListener` y se comparte entre todos los servlets. Esto evita acoplar `CarritoServlet` con `CatalogoServlet` (mejor que el snippet ilustrativo del PDF que usaba `getServletRegistration().getServlet()`).
- **Carrito como `LinkedHashMap<Integer, CarritoItem>`:** la clave es el `idProducto`, lo que permite usar `merge()` para acumular cantidades en O(1) y preserva el orden de inserción.
- **Vistas en `WEB-INF/views/`:** las JSP no son accesibles directamente vía URL, solo a través del `RequestDispatcher.forward()` desde los servlets (patrón MVC clásico).
- **POST-Redirect-GET:** después de cada `POST` al carrito se hace `sendRedirect()` para evitar reenvíos al recargar la página.
- **Inmutabilidad de `Producto`:** sin setters → los datos del catálogo no pueden ser alterados desde las vistas o el carrito.

---

## 📝 Licencia

Proyecto académico — Universidad de Santander (UDES) — 2026.
