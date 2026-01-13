public class Bicicleta {
    private String id;
    private String tipo; // urbana, montaña, eléctrica [cite: 27]
    private boolean disponible;

    public Bicicleta(String id, String tipo) {
        this.id = id;
        this.tipo = tipo;
        this.disponible = true; // Por defecto está disponible al darla de alta [cite: 28]
    }

    // Getters y Setters 
    public String getId() { return id; }
    public String getTipo() { return tipo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "Bici ID: " + id + " (" + tipo + ") - Estado: " + (disponible ? "Libre" : "Alquilada");
    }
}