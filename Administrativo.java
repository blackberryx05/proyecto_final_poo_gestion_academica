public class Administrativo extends Persona {
    private String codigoEmpleado;

    public Administrativo(String id, String nombre, String apellido, String telefono, String correo,
            String direccion, String codigoEmpleado) {
        super(id, nombre, apellido, telefono, correo, direccion);
        this.codigoEmpleado = codigoEmpleado;
    }

    @Override
    public void tipoUsuario() {
        System.out.println("[USUARIO] " + nombre + " " + apellido
                + " es del area de Registro y Control. Codigo de Empleado: " + codigoEmpleado);
    }

    public void autorizarMatricula(TransaccionAcademica transaccion, String fechaAprobacion) {
        System.out.println("[PROCESANDO REGISTRO] El administrativo " + nombre + " esta autorizando la matricula...");
        transaccion.aprobarTransaccion(fechaAprobacion);
    }
}