<%@ page contentType="text/html;charset=ISO-8859-1"%>
<%@ page language="java" import="habillage.*, bdd.*, java.util.*" errorPage="ErreurRep.jsp"%>
<jsp:useBean id="gestStruct" class="habillage.GestionPia" scope="session" />

<%
	if(gestStruct.getAnnee() == 0 || gestStruct.getUserRep() == null){
%>
		<jsp:forward page="Deconnecte.jsp"/>
<%
	}

	String message = "";
	String nomFichier = "";
	String debutUrlFichier = Proprietes.getString("chemin.url_fichier");
	int nbPage;
	boolean fichierOK = false;
	try {
		nbPage = Integer.parseInt(request.getParameter("nbPage"));
	} catch (NumberFormatException nfe) {
		nbPage = 0;
	} catch (NullPointerException npe) {
		nbPage = 0;
	}

	if (request.getParameter("ENVOI") != null) {

		 
		String[] rubriques = new String[4];
		if ("XLS".equals(request.getParameter("FORMAT"))) {
			
			if (gestStruct.getUserRep().get_login().equals("PUBLIC"))
				nomFichier=gestStruct.construireFichierExport(request.getParameter("FORMAT"),
						"public", rubriques);
			else
			nomFichier=gestStruct.construireFichierExport(request.getParameter("FORMAT"),
								request.getParameter("TYPE_EXPORT"), rubriques);
					fichierOK = true;			
		}
		else if ("FIN".equals(request.getParameter("FORMAT")))
				{
				nomFichier=gestStruct.construireFichierExport(request.getParameter("FORMAT"),
					"mult", rubriques);
				fichierOK = true;
				}
		else if ("".equals(request.getParameter("FORMAT"))) {
			message = "Vous devez choisir le format du fichier";
		} 
		else {
			message = "Cette fonctionnalit&eacute; n'est pas encore disponible.";
		}
	}
%>

<html>
<head>
	<title>Investissements d'Avenir.</TITLE>
	<link href="../images/favicon.ico" rel="SHORTCUT ICON" />
	<meta http-equiv="pragma" content="nocache">
	<link rel="stylesheet" type="text/css" href="fsRepStruct.css">
	<!--[if lt IE 10]>
		<link rel="stylesheet" type="text/css" href="ie.css">
	<![endif]-->
</head>
<body onLoad="document.getElementById('typ_exp').style.display='none';document.getElementById('champ_suppl').style.display='none';document.getElementById('champ_suppl').style.display='none';">

<div id="page">
	<jsp:include page="./MenuHaut.jsp" flush="true">
		<jsp:param name="TitreMenuHaut" value="Export des donn&eacute;es" />
	</jsp:include>
	<div class="menu_container">
		<div id="menu">
			<jsp:include page="./MenuGauche.jsp" flush="true">
				<jsp:param name="pageActive" value="export" />
				<jsp:param name="nbPage" value="<%=nbPage %>" />
			</jsp:include>
		</div>
	</div>
	<div id="contenu">
		<p class="erreur">
			<%=message%>
		</p>
		
			<b>Cr&eacute;ation d'un fichier avec les informations relatives aux actions s&eacute;lectionn&eacute;es.</b>
		</p>
		<%
			if (request.getParameter("ENVOI") != null && fichierOK) {
		%>
		<p class="erreur">
			Le fichier a &eacute;t&eacute; cr&eacute;&eacute; et est disponible 
			<a href="<%=debutUrlFichier%><%=nomFichier%>" target="_blank">en cliquant ici</a>.
		</p>
		<%
			}
		%>

		<form name="formCritExp" action="Export.jsp" method="POST">
			<table border="0" cellpadding="5" width="80%">
				<tr>
					<td width="40%">Type du fichier d'export :</td>
					<td width="60%"><select name="FORMAT" id="format"
						onChange="document.getElementById('champ_suppl').style.display='none';if(document.getElementById('format').value=='XLS'){document.getElementById('typ_exp').style.display='block';}else{document.getElementById('typ_exp').style.display='none';}">
					<%-- 
							<option value="">S&eacute;lectionner le rapport</option>
								
							<option value="">----------------------------------------</option>
						--%>	
							<option value="XLS">Rapport G&eacute;n&eacute;ral</option>
							<%-- 
							<% if (gestStruct.getUserRep().get_profil().is_permetCreat()) 
							{ %>
							<option value="FIN">Rapport financier</option>
							<%} %>							
							<%--option value="CSV">Fichier CSV (s&eacute;parateur point-virgule)</option--%>
					</select></td>
				</tr>
				
				<%if(gestStruct.getUserRep().get_profil().get_cleProfil() == 0){ %>
				<%--
				<tr>
					<td colspan = "2">
						Pour l'export Excel, si vous d&eacute;sirez exporter les financements, cochez la case <input type="checkbox" name="IS_FOR_PEL" value="PELICAN">
					</td>
				</tr>
				--%>
				<%} %>	
				
				<tr id="typ_exp">
					<td>Type d'export : </td>
					<td>
						<input type="radio" checked name="TYPE_EXPORT" id="TYPE_EXPORT" value="simple"
								onClick="document.getElementById('champ_suppl').style.display='none';" />
							&nbsp;Simple<br/><br/> 
						<%-- <input type="radio" name="TYPE_EXPORT" id="TYPE_EXPORT1" value="complet"
								onClick="document.getElementById('champ_suppl').style.display='block';" />
							&nbsp;Personnalis&eacute; --%>
					</td>
				</tr>
				<%-- Pour export personnalisé, à voir plus tard, AG - le 06/08/2015 
				<tr>
					<td colspan="2">
					
						<table id="champ_suppl">
							<tr>
								<td colspan="2">
									Dans le cas d'un export personnalis&eacute;, indiquez ci-dessous les donn&eacute;es
									&agrave; ajouter (par rapport &agrave; l'export simple)
								</td>
							</tr>
							<tr>
								<td>Adresse</td>
								<td><input type="checkbox" name="ADR" value="ADR">
								</td>
							</tr>
							<tr>
								<td>Etablissements</td>
								<td><input type="checkbox" name="ETAB" value="ETAB">
								</td>
							</tr>

							<tr>
								<td>Domaines scientifiques</td>
								<td><input type="checkbox" name="DS" value="DS"></td>
							</tr>						
						</table></td>
				</tr>
            --%>
				<tr>
					<td colspan="2"><input type="submit" name="ENVOI"
						value="Cr&eacute;er le fichier"></td>
				</tr>
			</table>
		</form>
	</div>
	</div>
	<br>
	<br>
	<br>
	<br>
		<jsp:include page="./Footer.jsp" flush="true">
			<jsp:param name="TitreMenuHaut" value="Accueil" />
		</jsp:include>
	</BODY>
</HTML>
