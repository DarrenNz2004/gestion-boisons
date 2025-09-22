<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Formulaire de Vente</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">
        <c:choose>
            <c:when test="${empty vente.id}">Ajouter une Vente</c:when>
            <c:otherwise>Modifier une Vente</c:otherwise>
        </c:choose>
    </h2>

    <a href="${pageContext.request.contextPath}/ventes" class="btn btn-secondary mb-3">Retour à la Liste</a>

    <form action="${pageContext.request.contextPath}/vente/edit" method="post">
        <input type="hidden" name="id" value="${vente.id}" />

        <div class="mb-3">
            <label for="boissonId" class="form-label">Boisson</label>
            <select class="form-control" id="boissonId" name="boissonId" required>
                <c:forEach var="boisson" items="${boissons}">
                    <option value="${boisson.id}"
                            <c:if test="${vente.boisson != null && vente.boisson.id == boisson.id}">selected</c:if>>
                            ${boisson.nom}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label for="quantite" class="form-label">Quantité</label>
            <input type="number" class="form-control" id="quantite" name="quantite" value="${vente.quantite}" required />
        </div>

        <button type="submit" class="btn btn-primary">Enregistrer</button>
    </form>
</div>
</body>
</html>
