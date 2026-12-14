import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

final class CitaMedica {
    private interface EstadoCita {
        EstadoCita confirmar();
        EstadoCita cancelar();
        EstadoCita completar();
        EstadoCita marcarNoAsistio();
        String obtenerNombre();
    }

    private static final class PendienteState implements EstadoCita {
        public EstadoCita confirmar() {
            System.out.println("Cita confirmada correctamente.");
            return new ConfirmadaState();
        }
        public EstadoCita cancelar() {
            System.out.println("Cita cancelada correctamente.");
            return new CanceladaState();
        }
        public EstadoCita completar() {
            System.out.println("ERROR: Primero debe confirmarse la cita.");
            return this;
        }
        public EstadoCita marcarNoAsistio() {
            System.out.println("Paciente registrado como no asistido.");
            return new NoAsistioState();
        }
        public String obtenerNombre() { return "Pendiente"; }
    }

    private static final class ConfirmadaState implements EstadoCita {
        public EstadoCita confirmar() {
            System.out.println("La cita ya esta confirmada.");
            return this;
        }
        public EstadoCita cancelar() {
            System.out.println("Cita cancelada correctamente.");
            return new CanceladaState();
        }
        public EstadoCita completar() {
            System.out.println("Atencion medica completada.");
            return new CompletadaState();
        }
        public EstadoCita marcarNoAsistio() {
            System.out.println("Paciente registrado como no asistido.");
            return new NoAsistioState();
        }
        public String obtenerNombre() { return "Confirmada"; }
    }

    private static final class CanceladaState implements EstadoCita {
        public EstadoCita confirmar() {
            System.out.println("ERROR: No se puede confirmar una cita cancelada.");
            return this;
        }
        public EstadoCita cancelar() {
            System.out.println("La cita ya esta cancelada.");
            return this;
        }
        public EstadoCita completar() {
            System.out.println("ERROR: Una cita cancelada no puede completarse.");
            return this;
        }
        public EstadoCita marcarNoAsistio() {
            System.out.println("ERROR: Una cita cancelada no puede marcarse como no asistida.");
            return this;
        }
        public String obtenerNombre() { return "Cancelada"; }
    }

    private static final class CompletadaState implements EstadoCita {
        public EstadoCita confirmar() {
            System.out.println("ERROR: La cita ya fue completada.");
            return this;
        }
        public EstadoCita cancelar() {
            System.out.println("ERROR: No se puede cancelar una cita completada.");
            return this;
        }
        public EstadoCita completar() {
            System.out.println("La cita ya esta completada.");
            return this;
        }
        public EstadoCita marcarNoAsistio() {
            System.out.println("ERROR: La cita ya fue completada.");
            return this;
        }
        public String obtenerNombre() { return "Completada"; }
    }

    private static final class NoAsistioState implements EstadoCita {
        public EstadoCita confirmar() {
            System.out.println("ERROR: No se puede confirmar una cita marcada como no asistida.");
            return this;
        }
        public EstadoCita cancelar() {
            System.out.println("ERROR: La cita ya fue registrada como no asistida.");
            return this;
        }
        public EstadoCita completar() {
            System.out.println("ERROR: No se puede completar una cita no asistida.");
            return this;
        }
        public EstadoCita marcarNoAsistio() {
            System.out.println("La cita ya esta marcada como no asistida.");
            return this;
        }
        public String obtenerNombre() { return "No asistio"; }
    }

    private final String paciente;
    private final String medico;
    private final LocalDate fecha;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter
            .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private EstadoCita estado;

    public CitaMedica(String paciente, String medico, String fecha) {
        this.paciente = validarNombre(paciente);
        this.medico = validarNombre(medico);
        if (fecha == null) throw new IllegalArgumentException("Fecha requerida");
        this.fecha = LocalDate.parse(fecha, FORMATO);
        this.estado = new PendienteState();
    }

    private static String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("Nombre requerido");
        return nombre.strip();
    }

    public String obtenerEstado() { return estado.obtenerNombre(); }
    public void confirmar() { estado = estado.confirmar(); }
    public void cancelar() { estado = estado.cancelar(); }
    public void mostrarCita() {
        System.out.println("Paciente: " + paciente);
        System.out.println("Medico: " + medico);
        System.out.println("Fecha: " + fecha.format(FORMATO));
        System.out.println("Estado: " + estado.obtenerNombre());
    }
    public void completar() { estado = estado.completar(); }
    public void marcarNoAsistio() { estado = estado.marcarNoAsistio(); }
}

class Paciente {
    String nombre;
    int edad;
    String telefono;
    Paciente(String nombre, int edad, String telefono) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
    }
    void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Telefono: " + telefono);
    }
}

public class ClinicManagement {
    public static void mostrarMenu() {
        System.out.println("\n================================");
        System.out.println("       CLINIC MANAGEMENT");
        System.out.println("================================");
        System.out.println("1. Mostrar cita");
        System.out.println("2. Confirmar cita");
        System.out.println("3. Cancelar cita");
        System.out.println("4. Completar cita");
        System.out.println("5. Marcar como no asistio");
        System.out.println("0. Salir");
        System.out.print("\nSeleccione una opcion: ");
    }

    public static int leerOpcion(Scanner teclado) {
        String entrada = teclado.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Debe ingresar un numero.");
            return -1;
        }
    }

    public static void ejecutarOpcion(int opcion, CitaMedica cita) {
        switch (opcion) {
            case 1: cita.mostrarCita(); break;
            case 2: cita.confirmar(); break;
            case 3: cita.cancelar(); break;
            case 4: cita.completar(); break;
            case 5: cita.marcarNoAsistio(); break;
            case 0: System.out.println("Saliendo del sistema..."); break;
            default: System.out.println("Opcion no valida.");
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        CitaMedica cita = new CitaMedica("Paciente Demo", "Medico Demo", "25/11/2026");
        int opcion;
        do {
            mostrarMenu();
            if (!teclado.hasNextLine()) {
                System.out.println("Entrada finalizada. Saliendo del sistema...");
                break;
            }
            opcion = leerOpcion(teclado);
            if (opcion == -1) continue;
            ejecutarOpcion(opcion, cita);
        } while (opcion != 0);
        teclado.close();
    }
}
