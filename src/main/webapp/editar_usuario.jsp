
<%@page import="logica.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>    
<%@ include file="componentes/header.jsp"%>
<%@ include file="componentes/bodyprimero.jsp"%>

<h1>Editar Usuarios</h1>

<% Usuario usua= (Usuario)request.getSession().getAttribute("usuaEditar"); %>

    <form class="user" action="SvEditarUsuarios" method="POST">
        <div class="form-group col">
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="nomUsuario" name="nomUsuario"
                       placeholder="Nombre Usuario" value="<%= usua.getNombreUsuario()%>">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="password" class="form-control form-control-user" id="contrasenia" name="contrasenia"
                    placeholder="Contraseña" value="<%= usua.getContrasenia()%>" >
            </div>
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="rol" name="rol"
                    placeholder="Rol" value="<%= usua.getRol()%>" >
            </div>
            
        </div>
        <button class="btn btn-primary btn-user btn-block col-sm-6 mb-3" type="submit">
            Modificar Registro
        </button>
    </form>

<%@ include file="componentes/bodyfinal.jsp"%>