import MODEL.Paciente;
import TDAS.ABBpacientes;
import TDAS.ColaPrioridad;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        ABBpacientes arbol = new ABBpacientes();
        ColaPrioridad colaTriaje = new ColaPrioridad();
        
        int opcion;

        do {
            System.out.println("\n=== BIENBENIDO A SYSTEM NEW CLINICAL===");
            System.out.println("1. Registrar nuevo paciente (Guardar en Arbol)");
            System.out.println("2. Asignar turno por gravedad (Añadir a Cola de Prioridad)");
            System.out.println("3. Atender al paciente más grave");
            System.out.println("4. Mostrar todos los pacientes registrados (Ordenados por Cédula)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar el enter de la consola

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRO DE DATOS DEL PACIENTE ---");
                    System.out.print("Ingrese Cédula: ");
                    String cedula = teclado.nextLine();
                    System.out.print("Ingrese Nombre Completo: ");
                    String nombre = teclado.nextLine();
                    System.out.print("Ingrese Edad: ");
                    int edad = teclado.nextInt();
                    teclado.nextLine(); // Limpiar enter
                    System.out.print("Ingrese Teléfono: ");
                    String telf = teclado.nextLine();
                    System.out.print("Ingrese Email: ");
                    String email = teclado.nextLine();
                    System.out.print("Ingrese Dirección: ");
                    String dir = teclado.nextLine();
                    
                    System.out.println("Seleccione Nivel de Gravedad (Triaje):");
                    System.out.println("  1 -> Baja");
                    System.out.println("  2 -> Leve");
                    System.out.println("  3 -> Moderada");
                    System.out.println("  4 -> Alta");
                    System.out.print("Opción de gravedad (1-4): ");
                    int gravedad = teclado.nextInt();

                    if (gravedad < 1 || gravedad > 4) {
                        System.out.println("Advertencia: Prioridad no válida. Se asignará nivel 1 (Baja) por defecto.");
                        gravedad = 1;
                    }

                    Paciente nuevoPaciente = new Paciente(cedula, nombre, edad, telf, email, dir, gravedad);
                    
                    try {
                        arbol.insertar(nuevoPaciente);
                        System.out.println("Confirmacion: Paciente guardado exitosamente en el Arbol Binario.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("\n--- ASIGNAR TURNO ---");
                    System.out.print("Ingrese la cédula del paciente registrado: ");
                    String cedBuscar = teclado.nextLine();
                    Paciente pacTurno = arbol.buscarPorCedula(cedBuscar);
                    
                    if (pacTurno != null) {
                        colaTriaje.insertarConPrioridad(pacTurno);
                        System.out.println("Confirmacion: Paciente " + pacTurno.getNombre() + " ingresado a la cola con prioridad nivel " + pacTurno.getPrioridad());
                    } else {
                        System.out.println("Error: El paciente no existe en el sistema. Regístrelo primero.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- ATENCION EN SALA DE ESPERA ---");
                    if (!colaTriaje.estaVacia()) {
                        Paciente atendido = colaTriaje.atender();
                        System.out.println("Atendiendo a: " + atendido.getNombre());
                        System.out.println(" Cédula: " + atendido.getCedula());
                        
                        String nivelTxt = "";
                        switch (atendido.getPrioridad()) {
                            case 4: nivelTxt = "Alta"; break;
                            case 3: nivelTxt = "Moderada"; break;
                            case 2: nivelTxt = "Leve"; break;
                            default: nivelTxt = "Baja"; break;
                        }
                        System.out.println(" Nivel de Gravedad: " + nivelTxt);
                        
                        atendido.agregarHistorial("Atendido con éxito según prioridad de triaje.");
                        System.out.println("Confirmacion: Se añadió una entrada a su Historial Clínico.");
                    } else {
                        System.out.println("No hay pacientes en la cola de espera de turnos.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- LISTADO COMPLETO DE PACIENTES REGISTRADOS ---");
                    if (arbol.getTamanio() > 0) {
                        for (Paciente p : arbol.listarTodos()) {
                            String prioTxt = p.getPrioridad() == 4 ? "Alta" :
                                             p.getPrioridad() == 3 ? "Moderada" :
                                             p.getPrioridad() == 2 ? "Leve" : "Baja";
                            System.out.println(" Cédula: " + p.getCedula() + " | Nombre: " + p.getNombre() + " | Prioridad: " + prioTxt);
                        }
                    } else {
                        System.out.println("El árbol de pacientes está vacío.");
                    }
                    break;

                case 5:
                    System.out.println("\nCerrando el sistema clínico. ¡Buen día!");
                    break;

                default:
                    System.out.println("Advertencia: Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 5);

        teclado.close();
    }
}