<%@ page contentType="text/html;charset=WINDOWS-1252"%>
<%@ page language="java" import="habillage.*, java.util.* "%>

<!DOCTYPE HTML>
<html>
<head>
<title>Logiciel Peritia</title>
<link href="../images/favicon.ico" rel="SHORTCUT ICON" />
<meta http-equiv="pragma" content="nocache"> 
<link rel="stylesheet" type="text/css" href="fsRepStruct.css">
</head>
<body>
<div id="page">
	<jsp:include page="./MenuHaut.jsp" flush="true">
		<jsp:param name="TitreMenuHaut" value="Accueil" />
	</jsp:include>
<div class="menu_container">
		<div id="menu">
			<ul>
				<li><a href="./ChoixCriteres.jsp?PUBLIC=OK">Acc&egrave;s consultation</a>
				</li>
			</ul>
		</div>
</div>
	
		<!---========================  Debut Bloc Contenu  ================================-->
		<div id="contenu">

		<!--=========================  Debut Bloc Encadre ================================-->
		<div class="encadre">
			<h2>Connexion</h2>
			<div class="encadre_contenu">				
				<jsp:include page="./BlocConnexionPia.jsp" flush="true">
					<jsp:param name="pageActive" value="index" />
					
				</jsp:include>
			</div>
		</div>
		<!--==========================  Fin Bloc Encadre  =================================-->
  <ul>
<p class=Blocavecpuce style='mso-list:l0 level1 lfo1'><![if !supportLists]><span
style='font-family:Symbol;mso-fareast-font-family:Symbol;mso-bidi-font-family:
Symbol'><span style='mso-list:Ignore'>•<span style='font:7.0pt "Times New Roman"'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
</span></span></span><![endif]>L’application PIA WEB référence les différentes
actions du Programme Investissements d’avenir placées sous la responsabilité du
MESRI et du Secrétariat général pour l’investissement (SGPI).<span
style='mso-spacerun:yes'>   </span>La gestion de l’ensemble de ses actions est
opérée par <a
href="http://www.agence-nationale-recherche.fr/investissements-d-avenir/projets-finances/">l’Agence
nationale de la recherche</a> (ANR), à l’exception des actions <i
style='mso-bidi-font-style:normal'>e-Fran, Territoires d’innovation et
Territoire d’innovation pédagogique </i>gérées par la <a
href="https://www.caissedesdepots.fr/investissements-davenir">Caisse des dépôts
et consignations</a> (CDC)<i style='mso-bidi-font-style:normal'> et <span
class=SpellE>Disrupt’Campus</span> </i>par <a
href="https://www.bpifrance.fr/Qui-sommes-nous/Nos-partenaires/Secretariat-General-pour-l-Investissement-SGPI-.-Programme-Investissements-d-Avenir/Programme-Investissements-d-Avenir/Programme-Investissements-d-Avenir">BPI
France
</a>. </p>

<p class=Blocavecpuce style='text-align:justify;mso-list:l0 level1 lfo1'><![if !supportLists]><span
style='font-family:Symbol;mso-fareast-font-family:Symbol;mso-bidi-font-family:
Symbol'><span style='mso-list:Ignore'>•<span style='font:7.0pt "Times New Roman"'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
</span></span></span><![endif]>Cliquez sur le bouton &quot;ACCES CONSULTATION&quot;
pour accéder à l’application et effectuer des recherches selon les critères
proposés.Le bouton &quot;Aide&quot; vous présentera le guide d’utilisation de l’application et vous aidera à affiner vos recherches.</p>

<p class=Blocavecpuce style='text-align:justify;mso-list:l0 level1 lfo1'><![if !supportLists]><span
style='font-family:Symbol;mso-fareast-font-family:Symbol;mso-bidi-font-family:
Symbol'><span style='mso-list:Ignore'>•<span style='font:7.0pt "Times New Roman"'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
</span></span></span><![endif]>Les <i style='mso-bidi-font-style:normal'>Groupements</i>
correspondent aux périmètres de regroupement académique ou inter-académique actualisés
au 01.07.2020</p>

<p class=Blocavecpuce style='margin-left:18.0pt;text-align:justify;text-indent:
0cm;mso-list:none'>L’application PIA WEB est une application interne conçue par
le SIES et administrée par le Département des investissements d’avenir et des
diagnostics territoriaux - Service de la coordination des stratégies de
l’enseignement supérieur et de la recherche, Département des investissements
d’avenir et Diagnostics territoriaux (DGESIP-DGRI A1.1).</p>

<p class=Blocavecpuce style='margin-left:18.0pt;text-indent:0cm;mso-list:none'>Contact&nbsp;:
<a href="mailto:piaweb@recherche.gouv.fr"><i style='mso-bidi-font-style:normal'>piaweb@recherche.gouv.fr</i></a><i
style='mso-bidi-font-style:normal'> <o:p></o:p></i></p>
  
  </ul>
		

	</div>
</div>
	<!--==========================  Fin Bloc Contenu  =================================-->
	<jsp:include page="./Footer.jsp" flush="true">
		<jsp:param name="TitreMenuHaut" value="Accueil" />
	</jsp:include>	
</body>
</html>
