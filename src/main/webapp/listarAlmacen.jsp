<%@page import="java.util.List"%>
<%@page import="model.Almacen"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
List<Almacen> lista = (List<Almacen>) request.getAttribute("listaAlmacenes");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Almacenes</title>
</head>

<body>

<h2>Lista de Almacenes</h2>

<a href="nuevoAlmacen.jsp">Nuevo Almacén</a>

<br><br>

<table border="1">

<tr>
<th>ID</th>
<th>Nombre</th>
<th>Descripción</th>
<th>Acciones</th>
</tr>

<%
if(lista != null){
for(Almacen a : lista){
%>

<tr>

<td><%= a.getIdAlmacen() %></td>
<td><%= a.getNombre() %></td>
<td><%= a.getDescripcion() %></td>

<td>

<a href="AlmacenServlet?accion=editar&id=<%=a.getIdAlmacen()%>">
Editar
</a>

<a href="AlmacenServlet?accion=eliminar&id=<%=a.getIdAlmacen()%>">
Eliminar
</a>

</td>

</tr>

<%
}
}
%>

</table>

</body>
</html>