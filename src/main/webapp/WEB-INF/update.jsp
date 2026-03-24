<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier utilisateur</title>
    <link rel="stylesheet" type="text/css" href="css/design.css">
</head>
<body>

<header>GESTION DES UTILISATEURS</header>

<nav>
    <ul>
        <li><a href="add">Ajouter</a></li>
        <li><a href="list" class="active">Lister</a></li>
    </ul>
</nav>

<section>
    <h1 id="titre-principal">Modifier l'utilisateur</h1>

    <form action="${pageContext.request.contextPath}/update" method="post">
        <!-- Champ caché pour l'ID -->
        <input type="hidden" name="id" value="${utilisateur.id}">

        <label for="nom">Nom :</label>
        <input type="text" id="nom" name="nom"
               value="<c:out value='${param.nom != null ? param.nom : utilisateur.nom}'/>" required>
        <c:if test="${!empty erreurs.nom}">
            <span class="error">${erreurs.nom}</span>
        </c:if>
        <br>

        <label for="prenom">Prénom :</label>
        <input type="text" id="prenom" name="prenom"
               value="<c:out value='${param.prenom != null ? param.prenom : utilisateur.prenom}'/>" required>
        <c:if test="${!empty erreurs.prenom}">
            <span class="error">${erreurs.prenom}</span>
        </c:if>
        <br>

        <label for="login">Login :</label>
        <input type="text" id="login" name="login"
               value="<c:out value='${param.login != null ? param.login : utilisateur.login}'/>" required>
        <c:if test="${!empty erreurs.login}">
            <span class="error">${erreurs.login}</span>
        </c:if>
        <br>

        <label for="password">Password :</label>
        <input type="password" id="password" name="password"
               value="<c:out value='${param.password != null ? param.password : utilisateur.password}'/>" required>
        <c:if test="${!empty erreurs.password}">
            <span class="error">${erreurs.password}</span>
        </c:if>
        <br>
        
        <input type="password" id="passwordConfirm" name="passwordConfirm" required>
		<c:if test="${!empty erreurs.passwordConfirm}">
		    <span class="error">${erreurs.passwordConfirm}</span>
		</c:if>
		<br>

        <input type="submit" value="Modifier">
    </form>

</section>

<footer>M2GLSI &copy; Décembre 2025</footer>

</body>
</html>