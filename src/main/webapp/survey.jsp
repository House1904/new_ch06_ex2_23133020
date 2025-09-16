<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
	<div class="form-card">
		<h1>Thanks for taking our survey!</h1>
		<p class="lead">Here is the information that you entered:</p>
		
		<div class="form-grid">
			<label>First Name:</label>
			<span>${user.firstName}</span>
			<label>Last Name:</label>
			<span>${user.lastName}</span>
			<label>Email:</label>
			<span>${user.email}</span>
			<label>Heard From:</label>
			<span>${user.heardFrom}</span>
			<label>Updates:</label>
			<span>${user.wantsUpdates}</span>
			
			<c:if test="${user.wantsUpdates == 'Yes'}">
				<label>Contact Via:</label>
			    <span>${user.contactVia}<span>
			</c:if> 
			
		</div>
		
		<div class="actions">
			<form action="survey" method="get"> 
			    <input type="hidden" name="action" value="join">
			    <input type="submit" value="Return Initial Survey">
			</form>
		</div>
	</div>
</body>
</html>