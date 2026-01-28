<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <title>Dashboard</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/dashboard.css">
</head>

<body>

    <h2>Welcome to the Dashboard, ${username}</h2>

    <c:if test="${not empty message}">
        <p id="flashMessage" class="flash-success">
            ${message}
        </p>
    </c:if>

    <h3>Your Meetings:</h3>

    <c:if test="${empty meetings}">
        <p>No meetings scheduled.</p>
    </c:if>

    <c:if test="${not empty meetings}">
        <table border="1">
            <tr>
                <th>MeetingID</th>
                <th>Title</th>
                <th>Description</th>
                <th>Date</th>
                <th>Time</th>
            </tr>
            <c:forEach var="meeting" items="${meetings}">
                <tr>
                    <td>${meeting.id}</td>
                    <td>${meeting.title}</td>
                    <td>${meeting.description}</td>
                    <td>${meeting.meetingDate}</td>
                    <td>${meeting.meetingTime}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/spring/meetings/delete?meetingId=${meeting.id}"
                        onClick="return confirm('Are you sure you want to delete this meeting?');"
                        >Delete</a>
                    </td>
                    <td>
                        <a href="${pageContext.request.contextPath}/spring/meetings/edit?meetingId=${meeting.id}"
                        >Edit</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

    <form action="${pageContext.request.contextPath}/spring/logout" method="post">
        <button type="submit" value="Logout">Logout</button>
    </form>

    <a href="${pageContext.request.contextPath}/spring/meetings/new">
        + Schedule Meeting
    </a>

    <div style="margin-top: 20px;">
        <c:if test="${currentPage > 1}">
            <a href="${pageContext.request.contextPath}/spring/dashboard?page=${currentPage - 1}">
                Previous
            </a>
        </c:if>

        &nbsp;
        <span>Page-${currentPage}</span>

        &nbsp;
        <span>${totalMeetings}</span>

        &nbsp;

        <a href="${pageContext.request.contextPath}/spring/dashboard?page=${currentPage + 1}">
            Next
        </a>

    </div>

    <script src="${pageContext.request.contextPath}/js/dashboard.js"></script>

</body>
</html>