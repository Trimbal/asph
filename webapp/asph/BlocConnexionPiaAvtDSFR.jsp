<%@ page language="java" import="habillage.Proprietes" autoFlush="true" %>
<jsp:useBean id= "gestStruct"  class= "habillage.GestionPia" scope= "session"/>
<%

String message = request.getParameter("message");
if(message == null)
	message = "";  
if ("OK".equals(request.getParameter("INIT")))  
	gestStruct.setUserRep(null);   

if(("OK").equals(request.getParameter("DemandeConnexion"))){  
	String userName = request.getParameter("UserName"); 
    String passWord = request.getParameter("passWord");  
    %>    
	<jsp:useBean id="ident"  class="habillage.IdentRepStruct" scope="page"/>
    	<jsp:setProperty name="ident" property="_login" value="<%=userName%>"/>
        <jsp:setProperty name="ident" property="_password" value="<%=passWord%>"/>
        <jsp:setProperty name="ident" property="_adrIP" value="<%=request.getRemoteAddr()%>"/>
<%  
	try{ 
		/*
		
		String prefixIp = ident.get_adrIP().substring(0,6).trim();
		String adrloc=Proprietes.getString("ip.adr");
		if(!adrloc.contains(prefixIp))
		{   
			System.out.println("non autorisé "+prefixIp+ "pte "+adrloc);
			*/
		%>
		<%-- <jsp:forward page="ErreurRep.jsp"/> --%>
		<%
		// }
		
  	   	gestStruct.setUserRep(ident);
  	   	// Modif du 10/8/2017, pour protection de sécurité (2 url)
  	   	// CleProfil mis à 2 au lieu de 0 pour Confinement
  	   	boolean euser = gestStruct.existUserRep(request);
  	    String env=Proprietes.getEnv();
  	    if (!env.equals("_DEV")&&request.getRequestURI().indexOf(".in")>0&&
  	    		gestStruct.getUserRep().get_profil().get_cleProfil()!=0||
  	    				!env.equals("_DEV")&&request.getRequestURI().indexOf(".in")<0&&
  	    	    		gestStruct.getUserRep().get_profil().get_cleProfil()==2)
  	    {%>
  	    	<jsp:forward page="ErreurRep.jsp"/>
  			<%}  	     	    
        if (euser){
        	
        	
       // 	gestStruct.setNbDoublons(repStruct.Doublon.recuptNbDoublons(gestStruct.getConn(), gestStruct.get_userRep().get_filtre()));
       // 	gestStruct.recupNomFichierCorresp();
	//		gestStruct.fermerConnection();
	    	//gestStruct.insertConnexion();
       	//	gestStruct.preparerCriteres();
       	%>
        	<jsp:forward page="ChoixCriteres.jsp"/>
       	<% 
        }else{ 
        	message = "Votre code utilisateur ou votre mot de passe est incorrect!";
        	gestStruct.setUserRep(null);%>
            <jsp:forward page="index.jsp">
            	<jsp:param name="connexion" value="KO"/>
            </jsp:forward>  
         <%} 
    }catch(Exception e){
    	gestStruct.setUserRep(null);
        message="Votre code utilisateur ou votre mot de passe est incorrect!";
    }

}
 
String pageActive = "";
String nbPage = "0";
if(request.getParameter("pageActive") != null){
	pageActive = request.getParameter("pageActive");
}
if(request.getParameter("nbPage") != null){
	nbPage = request.getParameter("nbPage");
}

%>	
	<p class="erreur">
		<%=message %>
	</p>
		<form method="POST" action="BlocConnexionPia.jsp" name="formConnect">
			<label for="input_login">Identifiant</label>
			<input type="text" name="UserName" size="15" tabindex="1">
			<label for="input_mdp">Mot de passe</label>
			<input type="password" name="passWord" size="15" tabindex="2"><br>
			<input type="submit" class="submit" tabindex="3" name="DemandeConnexion" value="OK">
			<input type="hidden" name="DemandeConnexion2" value="OK">
	    </form>
	    

