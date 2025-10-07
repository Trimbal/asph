<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page language="java" import="habillage.* " errorPage="ErreurRep.jsp"%>
<jsp:useBean id="gestStruct" class="habillage.GestionPia" scope="session" />
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%
	if(gestStruct.getAnnee() == 0){
	%>
		<jsp:forward page="Deconnecte.jsp"/>
	<%
	}

	String message = "";

	if ("OK".equals(request.getParameter("MAJ_COORD2"))) {
		if (request.getParameter("NOM") == null
				|| request.getParameter("PRENOM") == null
				|| request.getParameter("EMAIL") == null) {
			message = "<font color=red>Echec lors de la mise &agrave; jour!! les champs munis d'une * sont obligatoires.</font>";
		} else {
			if ("".equals(request.getParameter("NOM").trim())
					|| "".equals(request.getParameter("PRENOM").trim())
					|| "".equals(request.getParameter("EMAIL").trim())) {
				message = "<font color=red>Echec lors de la mise &agrave; jour!! les champs munis d'une * sont obligatoires.</font>";
			} else {
				try {
					message = "<font color=blue>Vos coordonn&eacute;es ont bien &eacute;t&eacute; mises &agrave; jour!!</font>";
					gestStruct.majCoordUser(request);
				} catch (Exception e) {
					message = "<font color=red>Echec lors de la mise &agrave; jour!! Veuillez recommencer.</font>";
				}
			}
		}
	}

	if ("OK".equals(request.getParameter("MAJ_PWD2"))) {
		if (request.getParameter("AncpassWord").trim().length() == 0
				|| request.getParameter("NouvpassWord").trim().length() == 0
				|| request.getParameter("ConfirmpassWord").trim()
						.length() == 0) {
			message = "<font color=red>Echec lors de la mise &agrave; jour!! Tous les champs sont obligatoires.</font>";
		} else {
			if (!gestStruct
					.getUserRep()
					.get_password()
					.toUpperCase()
					.equals(request.getParameter("AncpassWord").trim()
							.toUpperCase())) {
				message ="<font color=red>Echec lors de la mise &agrave; jour!! Votre ancien mot de passe est incorrect.</font>";
			} else {
				if (request
						.getParameter("NouvpassWord")
						.trim()
						.toUpperCase()
						.equals(request.getParameter("ConfirmpassWord")
								.trim().toUpperCase())) {
					try {
						message = "<font color=blue>Votre mot de passe a bien &eacute;t&eacute; mis &agrave; jour!!</font>";
						gestStruct.majPwdUser(request);
					} catch (Exception e) {
						message = "<font color=red>Echec lors de la mise &agrave; jour!! Veuillez recommencer.</font>";
					}
				} else {
					message = "<font color=red>Echec lors de la mise &agrave; jour!! Vous avez mal confirmer votre nouveau mot de passe.</font>";
				}
			}
		}
	}
%>
<html>
<head>
	<title>Investissements d'avenir.</title>
	<link href="../images/favicon.ico" rel="SHORTCUT ICON" />
	<meta http-equiv="pragma" content="nocache">
	<link rel="stylesheet" type="text/css" href="fsRepStruct.css">
	<!--[if lt IE 10]>
		<link rel="stylesheet" type="text/css" href="ie.css">
	<![endif]-->
</head>
<body>
<div id="page">
	<jsp:include page="./MenuHaut.jsp" flush="true">
		<jsp:param name="TitreMenuHaut"
			value="Coordonn&eacute;es personnelles et profil" />
	</jsp:include>
	<div class="menu_container">
		<div id="menu">
			<jsp:include page="./MenuGauche.jsp" flush="true">
				<jsp:param name="pageActive" value="profil" />
			</jsp:include>
		</div>
	</div>
	<div id="contenu">
		<%
			if (message.trim().length() > 0) {
		%>
		<center><%=message%></center>
		<br> <br>
		<%
			}
		%>


		<table align="center" width="95%">
			<tr>
				<td width="53%">
					<form name="formProfil" method="POST" action="Profil.jsp">
						<table>
							<tr>
								<td colspan="2"><b><u>1) Vos coordonn&eacute;es
											personnelles: (les champs munis d'une * sont obligatoires)</u> </b></td>
							</tr>
							<tr>
								<td>&nbsp;</td>
							</tr>
							<tr>
								<td>Identifiant&nbsp;&nbsp;&nbsp;&nbsp;</td>
								<td><font color="red"><%=gestStruct.getUserRep().get_login().toUpperCase()%></font>
								</td>
							</tr>
							<tr>
								<td>Nom (*)</td>
								<td><input type="text" name="NOM" maxlength="30"
									value="<%=gestStruct.getUserRep().get_nom()%>" size="15">
								</td>
							</tr>
							<tr>
								<td>Pr&eacute;nom (*)</td>
								<td><input type="text" name="PRENOM" maxlength="30"
									value="<%=gestStruct.getUserRep().get_prenom()%>" size="15">
								</td>
							</tr>
							<tr>
								<td>Courriel (*)</td>
								<td><input type="text" name="EMAIL" maxlength="100"
									value="<%=gestStruct.getUserRep().get_email()%>" size="30"
									onBlur="verifMail(this)"></td>
							</tr>
							<tr>
								<td>T&eacute;l&eacute;phone</td>
								<td><input type="text" name="TEL" maxlength="20"
									value="<%=gestStruct.getUserRep().get_tel()%>" size="15">
								</td>
							</tr>
							<tr>
								<td>Fax</td>
								<td><input type="text" name="FAX" maxlength="20"
									value="<%=gestStruct.getUserRep().get_fax()%>" size="15">
								</td>
							</tr>
							<tr>
								<td>Adresse</td>
								<td><input type="text" name="ADRESSE" maxlength="100"
									value="<%=gestStruct.getUserRep().get_adresse()%>" size="30">
								</td>
							</tr>
							<tr>
								<td>Code postal</td>
								<td><input type="text" name="CP" maxlength="5"
									value="<%=gestStruct.getUserRep().get_cPostal()%>" size="10"
									onBlur="verifNumeroEntier(this)"></td>
							</tr>
							<tr>
								<td>Ville</td>
								<td><input type="text" name="VILLE" maxlength="50"
									value="<%=gestStruct.getUserRep().get_ville()%>" size="15">
								</td>
							</tr>
							<tr>
								<td>&nbsp;</td>
							</tr>
							<tr>
								<td colspan="2" align="center"><input type="button"
									name="MAJ_COORD"
									value="Mettre &agrave; jour vos coordonn&eacute;es"
									onClick="this.value='Patientez...';this.disabled=true;MAJ_COORD2.value='OK';document.formProfil.submit();">
									<input type="hidden" name="MAJ_COORD2" value="KO"></td>
							</tr>
						</table>
					</form></td>
				<td width="2%">&nbsp;</td>
				<td width="*" valign="top">
					<form name="formProfil2" method="POST" action="Profil.jsp">
						<table>
							<tr>
								<td colspan="2"><b><u>2) Votre mot de passe (tous
											les champs sont obligatoires)</u> </b></td>
							</tr>
							<tr>
								<td>&nbsp;</td>
							</tr>
							<tr>
								<td>Votre ancien mot de passe</td>
								<td><input type="password" maxlength="10"
									name="AncpassWord" size="10">
								</td>
							</tr>
							<tr>
								<td>Votre nouveau mot de passe (5 caract&egrave;res minimum)</td>
								<td><input type="password" maxlength="10"
									name="NouvpassWord" size="10" onBlur="verifMDP(this)">
								</td>
							</tr>
							<tr>
								<td>Confirmmation du nouveau mot de passe&nbsp;&nbsp;</td>
								<td><input type="password" maxlength="10"
									name="ConfirmpassWord" size="10">
								</td>
							</tr>
							<tr>
								<td>&nbsp;</td>
							</tr>
							<tr>
								<td colspan="2" align="center"><input type="button"
									name="MAJ_PWD" value="Mettre &agrave; jour votre mot de passe"
									onClick="this.value='Patientez...';this.disabled=true;MAJ_PWD2.value='OK';document.formProfil2.submit();">
									<input type="hidden" name="MAJ_PWD2" value="KO"></td>
							</tr>
							<tr>
								<td>&nbsp;</td>
							</tr>
							<%--
							<tr>
								<td colspan="2"><b><u>3) Votre profil</u> </b></td>
							</tr>
							<tr>
								<td>&nbsp;</td>
							</tr>
							<tr>
								<td colspan="2">Vous avez le profil <b><%=gestStruct.getUserRep().get_profil().get_libelleCourt()%></b>.&nbsp;<%=gestStruct.getUserRep().get_profil().get_libelleLong()%>&nbsp;avec
									les droits suivants sur chacune de ces structures :<br> -
									cr&eacute;ation d'une nouvelle structure:&nbsp; <%
 	if (gestStruct.getUserRep().get_profil().is_permetCreat()) {
 %> <b>oui</b> <%
 	} else {
 %> <b>non</b> <%
 	}
 %> <br>- mise &agrave; jour des structures:&nbsp; <%
 	if (gestStruct.getUserRep().get_profil().is_permetModif()) {
 %> <b>oui</b> <%
 	} else {
 %> <b>non</b> <%
 	}
 %> <br>- suppression des liens:&nbsp; <%
 	if (gestStruct.getUserRep().get_profil().is_permetSuppr()) {
 %> <b>oui</b> <%
 	} else {
 %> <b>non</b> <%
 	}
 %>
								</td>
							</tr>
							--%>
						</table>
					</form></td>
			</tr>
		</table>
	</div>
	</div>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<br>
	<jsp:include page="./Footer.jsp" flush="true">
		<jsp:param name="TitreMenuHaut" value="Accueil" />
	</jsp:include>
</body>
</html>