<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Accueil</title>
</head>

<body>

	<h1>Ajouter une voiture</h1>

	<form method="post" action="${pageContext.request.contextPath}/">
		<label for"name">Immatriculation</label>
		<input type="text" name="immatriculation">
		
		<label for"marque">Marque</label>
		<input type="text" name="marque">
		
		<label for"modele">Modele</label>
		<input type="text" name="modele">
		
		<select name="etat">
	        <option value="prisEnCharge">Pris en charge</option>
	        <option value="enCours">En cours</option>
	        <option value="termine">Terminé</option>
	    </select>
		
        <input type="hidden" name="action" value="ajouter">
        <button type="submit">Ajouter</button>
    </form>
	
</body>

</html>