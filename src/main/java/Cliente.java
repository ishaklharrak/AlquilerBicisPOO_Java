import java.util.ArrayList;

public class Cliente {
    private String nombre;
    private String dni;
    private ArrayList<Alquiler> alquileres; 

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.alquileres = new ArrayList<>();
    }

    public String getDni() { return dni; }
    public ArrayList<Alquiler> getAlquileres() { return alquileres; }

    public void añadirAlquiler(Alquiler a) {
        this.alquileres.add(a);
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " (DNI: " + dni + ")";
    }
}