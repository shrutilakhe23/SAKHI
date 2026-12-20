<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Complaint Details | SAKHI</title>
    <link rel="stylesheet" href="/css/style.css">

    <style>
        .details-container {
            max-width: 800px;
            margin: 50px auto;
            padding: 30px;
            background: white;
            border-radius: 15px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.08);
        }

        .details-container h2 {
            color: #8b3a76;
        }

        .detail-row {
            padding: 15px 0;
            border-bottom: 1px solid #eee;
        }

        .detail-row strong {
            display: inline-block;
            width: 180px;
        }

        .back-link {
            display: inline-block;
            margin-top: 25px;
            color: #a64d91;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="details-container">

    <h2>Complaint Details</h2>

    <div class="detail-row">
        <strong>Reference Number:</strong>
        ${complaint.referenceNumber}
    </div>

    <div class="detail-row">
        <strong>Title:</strong>
        ${complaint.title}
    </div>

    <div class="detail-row">
        <strong>Category:</strong>
        ${complaint.category}
    </div>

    <div class="detail-row">
        <strong>Description:</strong>
        ${complaint.description}
    </div>

    <div class="detail-row">
        <strong>Current Status:</strong>
        ${complaint.status}
    </div>

    <div class="detail-row">
        <strong>Assigned To:</strong>
        ${empty complaint.assignedTo ? 'Not assigned' : complaint.assignedTo}
    </div>

    <div class="detail-row">
        <strong>Last Updated:</strong>
        ${complaint.updatedAt}
    </div>

    <a href="/user/complaints" class="back-link">
        ← Back to My Complaints
    </a>

</div>

</body>
</html>