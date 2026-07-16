<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<html>
<head>
<meta charset="UTF-8">
<title>Login Form</title>
</head>
<body>

    <h2>Login Form</h2>

    <form action="./LoginServlet" method="post">

        <table>
            <tr>
                <td>ID</td>
                <td><input type="number" name="id" required></td>
            </tr>

            <tr>
                <td>Username</td>
                <td><input type="text" name="username" required></td>
            </tr>
            
            <tr>
                <td>Email</td>
                <td><input type="email" name="email" required></td>
            </tr>
            <tr>
                <td>Password</td>
                <td><input type="password" name="password" required></td>
            </tr>

            <tr>
                <td colspan="2"><input type="submit" value="Login">
                <input type="reset" value="Clear"></td>
            </tr>
        </table>

    </form>

</body>
</html>