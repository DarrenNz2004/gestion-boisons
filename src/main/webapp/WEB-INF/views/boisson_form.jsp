<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Formulaire de Boisson</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">
        <c:choose>
            <c:when test="${empty boisson.id}">Ajouter une Boisson</c:when>
            <c:otherwise>Modifier une Boisson</c:otherwise>
        </c:choose>
    </h2>

    <a href="${pageContext.request.contextPath}/boissons" class="btn btn-secondary mb-3">Retour à la Liste</a>

    <form action="${pageContext.request.contextPath}/boisson/edit" method="post">
        <input type="hidden" name="id" value="${boisson.id}" />

        <div class="mb-3">
            <label for="nom" class="form-label">Nom de la Boisson</label>
            <input type="text" class="form-control" id="nom" name="nom" value="${boisson.nom}" required />
        </div>

        <div class="mb-3">
            <label for="prix" class="form-label">Prix</label>
            <input type="number" step="0.01" class="form-control" id="prix" name="prix" value="${boisson.prix}" required />
        </div>

        <div class="mb-3">
            <label for="categorieId" class="form-label">Catégorie</label>
            <select class="form-control" id="categorieId" name="categorieId" required>
                <c:forEach var="categorie" items="${categories}">
                    <option value="${categorie.id}"
                            <c:if test="${boisson.categorie != null && boisson.categorie.id == categorie.id}">selected</c:if>>
                            ${categorie.nom}
                    </option>
                </c:forEach>
            </select>
        </div>

        <button type="submit" class="btn btn-primary">Enregistrer</button>
    </form>
</div>
</body>
</html>
