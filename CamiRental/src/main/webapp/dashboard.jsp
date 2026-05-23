<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Admin - Flor del Mundo S.A.C.</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .bg-flormundo { background-color: #1A365D; }
        .text-flormundo { color: #1A365D; }
        .sidebar { min-height: 100vh; }
    </style>
</head>
<body class="bg-light">

    <nav class="navbar navbar-dark bg-flormundo shadow-sm">
        <div class="container-fluid">
            <a class="navbar-brand fw-bold" href="#">⚙️ Flor del Mundo S.A.C. | Sistema Transaccional</a>
            <div class="d-flex text-white align-items-center">
                <span class="me-3 fw-bold">👤 Bienvenido, <c:out value="${not empty usuarioLogueado ? usuarioLogueado.nombreCompleto : 'Administrador'}" /></span>
                <button class="btn btn-success btn-sm me-3 fw-bold" data-bs-toggle="modal" data-bs-target="#modalNuevoUsuario">+ Generar Acceso</button>
                <a href="ControladorLogin?accion=salir" class="btn btn-outline-light btn-sm">Cerrar Sesión</a>
            </div>
        </div>
    </nav>

    <div class="container-fluid">
        <div class="row">
            <div class="col-md-2 bg-white sidebar shadow-sm p-3">
                <h6 class="text-muted fw-bold mb-3">GESTIÓN OPERATIVA</h6>
                <div class="list-group list-group-flush">
                    <a href="#" class="list-group-item list-group-item-action active bg-flormundo border-0">📊 Panel General</a>
                    <a href="#" class="list-group-item list-group-item-action">📝 Registrar Servicio</a>
                    <a href="#" class="list-group-item list-group-item-action">🛻 Flota y Kilometraje</a>
                </div>
            </div>

            <div class="col-md-10 p-4">
                <h3 class="fw-bold text-flormundo mb-4">Gestión de Solicitudes</h3>

                <div class="card shadow-sm border-0">
                    <div class="card-header bg-white fw-bold">
                        Registro Histórico de Viajes
                    </div>
                    <div class="card-body">
                        <table class="table table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>ID</th>
                                    <th>Ruta</th>
                                    <th>Fecha</th>
                                    <th>Total ($)</th>
                                    <th>Estado</th>
                                    <th>Acción (Update / Delete)</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty viajes}">
                                        <c:forEach var="s" items="${viajes}">
                                            <tr>
                                                <td class="fw-bold text-muted">#00${s.idServicio}</td>
                                                <td>${s.origen} ➡️ ${s.destino}</td>
                                                <td>${s.fechaInicio}</td>
                                                <td class="fw-bold text-success">${s.precioTotalUsd}</td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${s.estado == 'CREADO'}"><span class="badge bg-secondary">CREADO</span></c:when>
                                                        <c:when test="${s.estado == 'EN CURSO'}"><span class="badge bg-primary">EN CURSO</span></c:when>
                                                        <c:when test="${s.estado == 'MODIFICADO'}"><span class="badge bg-warning text-dark">MODIFICADO</span></c:when>
                                                        <c:when test="${s.estado == 'CANCELADO'}"><span class="badge bg-danger">CANCELADO</span></c:when>
                                                        <c:otherwise><span class="badge bg-dark">${s.estado}</span></c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td>
                                                    <button class="btn btn-sm btn-warning fw-bold" 
                                                            data-bs-toggle="modal" 
                                                            data-bs-target="#modalEditar"
                                                            onclick="cargarDatosModal('${s.idServicio}', '${s.origen}', '${s.destino}', '${s.fechaInicio}', '${s.estado}')">
                                                        ✏️ Editar
                                                    </button>
                                                    
                                                    <form action="ControladorDashboard" method="POST" class="d-inline" onsubmit="return confirm('¿Seguro que deseas ELIMINAR esta solicitud permanentemente?');">
                                                        <input type="hidden" name="accion" value="eliminar">
                                                        <input type="hidden" name="idServicio" value="${s.idServicio}">
                                                        <button type="submit" class="btn btn-sm btn-danger fw-bold">🗑️ Borrar</button>
                                                    </form>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="6" class="text-center text-muted py-4">No hay viajes registrados en la base de datos.</td>
                                        </tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>

                <div class="card shadow-sm border-0 mt-4">
                    <div class="card-header bg-white fw-bold text-flormundo">
                        👥 Empresas con Acceso al Sistema
                    </div>
                    <div class="card-body">
                        <table class="table table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>ID Cuenta</th>
                                    <th>Nombre de la Empresa</th>
                                    <th>Correo de Contacto</th>
                                    <th>Rol asignado</th>
                                    <th class="text-center">Acceso</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty usuariosClientes}">
                                        <c:forEach var="u" items="${usuariosClientes}">
                                            <tr>
                                                <td class="text-muted fw-bold">#USR-0${u.idUsuario}</td>
                                                <td class="fw-bold text-dark">${u.nombreCompleto}</td>
                                                <td>${u.correo}</td>
                                                <td><span class="badge bg-info text-dark">${u.rol}</span></td>
                                                <td class="text-center">
                                                    <form action="ControladorUsuario" method="POST" class="d-inline" onsubmit="return confirm('¿Estás seguro de que deseas ELIMINAR el acceso de esta empresa? Esta acción es irreversible y quedará registrada en auditoría.');">
                                                        <input type="hidden" name="accion" value="eliminarUsuario">
                                                        <input type="hidden" name="idUsuario" value="${u.idUsuario}">
                                                        <input type="hidden" name="nombreEmpresa" value="${u.nombreCompleto}">
                                                        <button type="submit" class="btn btn-sm btn-outline-danger fw-bold">❌ Revocar</button>
                                                    </form>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="5" class="text-center text-muted py-4">No hay empresas registradas en el sistema operativo.</td>
                                        </tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>

                <div class="card shadow-sm border-0 mt-4 border-danger">
                    <div class="card-header bg-danger text-white fw-bold">
                        🛡️ Auditoría del Sistema: Registro Global de Cambios
                    </div>
                    <div class="card-body">
                        <table class="table table-sm table-hover align-middle" style="font-size: 0.9rem;">
                            <thead class="table-light">
                                <tr>
                                    <th>Fecha y Hora</th>
                                    <th>ID Viaje</th>
                                    <th>Acción</th>
                                    <th>Detalle del Cambio</th>
                                    <th>Realizado Por</th>
                                    <th>Rol</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty historialGlobal}">
                                        <c:forEach var="h" items="${historialGlobal}">
                                            <tr>
                                                <td class="text-muted">${h.fechaRegistro}</td>
                                                <td class="fw-bold">#00${h.idServicio}</td>
                                                <td>
                                                    <span class="badge ${h.tipoAccion == 'ELIMINACIÓN' || h.tipoAccion == 'ELIMINAR USUARIO' ? 'bg-danger' : 'bg-warning text-dark'}">
                                                        ${h.tipoAccion}
                                                    </span>
                                                </td>
                                                <td>${h.detalleCambio}</td>
                                                <td class="fw-bold">${h.autorCambio}</td>
                                                <td><span class="badge bg-secondary">${h.rolAutor}</span></td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr><td colspan="6" class="text-center text-muted">No se han registrado modificaciones en el sistema.</td></tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>

            </div>
        </div>
    </div>

    <div class="modal fade" id="modalEditar" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content border-warning">
                <div class="modal-header bg-warning text-dark fw-bold">
                    <h5 class="modal-title">✏️ Modificar Solicitud de Viaje</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <form action="ControladorDashboard" method="POST">
                        <input type="hidden" name="accion" value="actualizar">
                        <input type="hidden" name="idServicio" id="editIdServicio">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Origen</label>
                            <select name="origen" id="editOrigen" class="form-select">
                                <option value="Arequipa">Arequipa</option>
                                <option value="Caylloma">Caylloma</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Destino</label>
                            <select name="destino" id="editDestino" class="form-select">
                                <option value="Arequipa">Arequipa</option>
                                <option value="Caylloma">Caylloma</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Fecha de Salida</label>
                            <input type="date" name="fechaInicio" id="editFecha" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Estado del Viaje</label>
                            <select name="estado" id="editEstado" class="form-select border-primary fw-bold">
                                <option value="CREADO">CREADO</option>
                                <option value="EN CURSO">EN CURSO</option>
                                <option value="MODIFICADO">MODIFICADO</option>
                                <option value="CANCELADO">CANCELADO</option>
                            </select>
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-warning fw-bold text-dark">Guardar Cambios</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <div class="modal fade" id="modalNuevoUsuario" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header bg-flormundo text-white">
                    <h5 class="modal-title">Generar Acceso Corporativo</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <form action="ControladorUsuario" method="POST" id="formCrearUsuario">
                        <input type="hidden" name="accion" value="crearCliente">
                        <input type="hidden" name="rol" value="CLIENTE_FRECUENTE">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Nombre de la Empresa</label>
                            <input type="text" name="nombreCompleto" class="form-control" placeholder="Ej: Minera Cerro Verde" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Correo Corporativo</label>
                            <input type="email" name="correo" class="form-control" placeholder="logistica@empresa.com" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Contraseña Segura</label>
                            <input type="password" id="passSegura" name="clave" class="form-control" required>
                            <div class="form-text" id="mensajePass">
                                Debe tener mín. 8 caracteres, 1 mayúscula y 1 carácter especial (!@#$%^&*).
                            </div>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary bg-flormundo">Crear Cuenta de Cliente</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        function cargarDatosModal(id, origen, destino, fecha, estado) {
            document.getElementById('editIdServicio').value = id;
            document.getElementById('editOrigen').value = origen;
            document.getElementById('editDestino').value = destino;
            document.getElementById('editFecha').value = fecha;
            document.getElementById('editEstado').value = estado;
        }

        document.getElementById('formCrearUsuario').addEventListener('submit', function(e) {
            const pass = document.getElementById('passSegura').value;
            const regex = /^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$/;
            
            if(!regex.test(pass)) {
                e.preventDefault(); 
                document.getElementById('passSegura').classList.add('is-invalid');
                document.getElementById('mensajePass').classList.add('text-danger');
                document.getElementById('mensajePass').innerText = "❌ La contraseña debe tener mínimo 8 caracteres, 1 mayúscula y 1 símbolo (ej. - _ . ! ?).";
            }
        });
    </script>
</body>
</html>