import java.util.LinkedList;
import java.util.Queue;

public class ArbolAsignaturas {
    private NodoAsignatura raiz;

    public void insertar(Asignatura asignatura) {
        raiz = insertarRecursivo(raiz, asignatura);
    }

    private NodoAsignatura insertarRecursivo(NodoAsignatura actual, Asignatura asignatura) {
        if (actual == null) {
            return new NodoAsignatura(asignatura);
        }

        if (asignatura.getNombreAsignatura().compareToIgnoreCase(actual.asignatura.getNombreAsignatura()) < 0) {
            actual.izquierda = insertarRecursivo(actual.izquierda, asignatura);
        } else {
            actual.derecha = insertarRecursivo(actual.derecha, asignatura);
        }

        return actual;
    }

    public Asignatura buscar(String nombreAsignatura) {
        return buscarRecursivo(raiz, nombreAsignatura);
    }

    private Asignatura buscarRecursivo(NodoAsignatura actual, String nombreAsignatura) {
        if (actual == null) {
            return null;
        }

        if (nombreAsignatura.equalsIgnoreCase(actual.asignatura.getNombreAsignatura())) {
            return actual.asignatura;
        }

        if (nombreAsignatura.compareToIgnoreCase(actual.asignatura.getNombreAsignatura()) < 0) {
            return buscarRecursivo(actual.izquierda, nombreAsignatura);
        } else {
            return buscarRecursivo(actual.derecha, nombreAsignatura);
        }
    }

    public void mostrarInOrden() {
        mostrarInOrdenRecursivo(raiz);
    }

    private void mostrarInOrdenRecursivo(NodoAsignatura nodo) {
        if (nodo != null) {
            mostrarInOrdenRecursivo(nodo.izquierda);
            System.out.println("- " + nodo.asignatura.getNombreAsignatura()
                    + " [Codigo: " + nodo.asignatura.getIdAsignatura()
                    + " | Creditos: " + nodo.asignatura.getCreditos() + "]");
            mostrarInOrdenRecursivo(nodo.derecha);
        }
    }

    public int altura() {
        return calcularAltura(raiz);
    }

    private int calcularAltura(NodoAsignatura nodo) {
        if (nodo == null) {
            return 0;
        }
        int alturaIzquierda = calcularAltura(nodo.izquierda);
        int alturaDerecha = calcularAltura(nodo.derecha);
        return Math.max(alturaIzquierda, alturaDerecha) + 1;
    }

    public int ancho() {
        if (raiz == null) {
            return 0;
        }

        Queue<NodoAsignatura> colaAuxiliar = new LinkedList<>();
        colaAuxiliar.add(raiz);
        int anchoMaximo = 0;

        while (!colaAuxiliar.isEmpty()) {
            int cantidadNivel = colaAuxiliar.size();
            anchoMaximo = Math.max(anchoMaximo, cantidadNivel);

            for (int i = 0; i < cantidadNivel; i++) {
                NodoAsignatura actual = colaAuxiliar.poll();
                if (actual.izquierda != null) {
                    colaAuxiliar.add(actual.izquierda);
                }
                if (actual.derecha != null) {
                    colaAuxiliar.add(actual.derecha);
                }
            }
        }
        return anchoMaximo;
    }
}