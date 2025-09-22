<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Tableau de bord</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2 class="text-center mt-5">Tableau de bord</h2>
    <a href="logout" class="btn btn-secondary mb-3">Déconnexion</a>
    <div class="row">
        <div class="col-md-4">
            <a href="categories" class="btn btn-primary w-100 mb-3">Gérer les Catégories</a>
        </div>
        <div class="col-md-4">
            <a href="boissons" class="btn btn-primary w-100 mb-3">Gérer les Boissons</a>
        </div>
        <div class="col-md-4">
            <a href="ventes" class="btn btn-primary w-100 mb-3">Gérer les Ventes</a>
        </div>
    </div>
</div>
</body>
</html>