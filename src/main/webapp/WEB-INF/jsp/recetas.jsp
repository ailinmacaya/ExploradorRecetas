<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Explorador de Recetas</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

    <main class="contenedor">

        <h1>Explorador de Recetas</h1>

        <p>Selecciona una receta para ver sus ingredientes.</p>

        <div class="lista-recetas">

            <c:forEach var="receta" items="${listaRecetas}">

                <a class="tarjeta-receta"
                   href="${pageContext.request.contextPath}/recetas/${receta}">

                    <c:out value="${receta}" />

                </a>

            </c:forEach>

        </div>

    </main>

</body>
</html>