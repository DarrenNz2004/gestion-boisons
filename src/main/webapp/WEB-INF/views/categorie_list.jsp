<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Liste des Catégories</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">Liste des Catégories</h2>
    <a href="dashboard" class="btn btn-secondary mb-3">Retour au Tableau de bord</a>
    <a href="categorie/edit" class="btn btn-success mb-3">Ajouter une Catégorie</a>
    <table class="table table-striped">
        <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="categorie" items="${categories}">
            <tr>
                <td>${categorie.id}</td>
                <td>${categorie.nom}</td>
                <td>
                    <a href="categorie/edit?id=${categorie.id}" class="btn btn-warning btn-sm">Modifier</a>
                    <a href="categorie/delete?id=${categorie.id}" class="btn btn-danger btn-sm" onclick="return confirm('Voulez-vous vraiment supprimer cette catégorie ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>