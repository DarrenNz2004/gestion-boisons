<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Formulaire de Catégorie</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">
        <c:choose>
            <c:when test="${empty categorie.id}">Ajouter une Catégorie</c:when>
            <c:otherwise>Modifier une Catégorie</c:otherwise>
        </c:choose>
    </h2>
    <a href="${pageContext.request.contextPath}/categories" class="btn btn-secondary mb-3">Retour à la Liste</a>

    <form action="${pageContext.request.contextPath}/categorie/edit" method="post">
        <input type="hidden" name="id" value="${categorie.id != null ? categorie.id : ''}" />

        <div class="mb-3">
            <label for="nom" class="form-label">Nom de la Catégorie</label>
            <input type="text" class="form-control" id="nom" name="nom" value="${categorie.nom}" required />
        </div>

        <button type="submit" class="btn btn-primary">Enregistrer</button>
    </form>
</div>
</body>
</html>
