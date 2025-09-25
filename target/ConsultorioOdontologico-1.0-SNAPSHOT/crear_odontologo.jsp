
<%@page contentType="text/html" pageEncoding="UTF-8"%>    
<%@ include file="componentes/header.jsp"%>
<%@ include file="componentes/bodyprimero.jsp"%>

<h1>Crear Odontólogo</h1>

    <form class="user" action="SvOdontologo" method="POST">
        <div class="form-group col">
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="documento"
                    placeholder="Número Documento">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="nombre"
                    placeholder="Nombre">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="apellido"
                    placeholder="Apellido">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="telefono"
                    placeholder="Número telefono">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="direccion"
                    placeholder="Dirección">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="date" class="form-control form-control-user" id="fechaNac"
                    placeholder="Fecha Nacimiento">
            </div>
            <div class="col-sm-6 mb-3">
                <input type="text" class="form-control form-control-user" id="especialidad"
                    placeholder="Especialidad">
            </div>
            
            <!--<!-- Se debe agregar horarios y usuarios -->
            
        </div>
        <a href="" class="btn btn-primary btn-user btn-block col-sm-6 mb-3">
            Crear Registro
        </a>
    </form>

<%@ include file="componentes/bodyfinal.jsp"%>
