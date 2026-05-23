<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registrar Viaje - Flor del Mundo S.A.C.</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .bg-flormundo { background-color: #1A365D; }
        .text-flormundo { color: #1A365D; }
    </style>
</head>
<body class="bg-light">
    <nav class="navbar navbar-dark bg-flormundo mb-4">
        <div class="container">
            <span class="navbar-brand">NUEVA ORDEN DE SERVICIO</span>
        </div>
    </nav>

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow-sm border-0">
                    <div class="card-body p-4">
                        <form action="ControladorDashboard" method="POST">
                            <input type="hidden" name="accion" value="guardar">
                            
                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">ID Cliente</label>
                                    <input type="number" name="idCliente" class="form-control" value="1" readonly>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Vehículo ID</label>
                                    <input type="number" name="idVehiculo" class="form-control" placeholder="Ej: 1" required>
                                </div>
                            </div>

                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Origen</label>
                                    <select name="origen" class="form-select">
                                        <option value="Arequipa">Arequipa (Base)</option>
                                        <option value="Caylloma">Caylloma (Mina)</option>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Destino</label>
                                    <input type="text" name="destino" class="form-control" placeholder="Escriba el destino (Ej: Caylloma o Puerto Matarani)">
                                </div>
                            </div>

                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Fecha Inicio</label>
                                    <input type="date" name="fechaInicio" class="form-control" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Precio Base (USD)</label>
                                    <input type="number" step="0.01" name="subtotal" class="form-control" placeholder="0.00" required>
                                </div>
                            </div>

                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-primary btn-lg bg-flormundo">Generar Orden de Servicio</button>
                                <a href="ControladorDashboard" class="btn btn-link text-muted text-decoration-none">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>