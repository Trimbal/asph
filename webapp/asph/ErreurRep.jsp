<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page isErrorPage="true" %>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
	<%-- 
	<META HTTP-EQUIV="Refresh" CONTENT="0; URL=http://10.244.207.246:8080/piaweb/piaweb/index.jsp">
	--%>
	<title>Page d'erreur du pia</title>
</head>
<body>
<div align="center">
	<br>
	<br>
	<p>
		<font face="Verdana" size="2" color="#000066">
			<b>Un Probl&egrave;me d'ordre technique s'est produit au niveau de l'application.</b>
			<br>
			<br>
			<a href="./index.jsp">retour &agrave; la page d'accueil.</a>
		</font>
	</p>


	#####################################################
	#####################################################
    <%if (exception!=null){ %>
	<%= exception %>
<% exception.printStackTrace();}%>
	#####################################################
	#####################################################

	
</div>
</body>
</html>