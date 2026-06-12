public class Profesor extends Persona {
    private String especialidad;
    private String titulo;

    public Profesor(String id, String nombre, String apellido, String telefono, String correo,
            String direccion, String especialidad, String titulo) {
        super(id, nombre, apellido, telefono, correo, direccion);
        this.especialidad = especialidad;
        this.titulo = titulo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public void tipoUsuario() {
        System.out.println("[USUARIO] " + nombre + " " + apellido + " es Profesor Docente. Titulo: " + titulo);
    }

    public void subirNotas(Estudiante estudiante, Asignatura asignatura, double nota) {
        System.out.println(">> Docente " + nombre + " esta subiendo nota para " + estudiante.getNombre()
                + " en la asignatura " + asignatura.getNombreAsignatura() + ".");
        System.out.println(">> [SISTEMA] Nota registrada con exito: [" + nota + "]");
    }

    public void registrarAsistencia(Estudiante estudiante, String fecha, boolean asistio) {
        System.out.println(">> Control de Asistencia - Docente: " + nombre);
        System.out.println(">> Estudiante: " + estudiante.getNombre() + " " + estudiante.getApellido()
                + " | Fecha: " + fecha + " | Asistencia: " + (asistio ? "PRESENTE" : "AUSENTE"));
    }
}