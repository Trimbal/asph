<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String message = (String) request.getAttribute("message");
%>

<form method="POST" action="BlocConnexionPia.jsp" class="fr-col-12 fr-col-md-6 fr-mt-4w">

    <!-- Champ Identifiant -->
    <div class="fr-input-group">
        <label class="fr-label" for="username">Identifiant</label>
        <input class="fr-input" type="text" id="username" name="UserName" required>
    </div>

    <!-- Champ Mot de passe -->
    <div class="fr-input-group fr-mt-3w">
        <label class="fr-label" for="password">Mot de passe</label>
        <input class="fr-input" type="password" id="password" name="passWord" required>
    </div>

    <!-- Message d’erreur -->
    <% if (message != null && !message.isEmpty()) { %>
        <p class="fr-error-text fr-mt-2w"><%= message %></p>
    <% } %>

    <!-- Bouton de connexion -->
    <div class="fr-mt-4w">
        <button class="fr-btn" type="submit" name="DemandeConnexion" value="OK">
            Se connecter
        </button>
    </div>

</form>
