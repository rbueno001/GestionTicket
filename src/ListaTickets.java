public class ListaTickets {
    // Atributos
    private NodoLista primero;

    // Metodos

    // Operaciones

    public void insertarInicio(Ticket ticket) {
        NodoLista nodo = new NodoLista(ticket);
        nodo.setSiguiente(primero);
        primero = nodo;
    }

    public NodoLista buscar(int id) {

        NodoLista actual = primero;

        while (actual != null) {

            if (actual.getTicket().getId() == id) {
                return actual;
            }

            actual = actual.getSiguiente();
        }

        return null;
    }
}