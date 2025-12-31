<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Accueil</title>
</head>

<body>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>


	<h1>Liste des voitures</h1>
	

	<table border="1">
		<c:forEach items="${voitures}" var="voiture">
			<tr>      
		       <td>${voiture.immatriculation}</td>
		       <td>${voiture.marque}</td>
		       <td>${voiture.modele}</td>
		       <td>${voiture.etat.toString()}</td>
		       <td>
		       		<a href="${pageContext.request.contextPath}/modifier.jsp?immatriculation=${voiture.immatriculation}&marque=${voiture.marque}&modele=${voiture.modele}&etat=${voiture.etat}">
		       		
		       			<button>Modifier</button>
		       		</a>
		       </td>
		       <td>
		       		<a href="${pageContext.request.contextPath}/confirmer_suppression.jsp?immatriculation=${voiture.immatriculation}">
		       		
		       		
		       		
		       			<button>Supprimer</button>
		       			
		       		</a>
		       </td>
		    </tr>
		</c:forEach>
	</table>
	
	<a href="${pageContext.request.contextPath}/ajouter.jsp">
		<Button>Ajouter une voiture</Button>
	</a>
	
</body>

</html>