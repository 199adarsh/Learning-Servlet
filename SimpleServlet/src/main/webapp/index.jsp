<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User Portal</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Inter, "Segoe UI", sans-serif;
}

body{
    background:#fafafa;
    color:#111827;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.card{
    width:420px;
    background:#fff;
    border:1px solid #e5e7eb;
    border-radius:14px;
    padding:40px;
}

h2{
    font-size:28px;
    font-weight:700;
    margin-bottom:8px;
}

.subtitle{
    color:#6b7280;
    margin-bottom:30px;
    font-size:15px;
}

.field{
    margin-bottom:18px;
}

label{
    display:block;
    font-size:14px;
    font-weight:500;
    margin-bottom:8px;
}

input{
    width:100%;
    padding:12px 14px;
    border:1px solid #d1d5db;
    border-radius:10px;
    font-size:15px;
    outline:none;
    transition:.2s;
    background:white;
}

input:focus{
    border-color:#111827;
}

button{
    width:100%;
    padding:13px;
    margin-top:10px;
    background:#111827;
    color:white;
    border:none;
    border-radius:10px;
    font-size:15px;
    font-weight:600;
    cursor:pointer;
    transition:.2s;
}

button:hover{
    background:#000;
}

.footer{
    margin-top:20px;
    text-align:center;
    font-size:13px;
    color:#6b7280;
}

</style>
</head>
<body>

<div class="card">

    <h2>User Portal</h2>
    <p class="subtitle">
        Enter your details to continue.
    </p>

    <form action="./login" method="post">

        <div class="field">
            <label>User ID</label>
            <input type="number" name="id" required>
        </div>

        <div class="field">
            <label>User Name</label>
            <input type="text" name="username" required>
        </div>

        <div class="field">
            <label>Email</label>
            <input type="email" name="email" required>
        </div>

        <div class="field">
            <label>Password</label>
            <input type="password" name="password" required>
        </div>

        <button type="submit">Continue</button>

    </form>

    <div class="footer">
        Servlet Practice
    </div>

</div>

</body>
</html>