import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;

public class Main {

    public static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {

        ColaTickets pendientes = new ColaTickets();
        ListaTickets resueltos = new ListaTickets();

        menuPrincipal(pendientes, resueltos);
    }

    public static void menuPrincipal(ColaTickets pendientes, ListaTickets resueltos) throws IOException {
        int opcion;

        do{
            System.out.println("\n ---Menú Principal---");
            System.out.println("1) Menú de Usuario");
            System.out.println("2) Menú de Administrador");
            System.out.println("3) Salir del menú");
            System.out.println("\nSeleccione una opción: ");
            opcion = Integer.parseInt(entrada.readLine());

            switch (opcion) {
                case 1:
                    menuUsuario(pendientes, resueltos);
                    break;
                case 2:
                    menuAdministrador(pendientes, resueltos);
                    break;
                case 3:
                    System.out.println("Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida!");
                    break;
            }
        } while (opcion != 3);
    }

    public static void menuUsuario(ColaTickets pendientes, ListaTickets resueltos) throws IOException {
        int opcion;

        do{
            System.out.println("\n ---Menú de Usuario---");
            System.out.println("1) Crear ticket");
            System.out.println("2) Buscar ticket");
            System.out.println("3) Menú principal");
            System.out.println("\nSeleccione una opción: ");
            opcion = Integer.parseInt(entrada.readLine());

            switch (opcion) {
                case 1:
                    crearTicket(pendientes);
                    break;
                case 2:
                    buscarTicket(resueltos);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opción inválida!");
                    break;
            }

        } while (opcion != 3);
    }

    public static void menuAdministrador(ColaTickets pendientes, ListaTickets resueltos) throws IOException {
        int opcion;

        do{
            System.out.println("\n ---Menú de Administrador---");
            System.out.println("1) Ver ticket al frente.");
            System.out.println("2) Resolver ticket");
            System.out.println("3) Menú principal");
            System.out.println("\nSeleccione una opción: ");
            opcion = Integer.parseInt(entrada.readLine());

            switch (opcion) {
                case 1:
                    verTicket(pendientes);
                    break;
                case 2:
                    resolverTicket(pendientes, resueltos);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opción inválida!");
                    break;
            }
        } while (opcion != 3);
    }

    public static void crearTicket(ColaTickets pendientes) throws IOException {
        System.out.print("\n Ingrese la descripción del ticket: ");
        String descripcion = entrada.readLine();
        System.out.print("\n Ingrese su nombre completo: ");
        String nombreCreador = entrada.readLine();
        System.out.print("\n Ingrese la prioridad del ticket (a = urgente, b= regular, c= leve ): ");
        char prioridad = entrada.readLine().charAt(0);
        System.out.print("\n Indique la fecha de creación del ticket (aaaa-mm-dd): ");
        String fechaCreacion = entrada.readLine();

        pendientes.insertar(descripcion, nombreCreador, prioridad, fechaCreacion);
    }

    public static void buscarTicket(ListaTickets resueltos) throws IOException {
        System.out.print("\n Ingrese el ID del ticket: ");
        int id = Integer.parseInt(entrada.readLine());

        NodoLista nodo = resueltos.buscar(id);

        if (nodo != null) System.out.println(nodo.getTicket());
        else System.out.println("El ticket está pendiente.");
    }

    public static void verTicket(ColaTickets pendientes) {
        Ticket ticket = pendientes.verFrente();
        if (ticket != null) System.out.println(ticket);
    }

    public static void resolverTicket(ColaTickets pendientes, ListaTickets resueltos) {

        Ticket ticket = pendientes.remover();

        if (ticket != null) {
            ticket.setFechaResolucion(LocalDate.now());
            resueltos.insertarInicio(ticket);
            System.out.println("Ticket resuelto:");
            System.out.println(ticket);
        }
    }
}