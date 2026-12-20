<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Notifications | SAKHI</title>

    <link rel="stylesheet" href="/css/style.css">

    <style>
        body {
            background: #faf6fa;
            font-family: Arial, sans-serif;
        }

        .notification-container {
            max-width: 900px;
            margin: 45px auto;
            padding: 25px;
        }

        .notification-card {
            background: white;
            padding: 22px;
            margin: 18px 0;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.06);
            border-left: 5px solid #d5b5ce;
        }

        .unread {
            background: #fff5fc;
            border-left-color: #a64d91;
        }

        .notification-message {
            color: #444;
            margin-bottom: 12px;
        }

        .notification-date {
            color: #888;
            font-size: 13px;
        }

        .read-button,
        .read-all-button {
            padding: 9px 16px;
            background: #a64d91;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }

        .read-all-button {
            margin: 15px 0;
        }

        .success-message {
            padding: 12px;
            background: #e4f8eb;
            color: #176b36;
            border-radius: 7px;
        }

        .unread-label {
            color: #a64d91;
            font-size: 12px;
            font-weight: bold;
        }

        .empty-message {
            padding: 25px;
            background: white;
            border-radius: 10px;
            color: #777;
        }
    </style>
</head>

<body>

<div class="notification-container">

    <h2>My Notifications 🔔</h2>

    <p>
        Unread Notifications:
        <strong>${unreadCount}</strong>
    </p>

    <c:if test="${not empty successMessage}">
        <div class="success-message">
            ${successMessage}
        </div>
    </c:if>

    <c:if test="${unreadCount gt 0}">

        <form action="/user/notifications/read-all"
              method="post">

            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">

            <button type="submit" class="read-all-button">
                Mark All as Read
            </button>

        </form>

    </c:if>

    <c:choose>

        <c:when test="${empty notifications}">

            <div class="empty-message">
                You don't have any notifications yet.
            </div>

        </c:when>

        <c:otherwise>

            <c:forEach var="notification"
                       items="${notifications}">

                <div class="notification-card
                    ${!notification.readStatus ? 'unread' : ''}">

                    <c:if test="${!notification.readStatus}">
                        <span class="unread-label">NEW</span>
                    </c:if>

                    <p class="notification-message">
                        ${notification.message}
                    </p>

                    <p class="notification-date">
                        ${notification.createdAt}
                    </p>

                    <c:if test="${!notification.readStatus}">

                        <form
                            action="/user/notifications/${notification.id}/read"
                            method="post">

                            <input type="hidden"
                                   name="${_csrf.parameterName}"
                                   value="${_csrf.token}">

                            <button type="submit" class="read-button">
                                Mark as Read
                            </button>

                        </form>

                    </c:if>

                </div>

            </c:forEach>

        </c:otherwise>

    </c:choose>

</div>

</body>
</html>