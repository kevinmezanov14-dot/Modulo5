<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Sistema</title>
        <!-- CSS personalizado -->
    <link rel="stylesheet" href="css/login.css">
</head>
<body>
    <div class="login-container">
        <h1>Sistema</h1>
        <h2>Login de Usuario</h2>
        
        <!-- Mensaje de error -->
        <% if (request.getAttribute("error") != null) { %>
            <div class="error-message">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <!-- Mensaje de logout exitoso -->
        <% if (request.getParameter("logout") != null && request.getParameter("logout").equals("success")) { %>
            <div class="success-message">
                Has cerrado sesión correctamente
            </div>
        <% } %>
        
        <form method="post" action="<%= request.getContextPath() %>/login">
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" required 
                       placeholder="tu@email.com"
                       value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>">
            </div>
            
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required 
                       placeholder="Tu contraseña">
            </div>
            
            <button type="submit">Iniciar Sesión</button>
        </form>
        
        <div class="register-link">
            ¿No tienes cuenta? <a href="<%= request.getContextPath() %>/Registrar">Regístrate aquí</a>
        </div>
    </div>
</body>
</html>
