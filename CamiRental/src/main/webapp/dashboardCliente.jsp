<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Portal Cliente | Autogestión de Flota</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .bg-naranja { background-color: #E67E22; }
    </style>
</head>
<body class="bg-light">

    <nav class="navbar navbar-dark bg-naranja shadow-sm">
        <div class="container-fluid">
            <a class="navbar-brand fw-bold" href="#">🛻 Portal Corporativo | Autogestión de Flota</a>
            <div class="d-flex text-white align-items-center">
                <span class="me-3 fw-bold">👷 Portal de: 
                    <c:out value="${not empty usuarioLogueado ? usuarioLogueado.nombreCompleto : 'Cliente'}" />
                </span>
                <a href="ControladorLogin?accion=salir" class="btn btn-outline-light btn-sm">Cerrar Sesión</a>
            </div>
        </div>
    </nav>

    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h3 class="fw-bold">Mis Solicitudes de Transporte</h3>
            <button class="btn btn-lg text-white fw-bold bg-naranja" data-bs-toggle="modal" data-bs-target="#modalReserva">+ Solicitar Camioneta</button>
        </div>

        <div class="card shadow-sm border-0">
            <div class="card-body">
                <table class="table table-hover align-middle">
                    <thead class="table-light">
                        <tr>
                            <th>N° Orden</th>
                            <th>Ruta Solicitada</th>
                            <th>Fecha de Salida</th>
                            <th>Total (Inc. IGV)</th>
                            <th>Estado</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${not empty misViajes}">
                                <c:forEach var="s" items="${misViajes}">
                                    <tr>
                                        <td>#00${s.idServicio}</td>
                                        <td>${s.origen} ➡️ ${s.destino}</td>
                                        <td>${s.fechaInicio}</td>
                                        <td class="fw-bold text-success">$ ${s.precioTotalUsd}</td>
                                        <td><span class="badge bg-secondary">${s.estado}</span></td>
                                    </tr>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <tr>
                                    <td colspan="5" class="text-center text-muted py-4">Aún no has solicitado ningún viaje.</td>
                                </tr>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </div>

        <div class="card shadow-sm border-0 mt-4">
            <div class="card-header bg-secondary text-white fw-bold">
                ⏱️ Mi Historial de Movimientos
            </div>
            <div class="card-body">
                <table class="table table-sm table-hover align-middle">
                    <thead class="table-light">
                        <tr>
                            <th>Fecha del Evento</th>
                            <th>N° Orden</th>
                            <th>Tipo de Cambio</th>
                            <th>Descripción</th>
                            <th>Ejecutado Por</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${not empty misCambios}">
                                <c:forEach var="h" items="${misCambios}">
                                    <tr>
                                        <td class="text-muted">${h.fechaRegistro}</td>
                                        <td class="fw-bold">#00${h.idServicio}</td>
                                        <td><span class="badge bg-dark">${h.tipoAccion}</span></td>
                                        <td>${h.detalleCambio}</td>
                                        <td>${h.autorCambio} (${h.rolAutor})</td>
                                    </tr>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <tr><td colspan="5" class="text-center text-muted">Aún no hay modificaciones en tus solicitudes de transporte.</td></tr>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <div class="modal fade" id="modalReserva" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header bg-naranja text-white">
                    <h5 class="modal-title">Nueva Solicitud de Vehículo</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <form action="ControladorCliente" method="POST">
                        <input type="hidden" name="accion" value="reservar">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Origen</label>
                            <select name="origen" class="form-select" required>
                                <option value="Arequipa">Arequipa</option>
                                <option value="Caylloma">Caylloma</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Destino</label>
                            <select name="destino" class="form-select" required>
                                <option value="Caylloma">Caylloma</option>
                                <option value="Arequipa">Arequipa</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Fecha de Salida</label>
                            <input type="date" name="fechaInicio" class="form-control" required>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn text-white fw-bold bg-naranja">Confirmar Solicitud</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>