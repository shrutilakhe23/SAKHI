<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>NGO Registration | SAKHI</title>
    <link rel="stylesheet" href="/css/style.css">

    <style>
        .ngo-container {
            max-width: 650px;
            margin: 45px auto;
            padding: 30px;
            background: white;
            border-radius: 15px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.08);
        }

        .ngo-container h2 {
            color: #8b3a76;
        }

        .ngo-container label {
            display: block;
            margin: 15px 0 7px;
            font-weight: bold;
        }

        .ngo-container input,
        .ngo-container textarea {
            width: 100%;
            padding: 12px;
            box-sizing: border-box;
            border: 1px solid #ddd;
            border-radius: 7px;
        }

        .ngo-container textarea {
            min-height: 100px;
        }

        .ngo-container button {
            margin-top: 20px;
            padding: 12px 22px;
            background: #a64d91;
            color: white;
            border: none;
            border-radius: 7px;
            cursor: pointer;
        }

        .success-message {
            background: #e4f8eb;
            color: #176b36;
            padding: 12px;
            border-radius: 7px;
        }

        .error-message {
            background: #ffe8e8;
            color: #a02020;
            padding: 12px;
            border-radius: 7px;
        }
    </style>
</head>

<body>

<div class="ngo-container">

    <h2>Register Your NGO</h2>

    <p>Join SAKHI's support directory.</p>

    <c:if test="${not empty successMessage}">
        <div class="success-message">${successMessage}</div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="error-message">${errorMessage}</div>
    </c:if>

    <form action="/ngos/register" method="post">

        <input type="hidden"
               name="${_csrf.parameterName}"
               value="${_csrf.token}">

        <label>Organization Name</label>
        <input type="text" name="organizationName"
               maxlength="255" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Phone</label>
        <input type="tel" name="phone" required>

        <label>Address</label>
        <textarea name="address" maxlength="1000"></textarea>

        <label>Description</label>
        <textarea name="description" maxlength="2000"></textarea>

        <label>Website</label>
        <input type="url" name="website"
               placeholder="https://example.org">

        <button type="submit">Submit Registration</button>

    </form>

</div>

</body>
</html>