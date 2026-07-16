<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>

<title>Failed</title>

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
background:white;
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
margin-bottom:25px;
}

a{
display:block;
text-decoration:none;
background:#111827;
color:white;
padding:12px;
border-radius:10px;
}

a:hover{
background:black;
}

</style>

</head>
<body>

<div class="card">

<div class="icon">❌</div>

<h1>Operation Failed</h1>

<p>We could not complete your request. Please try again.</p>

<a href="Form.jsp">Try Again</a>

</div>

</body>
</html>