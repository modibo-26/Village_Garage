<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Supprimer</title>
</head>

<body>

	
	<h1>Modifier une voiture</h1>
	
	<form method="post" action="${pageContext.request.contextPath}/">
		<label for"name">Immatriculation</label>
		<input type="text" name="immatriculation" value="${param.immatriculation}">
		
		<label for"marque">Marque</label>
		<input type="text" name="marque" value="${param.marque}">
		
		<label for"modele">Modele</label>
		<input type="text" name="modele" value="${param.modele}">
		
		<select name="etat">
	        <option value="prisEnCharge" ${param.etat == 'prisEnCharge' ? 'selected' : ''}>Pris en charge</option>
	        <option value="enCours" ${param.etat == 'enCours' ? 'selected' : ''}>En cours</option>
	        <option value="termine" ${param.etat == 'termine' ? 'selected' : ''}>Terminé</option>
	    </select>
		
	
        <input type="hidden" name="action" value="modifier">
        <input type="hidden" name="immatriculationM" value="${param.immatriculation}">
        <button type="submit">Modifier</button>
    </form>
</body>

</html>