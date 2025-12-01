<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Login y Registro</title>
</head>
<body>
<h1>Login y Registro</h1>

<div style="display:flex; gap:50px;">

    <div>
        <h2>Registro</h2>
        <form:form method="POST" action="/procesa/registro" modelAttribute="newUser">
            <div>
                <form:label path="nombreUsuario">Nombre de usuario:</form:label>
                <form:input path="nombreUsuario" />
                <form:errors path="nombreUsuario" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="correo">Correo:</form:label>
                <form:input path="correo" />
                <form:errors path="correo" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="nombre">Nombre:</form:label>
                <form:input path="nombre" />
                <form:errors path="nombre" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="apellido">Apellido:</form:label>
                <form:input path="apellido" />
                <form:errors path="apellido" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="fechaDeNacimiento">Fecha de nacimiento:</form:label>
                <form:input path="fechaDeNacimiento" type="date" />
                <form:errors path="fechaDeNacimiento" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="contrasena">Contraseña:</form:label>
                <form:password path="contrasena" />
                <form:errors path="contrasena" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="confirmacionContrasena">Confirmar contraseña:</form:label>
                <form:password path="confirmacionContrasena" />
                <form:errors path="confirmacionContrasena" cssStyle="color:red;"/>
            </div>

            <button type="submit">Registrarse</button>
        </form:form>
    </div>

    <div>
        <h2>Login</h2>
        <form:form method="POST" action="/procesa/login" modelAttribute="loginUser">
            <div>
                <form:label path="correo">Correo:</form:label>
                <form:input path="correo" />
                <form:errors path="correo" cssStyle="color:red;"/>
            </div>

            <div>
                <form:label path="contrasena">Contraseña:</form:label>
                <form:password path="contrasena" />
                <form:errors path="contrasena" cssStyle="color:red;"/>
            </div>

            <button type="submit">Ingresar</button>
        </form:form>
    </div>

</div>

</body>
</html>
