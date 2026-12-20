
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SAKHI | Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="register-container">

    <div class="register-card">

        <h1>Welcome Back &#128075;</h1>

        <p>Login to your SAKHI account.</p>

        <c:if test="${param.registered != null}">
            <div class="success-message">
                Registration successful! Please login.
            </div>
        </c:if>

        <c:if test="${param.error != null}">
            <div class="error-message">
                Invalid email or password.
            </div>
        </c:if>

        <c:if test="${param.logout != null}">
            <div class="success-message">
                You have been logged out successfully.
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login"
              method="post">

            <!-- CSRF Token -->
            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">

            <label>Email Address</label>
            <input type="email"
                   name="username"
                   placeholder="Enter your email"
                   required>

            <label>Password</label>
            <input type="password"
                   name="password"
                   placeholder="Enter your password"
                   required>

            <button type="submit">Login</button>

        </form>

        <p class="login-link">
            Don't have an account?
            <a href="${pageContext.request.contextPath}/register">
                Register
            </a>
        </p>

    </div>

</div>

</body>
</html>
