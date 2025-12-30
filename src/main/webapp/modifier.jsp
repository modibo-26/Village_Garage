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
		
		<label for"etat">Etat</label>
		<input type="text" name="etat" value="${param.etat}">
		
	
        <input type="hidden" name="action" value="modifier">
        <input type="hidden" name="immatriculationM" value="${param.immatriculation}">
        <button type="submit">Modifier</button>
    </form>
</body>

</html>