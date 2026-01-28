<!DOCTYPE html>
<html lang="en">
<head>
    <title>Edit Meeting</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/meetingForm.css">
</head>
<body>
    <h2>Edit Meeting</h2>
    <form action="${pageContext.request.contextPath}/spring/meetings/edit" method="post">
        MeetingID:
        <input type="text" name="meetingId" value="${meeting.id}" readonly/><br><br>

        Title:
        <input type="text" name="title" value="${meeting.title}" /><br><br>

        Description:
        <textarea name="description">${meeting.description}</textarea><br><br>

        Date:
        <input type="date" name="meetingDate" value="${meeting.meetingDate}" /><br><br>

        Time:
        <input type="time" name="meetingTime" value="${meeting.meetingTime}" /><br><br>

        <button type="submit">Update</button>
    </form>
    <a href="${pageContext.request.contextPath}/spring/dashboard">Cancel</a>
</body>
</html>