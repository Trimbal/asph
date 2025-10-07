<%@ page language="java" autoFlush="true" import="habillage.*"%>
<jsp:useBean id="gestStruct" class="habillage.GestionPia" scope="session" />

<% 
String message = request.getParameter("message");
if(message == null)
	message = "";  
 

	String pageActive = "";
	String nbPage = "0";
	if (request.getParameter("pageActive") != null) {
		pageActive = request.getParameter("pageActive");
	}
	if (request.getParameter("nbPage") != null) {
		nbPage = request.getParameter("nbPage");
	}


	if ("critere".equals(pageActive)) {
%>
		<ul>
			<li class="enCours">S&eacute;lection</li>
		</ul>
<%
	} 
	else if ("nouvelle".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
<%
	} else if ("profil".equals(pageActive)||"liste".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
<%
	} else if ("majXML".equals(pageActive) || "doublons".equals(pageActive) || "estModifie".equals(pageActive) || "compare".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
<%
	} else if ("liste".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li class="enCours">Liste actions</li>
		</ul>
<%
	} else if ("detail".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste Actions</a></li>
		</ul>
		<ul>
			<li class="enCours">D&eacute;tail</li>
		</ul>
<%
	} else if ("modifie".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste Actions</a></li>
		</ul>
		<ul>
			<li><a href="PresenteStruct.jsp">Consultation</a></li>
		</ul>
<%
	} else if ("pageERC".equals(pageActive) || "pageEtab".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste Actions</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageTheme".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageLOLF".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageADH".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageFil".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					Actions</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageDomAppli".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageClassScien".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("choixStructLiee".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("listeChoixStructALiee".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	} else if ("pageResp".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste
					s</a></li>
		</ul>
		<ul>
			<li><a href="ModifieStruct.jsp">D&eacute;tail</a></li>
		</ul>
<%
	}
	
	if ("export".equals(pageActive)) {
%>
		<ul>
			<li><a href="ChoixCriteres.jsp">S&eacute;lection</a></li>
		</ul>
		<ul>
			<li><a href="ListeStruct.jsp?nbPage=<%=nbPage%>">Liste Actions</a></li>
		</ul>
		<ul>
			<li class="enCours">Export</li>
		</ul>
<%
	} else if (gestStruct.getUserRep() != null) {
		if (gestStruct.getUserRep().is_isAuth()) {
			if ("liste".equals(pageActive)) {
%>	    <ul>
			<li><a href="Export.jsp?nbPage=<%=nbPage%>">Export</a></li>
		</ul>
<%
			} else {
				// rien ?
			}
		}
	}
%>
<ul>
		     <li><a href="Aide.jsp">Aide</a></li>
</ul>
<%-- Menus réservés aux utilisateurs authentifiés --%>
<%
/*
  String env=Proprietes.getEnv();
  System.out.println("Env "+env);
  if (!env.equals("_DEV")&&request.getRequestURI().indexOf("in")>0||env.equals("_DEV"))
	  */

	if (gestStruct.getUserRep() != null) {
		if (gestStruct.getUserRep().get_profil().is_permetCreat()) {
			if ("nouvelle".equals(pageActive)) {
		%>
		<ul>
			<li class="enCours">Cr&eacute;er </li>
		</ul>
		<%
			} else {
%>     	<ul>
			<li><a href="NouvelleStruct.jsp">Cr&eacute;er Action</a></li>
		</ul>
		<%--
		<% } else { %>
		<ul>
			<li><a href="http://localhost:8080/piaUnJob/index.jsp">Rafraichissement base de donn&eacute;es piaf</a></li>
		</ul>
		--%>
<%
			}
			
			if ("majXML".equals(pageActive)) {
%>
        <%--
		<ul>
			<li class="enCours">Transfert XML</li>
		</ul>
		--%>
<%
			} else {
%>
        <%--
		<ul>
			<li><a href="./ChargeXML.jsp">Transfert XML</a></li>
		</ul>
		--%>
<%
			}
			
			if("doublons".equals(pageActive)){
%>
		<ul>
			<li class="enCours">Doublons</li>
		</ul>
			<%}else{ %>
		
<%
			} 
			
			if("estModifie".equals(pageActive)){
%>
        <%--
		<ul>
			<li class="enCours">Appariement des partenaires</li>
		</ul>
		--%>
<%
			}
			else{
%>      <%--
		<ul>
			<li><a href="ListeSw.jsp">Appariement des partenaires</a></li>
		</ul>
		--%>
<%
			}
			if("compare".equals(pageActive)){
%>
		<ul>
			<li class="enCours">D&eacute;tail modifications</li>
		</ul>
<%
			} else {
				// rien : lien vers la page non affiché
			}
		}
		//estModifie
		
		if (gestStruct.getUserRep().is_isAuth()) {
			if (!"profil".equals(pageActive)) {
%>
		<ul>
			<li><a href="Profil.jsp" class="MGLienModif">Profil</a></li>
		</ul>
<%
			} else {
%>
		<ul>
			<li class="enCours">Profil</li>
		</ul>
<%
			}
%>      
		<ul>
			<li><a href="index.jsp?INIT=OK">D&eacute;connexion</a></li>
		</ul>
		
<!-- 	style="{background:none;color:blue;font-weight:normal;text-transform:none; text-decoration:none;}"	-->
		<br/><hr style="color='#0097C9'"/><br/>
		<%--
		<ul>
			<li><a href="<%=Proprietes.getString("chemin.url_fichier") %>/<%=gestStruct.getNomFichierCorresp() %>" >Liste des correspondants &eacute;tablissements</a></li>
		</ul>
		--%>
<%
			if(gestStruct.getUserRep().get_profil().get_cleProfil() == 0){
				if(!"fichierCorresp".equals(pageActive)){
%>
       <%--
					<ul>
						<li><a href="ChargeFichierCorresp.jsp" class="MGLienModif">Upload fichier projets piaf</a></li>
					</ul>
		--%>
<%
				}
				else{
%>
          <%--
					<ul>
						<li class="enCours">Upload fichier projets piaf</li>
					</ul>
		--%>
<%
				}
			}
		} else {
%>
		<ul>
			<li><a href="index.jsp?INIT=OK">Accueil</a></li>
		</ul>
<%
		}		
	}
	// fin menus réservés aux utilisateurs authentifiés

	if ("index".equals(pageActive)) {
		if (message.length() > 1) {
%>
		<font class="MGPageActive"> <%=message%> </font>
<%
		}
%>
		<form method="POST" action="MenuGauche.jsp" name="formConnect">
			<!-- 			
			<label for="input_login">Identifiant</label>
			<input type="text" name="UserName" size="15" tabindex="1">
			<label for="input_mdp">Mot de passe</label>
			<input type="password" name="passWord" size="15" tabindex="2"><br>
			<input type="submit" class="submit" tabindex="3" name="DemandeConnexion" value="Valider" onClick="this.value='Patientez...';this.disabled=true;DemandeConnexion2.value='OK';document.formConnect.submit();this.value='Connexion';this.disabled=false;">
			<input type="hidden" name="DemandeConnexion2" value="KO"> 
			-->
			<table width="100%">
				<tr>
					<td align="center">
						<h3>Connexion</h3>
					</td>
				</tr>
				<tr>
					<td>&nbsp;&nbsp;
						<font color="white" size="2"><b>Code utilisateur</b> </font><br> &nbsp;&nbsp;
						<input type="text" name="UserName" size="15" tabindex="1"> &nbsp;&nbsp;
						<font color="white" size="2"><b>Mot de passe</b> </font><br>&nbsp;&nbsp;
						<input type="password" name="passWord" size="15" tabindex="2"><br> 
						<input type="submit" class="submit" tabindex="3" name="DemandeConnexion" value="Valider" 
								onClick="this.value='Patientez...';this.disabled=true;DemandeConnexion2.value='OK';document.formConnect.submit();this.value='Connexion';this.disabled=false;">
						<input type="hidden" name="DemandeConnexion2" value="KO">
					</td>
				</tr>
			</table>
		</form>
<%
	}
%>

