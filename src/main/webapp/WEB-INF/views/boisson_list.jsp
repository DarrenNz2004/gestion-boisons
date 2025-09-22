<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Liste des Boissons</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">Liste des Boissons</h2>
    <a href="dashboard" class="btn btn-secondary mb-3">Retour au Tableau de bord</a>
    <a href="boisson/edit" class="btn btn-success mb-3">Ajouter une Boisson</a>
    <table class="table table-striped">
        <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prix</th>
            <th>Catégorie</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="boisson" items="${boissons}">
            <tr>
                <td>${boisson.id}</td>
                <td>${boisson.nom}</td>
                <td>${boisson.prix}</td>
                <td>${boisson.categorie.nom}</td>
                <td>
                    <a href="boisson/edit?id=${boisson.id}" class="btn btn-warning btn-sm">Modifier</a>
                    <a href="boisson/delete?id=${boisson.id}" class="btn btn-danger btn-sm" onclick="return confirm('Voulez-vous vraiment supprimer cette boisson ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>