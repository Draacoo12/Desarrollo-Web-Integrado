<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Solicitar Viaje</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-sm border-0">
                    <div class="card-header bg-dark text-white fw-bold">
                        Formulario de Reserva de Camioneta
                    </div>
                    <div class="card-body p-4">
                        <form action="ControladorCliente" method="POST">
                            <input type="hidden" name="accion" value="reservar">
                            
                            <input type="hidden" name="idCliente" value="1"> 

                            <div class="mb-3">
                                <label class="form-label fw-bold">Punto de Partida</label>
                                <select name="origen" class="form-select">
                                    <option value="Arequipa">Arequipa (Base de Operaciones)</option>
                                    <option value="Caylloma">Caylloma (Campamento Minero)</option>
                                </select>
                            </div>

                            <div class="mb-3">
                                <label class="form-label fw-bold">Destino de Llegada</label>
                                <select name="destino" class="form-select">
                                    <option value="Caylloma">Caylloma</option>
                                    <option value="Arequipa">Arequipa</option>
                                    <option value="Puerto Matarani">Puerto Matarani (Especial)</option>
                                </select>
                            </div>

                            <div class="mb-4">
                                <label class="form-label fw-bold">Fecha de Salida</label>
                                <input type="date" name="fechaInicio" class="form-control" required>
                            </div>

                            <div class="alert alert-info border-0">
                                <small>ℹ️ El sistema calculará automáticamente la tarifa plana corporativa y el 18% de IGV según su contrato.</small>
                            </div>

                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-warning fw-bold">Confirmar Reserva</button>
                                <a href="ControladorCliente" class="btn btn-link text-muted text-decoration-none">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>