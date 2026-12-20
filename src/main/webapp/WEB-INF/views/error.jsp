
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SAKHI | Error</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="register-container">
    <div class="register-card">

        <h1>Something went wrong!</h1>

        <p>${error}</p>

        <a href="${pageContext.request.contextPath}/home">
            Return to Home
        </a>

    </div>
</div>

</body>
</html>
