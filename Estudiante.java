import java.util.ArrayList;

public class Estudiante extends Persona {
    private String fechaIngreso;
    private boolean estado;
    private ArrayList<Asignatura> materiasInscritas;

    public Estudiante(String id, String nombre, String apellido, String telefono, String correo,
            String direccion, String fechaIngreso, boolean estado) {
        super(id, nombre, apellido, telefono, correo, direccion);
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
        this.materiasInscritas = new ArrayList<>();
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public ArrayList<Asignatura> getMateriasInscritas() {
        return materiasInscritas;
    }

    @Override
    public void tipoUsuario() {
        System.out.println("[USUARIO] " + nombre + " " + apellido + " es Estudiante. Estado de matricula: "
                + (estado ? "ACTIVO" : "PENDIENTE/INACTIVO"));
    }

    public void inscribirMateria(Asignatura materia) {
        if (estado) {
            materiasInscritas.add(materia);
            System.out.println(
                    ">> Exito! El estudiante " + nombre + " ha inscrito la materia: " + materia.getNombreAsignatura());
        } else {
            System.out.println(">> [DENEGADO] El estudiante " + nombre
                    + " no esta activo en el sistema. Debe legalizar su matricula.");
        }
    }

    public void verNotas() {
        System.out.println(
                "===== EXPEDIENTE ACADEMICO DE " + nombre.toUpperCase() + " " + apellido.toUpperCase() + " =====");
        if (materiasInscritas.isEmpty()) {
            System.out.println("No se registran materias inscritas en el periodo actual.");
            return;
        }
        for (Asignatura asignatura : materiasInscritas) {
            System.out.println("- " + asignatura.getNombreAsignatura() + " (" + asignatura.getCreditos()
                    + " Creditos) | Calificacion: Registrada");
        }
    }
}