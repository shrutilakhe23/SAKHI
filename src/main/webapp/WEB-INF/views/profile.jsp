<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Profile | SAKHI</title>

    <link rel="stylesheet" href="/css/style.css">

    <style>
        body {
            background: #faf6fa;
            font-family: Arial, sans-serif;
        }

        .profile-container {
            max-width: 750px;
            margin: 40px auto;
            padding: 25px;
        }

        .profile-card {
            background: white;
            padding: 30px;
            margin-bottom: 25px;
            border-radius: 14px;
            box-shadow: 0 4px 18px rgba(0,0,0,0.07);
        }

        h2, h3 {
            color: #8b3a76;
        }

        label {
            display: block;
            margin: 15px 0 7px;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 7px;
            box-sizing: border-box;
        }

        input:disabled {
            background: #f2f2f2;
        }

        button {
            margin-top: 20px;
            padding: 12px 22px;
            background: #a64d91;
            color: white;
            border: none;
            border-radius: 7px;
            cursor: pointer;
        }

        .success-message {
            padding: 12px;
            background: #e4f8eb;
            color: #176b36;
            border-radius: 7px;
        }

        .error-message {
            padding: 12px;
            background: #ffe8e8;
            color: #a02020;
            border-radius: 7px;
        }
    </style>
</head>

<body>

<div class="profile-container">

    <h2>My Profile 👤</h2>

    <c:if test="${not empty successMessage}">
        <div class="success-message">
            ${successMessage}
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="error-message">
            ${errorMessage}
        </div>
    </c:if>

    <!-- Profile Details -->

    <div class="profile-card">

        <h3>Personal Information</h3>

        <form action="/user/profile/update" method="post">

            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">

            <label>Full Name</label>

            <input type="text"
                   name="fullName"
                   value="<c:out value='${user.fullName}'/>"
                   maxlength="150"
                   required>

            <label>Email</label>

            <input type="email"
                   value="<c:out value='${user.email}'/>"
                   disabled>

            <label>Phone Number</label>

            <input type="tel"
                   name="phone"
                   value="<c:out value='${user.phone}'/>"
                   maxlength="20"
                   required>

            <button type="submit">
                Update Profile
            </button>

        </form>

    </div>

    <!-- Change Password -->

    <div class="profile-card">

        <h3>Change Password 🔐</h3>

        <form action="/user/profile/change-password"
              method="post">

            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">

            <label>Current Password</label>

            <input type="password"
                   name="currentPassword"
                   required>

            <label>New Password</label>

            <input type="password"
                   name="newPassword"
                   minlength="8"
                   required>

            <label>Confirm New Password</label>

            <input type="password"
                   name="confirmPassword"
                   minlength="8"
                   required>

            <button type="submit">
                Change Password
            </button>

        </form>

    </div>

</div>

</body>
</html>