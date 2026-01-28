<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Create Meeting</title>
</head>
<body>

<h2>Create Meeting</h2>

<form:form modelAttribute="meetingForm"
action="${pageContext.request.contextPath}/spring/meetings/new"
method="post">

    <label>Title:</label>
    <form:input path="title" />
    <form:errors path="title" cssClass="error" />

    <br><br>

    <label>Description:</label>
    <form:textarea path="description" />
    <form:errors path="description" cssClass="error" />

    <br><br>

    <label>Date:</label>
    <form:input path="meetingDate" type="date" />
    <form:errors path="meetingDate" cssClass="error" />

    <br><br>

    <label>Time:</label>
    <form:input path="meetingTime" type="time" />
    <form:errors path="meetingTime" cssClass="error" />

    <br><br>

    <button type="submit">Create</button>

</form:form>

<a href="${pageContext.request.contextPath}/spring/dashboard">
    Back to Dashboard
</a>

</body>
</html>
