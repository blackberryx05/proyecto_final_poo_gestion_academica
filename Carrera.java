import java.util.ArrayList;

public class Carrera {
    private String idCarrera;
    private String nombreCarrera;
    private String duracion;
    private ArrayList<Asignatura> planEstudios;

    public Carrera(String idCarrera, String nombreCarrera, String duracion) {
        this.idCarrera = idCarrera;
        this.nombreCarrera = nombreCarrera;
        this.duracion = duracion;
        this.planEstudios = new ArrayList<>();
    }

    public String getIdCarrera() {
        return idCarrera;
    }

    public String getNombreCarrera() {
        return nombreCarrera;
    }

    public String getDuracion() {
        return duracion;
    }

    public ArrayList<Asignatura> getPlanEstudios() {
        return planEstudios;
    }

    public void agregarAsignaturaAlPlan(Asignatura asignatura) {
        planEstudios.add(asignatura);
    }
}