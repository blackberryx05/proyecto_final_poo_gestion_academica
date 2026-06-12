import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class SistemaGestionAcademica {
    private ArbolAsignaturas arbolAsignaturas;
    private Queue<TransaccionAcademica> colaSolicitudesMatricula;
    private Stack<String> historialAuditoria;

    public SistemaGestionAcademica() {
        this.arbolAsignaturas = new ArbolAsignaturas();
        this.colaSolicitudesMatricula = new LinkedList<>();
        this.historialAuditoria = new Stack<>();
    }

    public void registrarAsignaturaEnCatalogo(Asignatura asignatura) {
        arbolAsignaturas.insertar(asignatura);
        historialAuditoria.push("Catalogo modificado: Nueva materia agregada -> " + asignatura.getNombreAsignatura());
    }

    public Asignatura buscarAsignaturaPorNombre(String nombre) {
        return arbolAsignaturas.buscar(nombre);
    }

    public void mostrarCatalogoAsignaturas() {
        System.out.println("===== CATALOGO DE ASIGNATURAS INSTITUCIONALES (ORDEN ORTOGRAFICO EN ARBOL) =====");
        arbolAsignaturas.mostrarInOrden();
    }

    public void verMetricasArbolAsignaturas() {
        System.out.println("Analisis estructural del arbol de catalogo:");
        System.out.println("- Altura del Arbol Binario: " + arbolAsignaturas.altura());
        System.out.println("- Ancho Maximo del Arbol Binario: " + arbolAsignaturas.ancho());
    }

    public void radicarSolicitudMatricula(TransaccionAcademica transaccion) {
        colaSolicitudesMatricula.add(transaccion);
        transaccion.getEstudiante().agregarTransaccion(transaccion);
        historialAuditoria.push("Solicitud de matricula radicada. ID Tramite: " + transaccion.getIdTransaccion());
        System.out.println(">> Solicitud de matricula ID " + transaccion.getIdTransaccion()
                + " del estudiante " + transaccion.getEstudiante().getNombre() + " ingresada a la cola.");
    }

    public void procesarSiguienteMatriculaEnCola(Administrativo administrativo, String fechaProceso) {
        if (colaSolicitudesMatricula.isEmpty()) {
            System.out.println(">> No hay solicitudes de matricula academica en espera en la cola.");
            return;
        }

        TransaccionAcademica matricula = colaSolicitudesMatricula.poll();
        administrativo.autorizarMatricula(matricula, fechaProceso);
        historialAuditoria.push("Tramite Finalizado: Solicitud ID " + matricula.getIdTransaccion() + " aprobada.");
    }

    public void verColaEspera() {
        if (colaSolicitudesMatricula.isEmpty()) {
            System.out.println("La cola de tramites de Registro y Control esta vacia.");
            return;
        }

        System.out.println("===== SOLICITUDES DE MATRICULA PENDIENTES EN COLA =====");
        for (TransaccionAcademica transaccion : colaSolicitudesMatricula) {
            System.out.println("- Tramite #" + transaccion.getIdTransaccion() + " | Solicitante: "
                    + transaccion.getEstudiante().getNombre() + " " + transaccion.getEstudiante().getApellido()
                    + " | Programa: " + transaccion.getCarrera().getNombreCarrera());
        }
    }

    public void verHistorialAuditoriaPila() {
        if (historialAuditoria.isEmpty()) {
            System.out.println("No se registran operaciones en el historial de auditoria de la Pila.");
            return;
        }

        System.out.println("===== HISTORIAL DE TRANSACCIONES ACADEMICAS (PILA DE AUDITORIA) =====");
        for (int i = historialAuditoria.size() - 1; i >= 0; i--) {
            System.out.println("[" + i + "] " + historialAuditoria.get(i));
        }
    }

    public void deshacerUltimoCambioAuditoria() {
        if (historialAuditoria.isEmpty()) {
            System.out.println("No hay acciones en la Pila para revertir.");
            return;
        }

        String accionRevertida = historialAuditoria.pop();
        System.out.println(">> [REVERTIDO] La ultima accion registrada fue cancelada con exito: " + "\n   ["
                + accionRevertida + "]");
    }
}