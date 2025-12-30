<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Supprimer</title>
</head>

<body>

	
	<p>Voulez vous vraiment supprimer la voiture ayant l'immatriculation : ${ immatriculation }</p>
	
	<form method="post" action="${pageContext.request.contextPath}/">
        <input type="hidden" name="action" value="supprimer">
        <input type="hidden" name="immatriculation" value="${param.immatriculation}">
        <button type="submit">Supprimer</button>
    </form>
</body>

</html>