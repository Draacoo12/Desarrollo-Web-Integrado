<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Flor del Mundo S.A.C. | Logística y Transporte</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f4f6f9;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .login-card {
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        .bg-flormundo {
            background-color: #1A365D;
        }
        .brand-section {
            background: linear-gradient(135deg, #1A365D 0%, #2980B9 100%);
            color: white;
            padding: 40px;
            display: flex;
            flex-direction: column;
            justify-content: center;
        }
    </style>
</head>
<body>

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-lg-10">
                <div class="card login-card border-0">
                    <div class="row g-0">
                        
                        <div class="col-md-6 brand-section text-center">
                            <h1 class="fw-bold mb-3">⚙️ Flor del Mundo S.A.C.</h1>
                            <p class="lead">Sistema Transaccional Logístico y Alquiler de Flota Vehicular.</p>
                            <hr class="bg-light my-4" style="height: 2px; opacity: 0.5;">
                            <p class="small">Transporte de personal y carga para el sector minero y turismo.</p>
                        </div>

                        <div class="col-md-6 p-5 bg-white">
                            <h4 class="fw-bold text-dark mb-4">Acceso Corporativo</h4>
                            
                            <form action="ControladorLogin" method="POST">
                                <input type="hidden" name="accion" value="ingresar">
                                
                                <div class="mb-3">
                                    <label class="form-label text-muted fw-bold small">CORREO ELECTRÓNICO</label>
                                    <input type="email" name="correo" class="form-control form-control-lg bg-light" placeholder="ejemplo@empresa.com" required>
                                </div>
                                <div class="mb-4">
                                    <label class="form-label text-muted fw-bold small">CONTRASEÑA</label>
                                    <input type="password" name="password" class="form-control form-control-lg bg-light" placeholder="••••••••" required>
                                </div>
                                
                                <div class="d-grid mb-4">
                                    <button type="submit" class="btn btn-primary btn-lg bg-flormundo border-0">Iniciar Sesión</button>
                                </div>
                            </form>

                            <div class="position-relative text-center mb-4">
                                <hr class="text-muted">
                                <span class="position-absolute top-50 start-50 translate-middle bg-white px-3 text-muted small fw-bold">O</span>
                            </div>

                            <div class="text-center">
                                <p class="text-muted small mb-2">¿No tienes una cuenta corporativa?</p>
                                <form action="ControladorLogin" method="POST">
                                    <input type="hidden" name="accion" value="invitado">
                                    <button type="submit" class="btn btn-outline-secondary w-100 fw-bold">Cotizar viaje como Invitado</button>
                                </form>
                            </div>

                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>