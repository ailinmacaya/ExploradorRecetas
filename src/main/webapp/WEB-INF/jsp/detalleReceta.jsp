<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle de Receta</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

    <main class="contenedor">

        <c:choose>

            <c:when test="${not empty mensajeError}">

                <div class="mensaje-error">
                    <h1>Receta no encontrada</h1>

                    <p>
                        <c:out value="${mensajeError}" />
                    </p>
                </div>

            </c:when>

            <c:otherwise>

                <h1>
                    <c:out value="${nombreReceta}" />
                </h1>

                <h2>Ingredientes</h2>

                <ul class="lista-ingredientes">

                    <c:forEach var="ingrediente"
                               items="${ingredientes}">

                        <li>
                            <c:out value="${ingrediente}" />
                        </li>

                    </c:forEach>

                </ul>

            </c:otherwise>

        </c:choose>

        <a class="boton"
           href="${pageContext.request.contextPath}/recetas">
            Volver a recetas
        </a>

    </main>

</body>
</html>