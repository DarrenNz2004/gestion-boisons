<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Liste des Ventes</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">Liste des Ventes</h2>
    <a href="dashboard" class="btn btn-secondary mb-3">Retour au Tableau de bord</a>
    <a href="vente/edit" class="btn btn-success mb-3">Ajouter une Vente</a>
    <table class="table table-striped">
        <thead>
        <tr>
            <th>ID</th>
            <th>Boisson</th>
            <th>Quantité</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="vente" items="${ventes}">
            <tr>
                <td>${vente.id}</td>
                <td>${vente.boisson.nom}</td>
                <td>${vente.quantite}</td>
                <td>${vente.dateVente}</td>
                <td>
                    <a href="vente/edit?id=${vente.id}" class="btn btn-warning btn-sm">Modifier</a>
                    <a href="vente/delete?id=${vente.id}" class="btn btn-danger btn-sm" onclick="return confirm('Voulez-vous vraiment supprimer cette vente ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>