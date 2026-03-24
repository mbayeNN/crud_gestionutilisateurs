<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des utilisateurs</title>
    <link rel="stylesheet" type="text/css" href="css/design.css">
</head>

<body>

<header>
    GESTION DES UTILISATEURS
</header>

<nav>
    <ul>
        <li><a href="add">Ajouter</a></li>
        <li><a href="list" class="active">Lister</a></li>
    </ul>
</nav>

<section>
    <h1 id="titre-principal">Liste des utilisateurs</h1>

    <c:choose>
        <c:when test="${empty utilisateurs}">
            <p class="message-vide">Désolé, la liste des utilisateurs est vide !</p>
        </c:when>

        <c:otherwise>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Login</th>
                    <th>Password</th>
                    <th colspan="2">Actions</th>
                </tr>

                <c:forEach var="utilisateur" items="${utilisateurs}">
                    <tr>
                        <td>${utilisateur.id}</td>
                        <td>${utilisateur.nom}</td>
                        <td>${utilisateur.prenom}</td>
                        <td>${utilisateur.login}</td>
                        <td>${utilisateur.password}</td>
                        <td>
                            <a class="btn edit" href="update?id=${utilisateur.id}">Modifier</a>
                        </td>
                        <td>
                            <a class="btn delete"
                               href="delete?id=${utilisateur.id}"
                               onclick="return confirm('En êtes-vous sûr ?');">
                                Supprimer
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</section>

<footer>
    M2GLSI &copy; Décembre 2025
</footer>

</body>
</html>
