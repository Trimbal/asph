<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="habillage.*" %>
<jsp:useBean id="gestStruct" class="habillage.GestionPia" scope="session" />

<%
    // Récupération des paramètres (défaut = index)
    String pageActive = request.getParameter("pageActive");
    if (pageActive == null || pageActive.isEmpty()) pageActive = "index";

    String nbPage = request.getParameter("nbPage");
    if (nbPage == null) nbPage = "0";

    // Construire les classes (pas de méthode Java dans le scriptlet)
    String classCritere = "fr-sidemenu__item";
    if ("critere".equals(pageActive) || "index".equals(pageActive)) classCritere += " fr-sidemenu__item--active";

    String classListe = "fr-sidemenu__item";
    if ("liste".equals(pageActive)) classListe += " fr-sidemenu__item--active";

    String classDetail = "fr-sidemenu__item";
    if ("detail".equals(pageActive) || "modifie".equals(pageActive)) classDetail += " fr-sidemenu__item--active";

    String classExport = "fr-sidemenu__item";
    if ("export".equals(pageActive)) classExport += " fr-sidemenu__item--active";

    String classAide = "fr-sidemenu__item";
    if ("aide".equals(pageActive)) classAide += " fr-sidemenu__item--active";

    String classProfil = "fr-sidemenu__item";
    if ("profil".equals(pageActive)) classProfil += " fr-sidemenu__item--active";

    boolean isAccueil = "index".equals(pageActive);
%>

<nav class="fr-sidemenu" aria-label="Menu latéral">
  <ul class="fr-sidemenu__list">

    <!-- Toujours présent : Sélection -->
    <li class="<%= classCritere %>">
      <a class="fr-sidemenu__link" href="ChoixCriteres.jsp">Sélection</a>
    </li>

    <% if (!isAccueil) { %>
      <!-- Ces éléments n'apparaissent que hors page index -->
      <li class="<%= classListe %>">
        <a class="fr-sidemenu__link" href="ListeStruct.jsp?nbPage=<%= nbPage %>">Liste actions</a>
      </li>

      <li class="<%= classDetail %>">
        <a class="fr-sidemenu__link" href="ModifieStruct.jsp">Détail</a>
      </li>

      <li class="<%= classExport %>">
        <a class="fr-sidemenu__link" href="Export.jsp?nbPage=<%= nbPage %>">Export</a>
      </li>

      <li class="<%= classAide %>">
        <a class="fr-sidemenu__link" href="Aide.jsp">Aide</a>
      </li>

      <% if (gestStruct != null && gestStruct.getUserRep() != null && gestStruct.getUserRep().is_isAuth()) { %>
        <li class="<%= classProfil %>">
          <a class="fr-sidemenu__link" href="Profil.jsp">Profil</a>
        </li>

        <li class="fr-sidemenu__item">
          <a class="fr-sidemenu__link" href="index.jsp?INIT=OK">Déconnexion</a>
        </li>
      <% } %>
    <% } else { %>
      <!-- Optionnel: si utilisateur non connecté, on peut afficher Accueil (ou rien) -->
      <% if (!(gestStruct != null && gestStruct.getUserRep() != null && gestStruct.getUserRep().is_isAuth())) { %>
        <li class="fr-sidemenu__item">
          <a class="fr-sidemenu__link" href="index.jsp">Accueil</a>
        </li>
      <% } %>
    <% } %>

  </ul>
</nav>
