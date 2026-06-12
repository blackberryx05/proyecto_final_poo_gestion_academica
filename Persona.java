import java.util.ArrayList;

public abstract class Persona {
    protected String id;
    protected String nombre;
    protected String apellido;
    protected String telefono;
    protected String correo;
    protected String direccion;
    protected ArrayList<TransaccionAcademica> historialTransacciones;

    public Persona(String id, String nombre, String apellido, String telefono, String correo, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.historialTransacciones = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }

    public void agregarTransaccion(TransaccionAcademica transaccion) {
        historialTransacciones.add(transaccion);
    }

    public void mostrarDatos() {
        System.out.println("//* Informacion Personal *//");
        System.out.println("ID: " + id);
        System.out.println("Nombre Completo: " + nombre + " " + apellido);
        System.out.println("Direccion: " + direccion);
        System.out.println("//* Informacion Adicional *//");
        System.out.println("Telefono: " + telefono);
        System.out.println("Correo: " + correo);
    }

    public void mostrarHistorialTransacciones() {
        if (historialTransacciones.isEmpty()) {
            System.out.println(nombre + " no tiene transacciones o solicitudes registradas.");
        } else {
            System.out.println("Historial de transacciones de " + nombre + " " + apellido + ":");
            for (TransaccionAcademica t : historialTransacciones) {
                t.mostrarInfo();
                System.out.println("----------------------------------------");
            }
        }
    }

    public abstract void tipoUsuario();
}