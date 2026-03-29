<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Almacen"%>

<%
/*
    Aquí recuperamos el objeto "almacen"
    que el Servlet envió usando request.setAttribute()
*/
Almacen a = (Almacen) request.getAttribute("almacen");
%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Editar Almacén</title>
</head>

<body>

<h2>Editar Almacén</h2>

<!-- 
    El formulario enviará los datos al Servlet
    usando el método POST
-->
<form action="AlmacenServlet" method="post">

    <!-- Acción que el servlet debe ejecutar -->
    <input type="hidden" name="accion" value="actualizar">

    <!-- ID oculto del registro -->
    <input type="hidden" name="id" value="<%=a.getIdAlmacen()%>">

    <table border="1">

        <tr>
            <td>Nombre</td>
            <td>
                <!-- Campo con valor actual -->
                <input type="text" name="nombre"
                       value="<%=a.getNombre()%>" required>
            </td>
        </tr>

        <tr>
            <td>Descripción</td>
            <td>
                <input type="text" name="descripcion"
                       value="<%=a.getDescripcion()%>" required>
            </td>
        </tr>

        <tr>
            <td colspan="2">

                <!-- Botón actualizar -->
                <button type="submit">
                    Actualizar
                </button>

            </td>
        </tr>

    </table>

</form>

<br>

<!-- Volver a la lista -->
<a href="AlmacenServlet?accion=listar">
Volver a la lista
</a>

</body>

</html>