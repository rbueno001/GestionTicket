import java.util.ArrayList;

public class ColaTickets {

    // Atributos
    private ArrayList<Ticket> colaTickets;


    // Métodos
    // Constructor
    public ColaTickets() {
        this.colaTickets = new ArrayList<>();
    }

    // Operaciones
    private boolean estaVacia() {
        return colaTickets.isEmpty();
    }

    public void insertar(String descripcion, String nombreCreador, char prioridad, String fechaCreacion) {
        Ticket ticket = new Ticket(descripcion, nombreCreador, prioridad, fechaCreacion);
        int i;
        for (i = 0; i < colaTickets.size(); i++) {
            if (ticket.getPrioridad() < colaTickets.get(i).getPrioridad()) break;
        }
        colaTickets.add(i, ticket);
    }

    public Ticket remover() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.\n");
            return null;
        }

        return colaTickets.remove(0);
    }

    public Ticket verFrente() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.\n");
            return null;
        }

        return colaTickets.get(0);
    }

}