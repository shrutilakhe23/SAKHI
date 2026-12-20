<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SAKHI | Register</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="register-container">

    <div class="register-card">

        <h1>Join SAKHI 💜</h1>

        <p>Create your account and become part of a supportive community.</p>

        <c:if test="${not empty error}">
            <div class="error-message">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <!-- CSRF Token -->
            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">

            <label>Full Name</label>
            <input type="text"
                   name="fullName"
                   value="${userDto.fullName}"
                   placeholder="Enter your full name"
                   maxlength="100"
                   required>

            <label>Email Address</label>
            <input type="email"
                   name="email"
                   value="${userDto.email}"
                   placeholder="Enter your email"
                   required>

            <label>Password</label>
            <input type="password"
                   name="password"
                   placeholder="Minimum 8 characters"
                   minlength="8"
                   required>

            <label>Phone Number</label>
            <input type="tel"
                   name="phone"
                   placeholder="Enter your phone number"
                   maxlength="15">

            <button type="submit">Create Account</button>

        </form>

        <p class="login-link">
            Already have an account?
            <a href="${pageContext.request.contextPath}/login">Login</a>
        </p>

    </div>

</div>

</body>
</html>
