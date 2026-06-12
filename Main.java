public class Main {
    public static void main(String[] args) {
        System.out.println("======================================================================");
        System.out.println("        SISTEMA DE GESTION ACADEMICA Y CONTROL DE ADMISIONES          ");
        System.out.println("======================================================================");

        SistemaGestionAcademica sistema = new SistemaGestionAcademica();

        Carrera ingenieria = new Carrera("ING-SIST", "Ingenieria de Sistemas", "10 Semestres");
        Carrera medicina = new Carrera("MED-CIL", "Medicina Humana", "12 Semestres");

        Asignatura materia1 = new Asignatura("INF101", "Programacion I", 4);
        Asignatura materia2 = new Asignatura("INF202", "Estructuras de Datos", 4);
        Asignatura materia3 = new Asignatura("MAT101", "Calculo Diferencial", 3);
        Asignatura materia4 = new Asignatura("ANAT01", "Anatomia Funcional", 5);
        Asignatura materia5 = new Asignatura("BIO301", "Biologia Molecular", 4);

        sistema.registrarAsignaturaEnCatalogo(materia1);
        sistema.registrarAsignaturaEnCatalogo(materia2);
        sistema.registrarAsignaturaEnCatalogo(materia3);
        sistema.registrarAsignaturaEnCatalogo(materia4);
        sistema.registrarAsignaturaEnCatalogo(materia5);

        ingenieria.agregarAsignaturaAlPlan(materia1);
        ingenieria.agregarAsignaturaAlPlan(materia2);
        ingenieria.agregarAsignaturaAlPlan(materia3);

        Estudiante estudiante1 = new Estudiante(
                "EST001", "Esteban", "Ruiz", "3004445566", "esteban@universidad.edu.co",
                "Calle 12 Sur #45-12", "06/09/2025", false);

        Estudiante estudiante2 = new Estudiante(
                "EST002", "Ana", "Torres", "3158889900", "ana@universidad.edu.co",
                "Avenida El Sol #10-88", "15/01/2026", false);

        Profesor docente1 = new Profesor(
                "PROF001", "Carlos", "Perez", "3112223344", "carlos.perez@docentes.edu.co",
                "Carrera 15 #5-20", "Ciencias de la Computacion", "Doctor en Ingenieria de Software");

        Administrativo registroControl = new Administrativo(
                "ADM001", "Laura", "Gomez", "3223334455", "laura.gomez@admisiones.edu.co",
                "Oficina de Registro Central", "REG-8821");

        System.out.println("\n===== VERIFICACION DE PERFILES DE USUARIO =====");
        estudiante1.tipoUsuario();
        estudiante1.mostrarDatos();
        System.out.println("----------------------------------------");
        docente1.tipoUsuario();
        docente1.mostrarDatos();
        System.out.println("----------------------------------------");
        registroControl.tipoUsuario();

        System.out.println("\n===== ESTRUCTURA DEL ARBOL BINARIO DE ASIGNATURAS =====");
        sistema.mostrarCatalogoAsignaturas();
        System.out.println();
        sistema.verMetricasArbolAsignaturas();

        System.out.println("\n===== PRUEBA DE BUSQUEDA EFICIENTE DE ASIGNATURAS =====");
        String materiaBusqueda = "Estructuras de Datos";
        System.out.println("Buscando en catalogo: '" + materiaBusqueda + "'...");
        Asignatura buscada = sistema.buscarAsignaturaPorNombre(materiaBusqueda);
        if (buscada != null) {
            System.out.println(">> Materia Encontrada en el Arbol!: " + buscada.getNombreAsignatura()
                    + " | Codigo: " + buscada.getIdAsignatura() + " | Creditos: " + buscada.getCreditos());
        } else {
            System.out.println(">> La materia especificada no existe en la institucion.");
        }

        System.out.println("\n===== INTENTO DE INSCRIPCION PREVIA AL PROCESAMIENTO DE MATRICULA =====");
        estudiante1.inscribirMateria(materia1);

        System.out.println("\n===== SISTEMA DE COLA DE ESPERA EN ADMISIONES =====");
        TransaccionAcademica matriculaEsteban = new TransaccionAcademica("MAT-2026-001", estudiante1, ingenieria,
                2500000.0, "2026-06-01");
        TransaccionAcademica matriculaAna = new TransaccionAcademica("MAT-2026-002", estudiante2, medicina, 4800000.0,
                "2026-06-02");

        sistema.radicarSolicitudMatricula(matriculaEsteban);
        sistema.radicarSolicitudMatricula(matriculaAna);

        System.out.println();
        sistema.verColaEspera();

        System.out.println("\n===== PROCESANDO SOLICITUDES DE MATRICULA (FIFO) =====");
        sistema.procesarSiguienteMatriculaEnCola(registroControl, "2026-06-04");
        sistema.procesarSiguienteMatriculaEnCola(registroControl, "2026-06-04");

        System.out.println();
        sistema.verColaEspera();

        System.out.println("\n===== INSCRIPCION DE ASIGNATURAS POST-MATRICULA =====");
        estudiante1.inscribirMateria(materia1);
        estudiante1.inscribirMateria(materia2);

        System.out.println();
        estudiante1.verNotas();

        System.out.println("\n===== CONTROL PEDAGOGICO DE PROFESORES =====");
        docente1.registrarAsistencia(estudiante1, "2026-06-04", true);
        docente1.subirNotas(estudiante1, materia1, 4.8);

        System.out.println("\n===== REVISION DE AUDITORIA CON PILA (ACCIONES DEL CAMPUS) =====");
        sistema.verHistorialAuditoriaPila();

        System.out.println("\n===== FUNCION DESHACER: REVERTIR ULTIMO EVENTO ADMINISTRATIVO =====");
        sistema.deshacerUltimoCambioAuditoria();

        System.out.println();
        sistema.verHistorialAuditoriaPila();

        System.out.println("\n======================================================================");
        System.out.println("              FIN DEL RECORRIDO DEL SISTEMA INTEGRADO                 ");
        System.out.println("======================================================================");
    }
}