public class TransaccionAcademica {
    private String idTransaccion;
    private Estudiante estudiante;
    private Carrera carrera;
    private double valorPagado;
    private String fechaSolicitud;
    private String fechaAprobacion;
    private boolean aprobado;

    public TransaccionAcademica(String idTransaccion, Estudiante estudiante, Carrera carrera, double valorPagado,
            String fechaSolicitud) {
        this.idTransaccion = idTransaccion;
        this.estudiante = estudiante;
        this.carrera = carrera;
        this.valorPagado = valorPagado;
        this.fechaSolicitud = fechaSolicitud;
        this.aprobado = false;
        this.fechaAprobacion = "Pendiente de Procesamiento";
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public double getValorPagado() {
        return valorPagado;
    }

    public boolean isAprobado() {
        return aprobado;
    }

    public void aprobarTransaccion(String fecha) {
        if (!aprobado) {
            this.aprobado = true;
            this.fechaAprobacion = fecha;
            this.estudiante.setEstado(true);
            System.out.println(">> Matricula aprobada para: " + estudiante.getNombre() + " en la carrera "
                    + carrera.getNombreCarrera());
        } else {
            System.out.println(">> La transaccion " + idTransaccion + " ya se encuentra previamente aprobada.");
        }
    }

    public void mostrarInfo() {
        System.out.println("Transaccion ID: " + idTransaccion);
        System.out.println("Estudiante Solicitante: " + estudiante.getNombre() + " " + estudiante.getApellido());
        System.out.println("Programa Academico: " + carrera.getNombreCarrera());
        System.out.println("Valor Pagado por Derechos Financieros: $" + valorPagado);
        System.out.println("Fecha de Solicitud: " + fechaSolicitud);
        System.out.println(
                "Estado de Tramite: " + (aprobado ? "APROBADO (" + fechaAprobacion + ")" : "PENDIENTE DE REVISION"));
    }
}