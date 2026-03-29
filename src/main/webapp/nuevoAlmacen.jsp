<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    
    <title>Nuevo Almacén</title>
    
</head>

<body>

<h2>Crear Nuevo Almacén</h2>

<form action="AlmacenServlet" method="post">

<input type="hidden" name="accion" value="insertar">

<table border="1">

<tr>
<td>Nombre</td>
<td>
<input type="text" name="nombre" required>
</td>
</tr>

<tr>
<td>Descripción</td>
<td>
<input type="text" name="descripcion" required>
</td>
</tr>

<tr>
<td colspan="2">

<button type="submit">
Guardar
</button>

</td>
</tr>

</table>

</form>

<br>

<a href="AlmacenServlet?accion=listar">
Volver a la lista
</a>

</body>
</html>
