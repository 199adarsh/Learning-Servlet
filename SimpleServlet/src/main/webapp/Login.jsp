<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Logged In</title>

    <style>

        *{
            margin:0;
            padding:0;
            box-sizing:border-box;
            font-family:Inter,"Segoe UI",sans-serif;
        }

        body{
            background:#fafafa;
            display:flex;
            justify-content:center;
            align-items:center;
            height:100vh;
        }

        .card{
            width:430px;
            background:#fff;
            border:1px solid #e5e7eb;
            border-radius:14px;
            padding:40px;
            text-align:center;
        }

        .icon{
            font-size:50px;
            margin-bottom:20px;
        }

        h1{
            font-size:28px;
            margin-bottom:10px;
        }

        p{
            color:#6b7280;
            margin-bottom:10px;
        }

        .details{
            margin:25px 0;
            text-align:left;
            line-height:2;
        }

        a{
            display:block;
            text-decoration:none;
            background:#111827;
            color:white;
            padding:12px;
            border-radius:10px;
            margin-top:20px;
        }

        a:hover{
            background:black;
        }

    </style>

</head>
<body>

<div class="card">

    <div class="icon">👋</div>

    <h1>Welcome Back</h1>

    <p>User already exists.</p>

    <div class="details">
        <strong>ID:</strong> <%= session.getAttribute("id") %><br>
        <strong>Name:</strong> <%= session.getAttribute("username") %><br>
        <strong>Email:</strong> <%= session.getAttribute("email") %>
    </div>

    <a href="index.jsp">Back</a>

</div>

</body>
</html>