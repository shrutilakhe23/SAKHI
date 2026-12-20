<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>NGO Details | SAKHI</title>
    <link rel="stylesheet" href="/css/style.css">
</head>

<body>

<div style="max-width:750px;margin:50px auto;padding:30px;
            background:white;border-radius:15px;">

    <h2 style="color:#8b3a76;">
        ${ngo.organizationName}
    </h2>

    <p>${ngo.description}</p>

    <hr>

    <p><strong>Email:</strong> ${ngo.email}</p>

    <p><strong>Phone:</strong> ${ngo.phone}</p>

    <p><strong>Address:</strong> ${ngo.address}</p>

    <p>
        <strong>Website:</strong>
        <a href="${ngo.website}" target="_blank" rel="noopener noreferrer">
            ${ngo.website}
        </a>
    </p>

    <a href="/ngos">← Back to NGO Directory</a>

</div>

</body>
</html>