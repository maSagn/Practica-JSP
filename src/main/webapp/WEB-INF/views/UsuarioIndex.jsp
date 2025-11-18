<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Usuarios</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <!-- Bootstrap --> 
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
        
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
    </head>
    <body>
        <div class="container">
            <br>
            <a class="btn btn-success" href="${pageContext.request.contextPath}/usuario/add">Agregar usuario</a> 
            <br>
            <center><h1>Usuarios</h1></center>
            <br>
            <table class="table table-hover">
                <thead>
                    <tr>
                        <th scope="col">#</th>
                        <th scope="col">Id</th>
                        <th scope="col">Nombre</th>
                        <th scope="col">Apellido paterno</th>
                        <th scope="col">Apellido materno</th>
                        <th scope="col">Fecha nacimiento</th>
                        <th scope="col">Username</th>
                        <th scope="col">Email</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="usuario" items="${usuarios}">
                    <tr>
                        <th scope="row">
                            <!-- Editar -->
                            <a class="btn btn-warning"><i class="bi bi-pen-fill"></i></a>
                            <!-- Eliminar-->
                            <a class="btn btn-danger" href="${pageContext.request.contextPath}/usuario/${usuario.idUsuario}"><i class="bi bi-trash3-fill"></i></a>
                        </th>
                        <td>${usuario.idUsuario}</td>
                        <td>${usuario.nombre}</td>
                        <td>${usuario.apellidoPaterno}</td>
                        <td>${usuario.apellidoMaterno}</td>
                        <td>${usuario.fechaNacimiento}</td>
                        <td>${usuario.username}</td>
                        <td>${usuario.email}</td>
                        
                    </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </body>
</html>
