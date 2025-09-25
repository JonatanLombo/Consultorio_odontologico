
<%@page import="logica.Odontologo"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>    
<%@ include file="componentes/header.jsp"%>
<%@ include file="componentes/bodyprimero.jsp"%>

 <!-- Begin Page Content -->
    <div class="container-fluid">

        <!-- Page Heading -->
        <h1 class="h3 mb-2 text-gray-800">Ver Odontólogos</h1>
        <p class="mb-4">A continuación se visualiza la lista completa de los odontólogos registrados</p>

        <!-- DataTales Example -->
        <div class="card shadow mb-4">
            <div class="card-header py-3">
                <h6 class="m-0 font-weight-bold text-primary">Odontólogo</h6>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                        <thead>
                            <tr>
                                <th>Id</th>
                                <th>Número Documento</th>
                                <th>Nombre</th>
                                <th>Apellido</th>
                                <th>Celular</th>
                                <th>Dirección</th>
                                <th>Fecha Nacimiento</th>
                                <th>Especialidad</th>
                                <th style="width: 210px">Acción</th>
                            </tr>
                        </thead>
                        <% List<Odontologo> listaOdonto =(List)request.getSession().getAttribute("listaOdonto"); %>
                        <tbody>
                            <% for(Odontologo odonto: listaOdonto) {%>
                            <tr>
                                <td><%=odonto.getId()%></td>
                                <td><%=odonto.getDocumento()%></td>
                                <td><%=odonto.getNombre()%></td>
                                <td><%=odonto.getApellido()%></td>
                                <td><%=odonto.getTelefono()%></td>
                                <td><%=odonto.getDireccion()%></td>
                                <td><%=odonto.getFecha_nac()%></td>
                                <td><%=odonto.getEspecialidad()%></td>
                                <td style="display: flex; width: 230px;">
                                    <form name="eliminar" action="SvEliminarUsuarios" method="POST">
                                        <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;"> 
                                            <i class="fas fa-trash-alt"></i>Eliminar
                                        </button>
                                        <input type="hidden" name="id" value="<%= odonto.getId()%>">
                                    </form>
                                    <form name="editar" action="SvEditarUsuarios" method="GET">
                                        <button type="submit" class="btn btn-primary btn-user btn-block" style=" margin-left: 5px;"> 
                                            <i class="fas fa-pencil-alt"></i>Editar
                                        </button>
                                        <input type="hidden" name="id" value="<%= odonto.getId()%>">
                                    </form> 
                                </td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

   


<%@ include file="componentes/bodyfinal.jsp"%>
