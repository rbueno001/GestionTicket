import java.time.LocalDate;

public class Ticket {

    // Atributos
    private static int cantidad = 0; //Caracteriza a la clase en si, no a los tkts sino como colectivo.
    private int id; // Se toma de la cantidad de la clase una vez que se incremente por la creacion de un tkt nuevo.
    private String descripcion;
    private String nombreCreador;
    private char prioridad; // Puede ser numero
    private LocalDate fechaCreacion; // Se define durante la creacion
    private LocalDate fechaResolucion; // se define cuando el tkt sale de la cola

    // Métodos

    // Constructor (procurar que la cantidad incremente y que el id se tome de la cantidad ya incrementada).

    public Ticket(String descripcion, String nombreCreador, char prioridad, String fechaCreacion) {
        cantidad++;
        this.id = cantidad;
        this.descripcion = descripcion;
        this.nombreCreador = nombreCreador;
        this.prioridad = prioridad;
        this.fechaCreacion = LocalDate.parse(fechaCreacion);
        this.fechaResolucion = null;
    }

    // Getters

    public static int getCantidad() {
        return cantidad;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNombreCreador() {
        return nombreCreador;
    }

    public char getPrioridad() {
        return prioridad;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDate getFechaResolucion() {
        return fechaResolucion;
    }

    // Setters (tiene sentido que el id cambie o la fecha de creacion?)

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrioridad(char prioridad) {
        this.prioridad = prioridad;
    }

    public void setFechaResolucion(LocalDate fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public String toString() {
        return "ID: " + id +
                "\nDescripción: " + descripcion +
                "\nCreador: " + nombreCreador +
                "\nPrioridad: " + prioridad +
                "\nFecha creación: " + fechaCreacion +
                "\nFecha resolución: " + fechaResolucion + "\n";
    }
}