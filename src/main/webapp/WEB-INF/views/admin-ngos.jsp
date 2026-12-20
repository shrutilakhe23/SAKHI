<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>NGO Approval | SAKHI Admin</title>
    <link rel="stylesheet" href="/css/style.css">

    <style>
        .admin-container {
            max-width: 1100px;
            margin: 40px auto;
            padding: 20px;
        }

        .ngo-card {
            background: white;
            padding: 25px;
            margin: 20px 0;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.07);
        }

        .ngo-card h3 {
            color: #8b3a76;
        }

        .admin-button {
            padding: 10px 18px;
            border: none;
            border-radius: 6px;
            color: white;
            cursor: pointer;
        }

        .approve {
            background: #23864b;
        }

        .reject {
            background: #c33b48;
        }

        .success-message {
            background: #e4f8eb;
            color: #176b36;
            padding: 12px;
            border-radius: 7px;
        }
    </style>
</head>

<body>

<div class="admin-container">

    <h2>NGO Approval Dashboard</h2>

    <c:if test="${not empty successMessage}">
        <div class="success-message">${successMessage}</div>
    </c:if>

    <c:choose>

        <c:when test="${empty ngos}">
            <p>No pending NGO applications.</p>
        </c:when>

        <c:otherwise>

            <c:forEach var="ngo" items="${ngos}">

                <div class="ngo-card">

                    <h3>${ngo.organizationName}</h3>

                    <p><strong>Email:</strong> ${ngo.email}</p>

                    <p><strong>Phone:</strong> ${ngo.phone}</p>

                    <p><strong>Address:</strong> ${ngo.address}</p>

                    <p><strong>Description:</strong>
                        ${ngo.description}
                    </p>

                    <!-- Approve -->
                    <form action="/admin/ngos/${ngo.id}/approve"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="${_csrf.parameterName}"
                               value="${_csrf.token}">

                        <button class="admin-button approve"
                                type="submit">
                            Approve
                        </button>
                    </form>

                    <!-- Reject -->
                    <form action="/admin/ngos/${ngo.id}/reject"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="${_csrf.parameterName}"
                               value="${_csrf.token}">

                        <button class="admin-button reject"
                                type="submit">
                            Reject
                        </button>
                    </form>

                </div>

            </c:forEach>

        </c:otherwise>

    </c:choose>

</div>

</body>
</html>