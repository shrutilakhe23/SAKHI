<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Complaints | SAKHI</title>
    <link rel="stylesheet" href="/css/style.css">

    <style>
        .page-container {
            max-width: 1100px;
            margin: 50px auto;
            padding: 20px;
        }

        .complaint-card {
            background: white;
            padding: 22px;
            margin: 20px 0;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.07);
        }

        .reference {
            color: #8b3a76;
            font-weight: bold;
        }

        .status {
            display: inline-block;
            padding: 7px 13px;
            background: #fff0d5;
            color: #8a5a00;
            border-radius: 20px;
            font-size: 13px;
        }

        .view-link {
            color: #a64d91;
            font-weight: bold;
            text-decoration: none;
        }

        .success-message {
            padding: 15px;
            background: #e4f8eb;
            color: #176b36;
            border-radius: 8px;
        }
    </style>
</head>

<body>

<div class="page-container">

    <h2>My Complaints</h2>

    <c:if test="${not empty successMessage}">
        <div class="success-message">
            ${successMessage}

            <c:if test="${not empty referenceNumber}">
                <br>
                Your Reference Number:
                <strong>${referenceNumber}</strong>
            </c:if>
        </div>
    </c:if>

    <a href="/user/complaints/new" class="view-link">
        + Submit New Complaint
    </a>

    <c:choose>

        <c:when test="${empty complaints}">
            <div class="complaint-card">
                You have not submitted any complaints yet.
            </div>
        </c:when>

        <c:otherwise>

            <c:forEach var="complaint" items="${complaints}">

                <div class="complaint-card">

                    <h3>${complaint.title}</h3>

                    <p class="reference">
                        ${complaint.referenceNumber}
                    </p>

                    <p>
                        Category: ${complaint.category}
                    </p>

                    <p>
                        Status:
                        <span class="status">
                            ${complaint.status}
                        </span>
                    </p>

                    <p>
                        Submitted:
                        <fmt:formatDate value="${complaint.createdAt}"
                                        pattern="dd-MM-yyyy HH:mm"/>
                    </p>

                    <a class="view-link"
                       href="/user/complaints/${complaint.referenceNumber}">
                        View Details →
                    </a>

                </div>

            </c:forEach>

        </c:otherwise>

    </c:choose>

</div>

</body>
</html>