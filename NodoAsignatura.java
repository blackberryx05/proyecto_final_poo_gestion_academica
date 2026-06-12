public class NodoAsignatura {
    public Asignatura asignatura;
    public NodoAsignatura izquierda;
    public NodoAsignatura derecha;

    public NodoAsignatura(Asignatura asignatura) {
        this.asignatura = asignatura;
        this.izquierda = null;
        this.derecha = null;
    }
}