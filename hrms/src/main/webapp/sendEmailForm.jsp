<!DOCTYPE html>
<html>
<head>
    <title>Send Email</title>
</head>
<body>
    <h2>Send an Email</h2>
    <form action="sendEmail" method="post">
        <label for="to">To:</label>
        <input type="email" name="to" required><br><br>

        <label for="subject">Subject:</label>
        <input type="text" name="subject" required><br><br>

        <label for="message">Message:</label><br>
        <textarea name="message" rows="5" cols="40" required></textarea><br><br>

        <input type="submit" value="Send Email">
    </form>
</body>
</html>
