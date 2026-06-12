public class Asignatura {
    private String idAsignatura;
    private String nombreAsignatura;
    private int creditos;

    public Asignatura(String idAsignatura, String nombreAsignatura, int creditos) {
        this.idAsignatura = idAsignatura;
        this.nombreAsignatura = nombreAsignatura;
        this.creditos = creditos;
    }

    public String getIdAsignatura() { return idAsignatura; }
    public String getNombreAsignatura() { return nombreAsignatura; }
    public int getCreditos() { return creditos; }
}