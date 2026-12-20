<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>NGO Support Directory | SAKHI</title>
    <link rel="stylesheet" href="/css/style.css">

    <style>
        .directory-container {
            max-width: 1100px;
            margin: 45px auto;
            padding: 20px;
        }

        .ngo-card {
            background: white;
            padding: 25px;
            margin: 18px 0;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.07);
        }

        .ngo-card h3 {
            color: #8b3a76;
        }

        .ngo-link {
            color: #a64d91;
            text-decoration: none;
            font-weight: bold;
        }
    </style>
</head>

<body>

<div class="directory-container">

    <h2>Women's Support Organizations</h2>

    <p>Find organizations listed in the SAKHI support directory.</p>

    <a href="/ngos/register" class="ngo-link">
        Register Your NGO
    </a>

    <c:choose>

        <c:when test="${empty ngos}">
            <div class="ngo-card">
                No approved NGOs are currently listed.
            </div>
        </c:when>

        <c:otherwise>

            <c:forEach var="ngo" items="${ngos}">

                <div class="ngo-card">

                    <h3>${ngo.organizationName}</h3>

                    <p>${ngo.description}</p>

                    <p>
                        <strong>Address:</strong>
                        ${ngo.address}
                    </p>

                    <p>
                        <strong>Phone:</strong>
                        ${ngo.phone}
                    </p>

                    <a class="ngo-link"
                       href="/ngos/${ngo.id}">
                        View Organization →
                    </a>

                </div>

            </c:forEach>

        </c:otherwise>

    </c:choose>

</div>

</body>
</html>