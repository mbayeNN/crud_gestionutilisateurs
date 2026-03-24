<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter un utilisateur</title>
    <link rel="stylesheet" type="text/css" href="css/design.css">
</head>
<body>

<header>GESTION DES UTILISATEURS</header>

<nav>
    <ul>
        <li><a href="add" class="active">Ajouter</a></li>
        <li><a href="list">Lister</a></li>
    </ul>
</nav>

<section>
    <h1 id="titre-principal">Ajouter un nouvel utilisateur</h1>

    <form action="${pageContext.request.contextPath}/add" method="post">
        
        <label for="nom">Nom :</label>
        <input type="text" id="nom" name="nom" value="${param.nom}" required>
        <c:if test="${!empty erreurs.nom}">
            <span class="error">${erreurs.nom}</span>
        </c:if>
        <br>

        <label for="prenom">Prénom :</label>
        <input type="text" id="prenom" name="prenom" value="${param.prenom}" required>
        <c:if test="${!empty erreurs.prenom}">
            <span class="error">${erreurs.prenom}</span>
        </c:if>
        <br>

        <label for="login">Login :</label>
        <input type="text" id="login" name="login" value="${param.login}" required>
        <c:if test="${!empty erreurs.login}">
            <span class="error">${erreurs.login}</span>
        </c:if>
        <br>

        <label for="password">Password :</label>
        <input type="password" id="password" name="password" required>
        <c:if test="${!empty erreurs.password}">
            <span class="error">${erreurs.password}</span>
        </c:if>
        <br>
        
        <label for="passwordConfirm">Confirmer le mot de passe :</label>
		<input type="password" id="passwordConfirm" name="passwordConfirm" required>
		<c:if test="${!empty erreurs.passwordConfirm}">
		    <span class="error">${erreurs.passwordConfirm}</span>
		</c:if>
		<br>

        <input type="submit" value="Ajouter">
    </form>

</section>

<footer>M2GLSI &copy; Décembre 2025</footer>

</body>
</html>