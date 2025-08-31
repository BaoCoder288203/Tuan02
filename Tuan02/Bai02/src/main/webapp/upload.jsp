<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Upload Multiple Files</title>
</head>
<body>
<h1>Upload Multiple Files</h1>
<form action="upload-servlet" method="post" enctype="multipart/form-data">
    <label for="file1">File 1:</label>
    <input type="file" name="file1" id="file1"><br><br>
    <label for="file2">File 2:</label>
    <input type="file" name="file2" id="file2"><br><br>
    <label for="file3">File 3:</label>
    <input type="file" name="file3" id="file3"><br><br>
    <button type="submit">Upload</button>
    <button type="reset">Reset</button>
</form>
</body>
</html>