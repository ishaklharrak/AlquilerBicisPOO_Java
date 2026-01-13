import java.util.Scanner;
import java.util.ArrayList;

public class AlquilerBicis {
    private Empleado empleado;
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Bicicleta> bicicletas = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        AlquilerBicis app = new AlquilerBicis();
        app.iniciar();
    }

    public void iniciar() {
        System.out.println("--- Inicio de Sesión ---");
        System.out.print("Nombre empleado: ");
        String nom = sc.nextLine();
        System.out.print("Apellido empleado: ");
        String ape = sc.nextLine();
        this.empleado = new Empleado(nom, ape);
        System.out.println("Bienvenido/a " + empleado.toString()); 
        mostrarMenu();
    }

    public void mostrarMenu() {
        int opcion = 0;
        do {
            System.out.println("\n--- MENÚ DE GESTIÓN ---");
            System.out.println("1. Dar de alta bicicleta");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Realizar alquiler");
            System.out.println("4. Mostrar datos cliente");
            System.out.println("5. Finalizar alquiler");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> altaBicicleta();
                case 2 -> altaCliente();
                case 3 -> realizarAlquiler();
                case 4 -> mostrarCliente();
                case 5 -> finalizarAlquiler();
            }
        } while (opcion != 6); 
    }

    private void altaBicicleta() {
        System.out.print("ID Bicicleta: ");
        String id = sc.nextLine();
        System.out.print("Tipo (urbana/montaña/eléctrica): ");
        String tipo = sc.nextLine();
        bicicletas.add(new Bicicleta(id, tipo)); // 
        System.out.println("Bicicleta registrada.");
    }

    private void altaCliente() {
        System.out.print("Nombre cliente: ");
        String nom = sc.nextLine();
        System.out.print("DNI: ");
        String dni = sc.nextLine();
        clientes.add(new Cliente(nom, dni)); 
        System.out.println("Cliente registrado.");
    }

    private void realizarAlquiler() {
        System.out.print("DNI Cliente: ");
        String dni = sc.nextLine();
        System.out.print("ID Bicicleta: ");
        String id = sc.nextLine();

        Cliente c = buscarCliente(dni);
        Bicicleta b = buscarBici(id);

        if (c != null && b != null && b.isDisponible()) {
            System.out.print("Número de horas: ");
            int horas = Integer.parseInt(sc.nextLine());
            Alquiler nuevo = new Alquiler(b, horas);
            c.añadirAlquiler(nuevo);
            b.setDisponible(false); 
            System.out.println("Alquiler realizado con éxito.");
        } else {
            System.out.println("Error: Cliente/Bici no encontrado o no disponible."); 
        }
    }

    private void mostrarCliente() {
        System.out.print("DNI Cliente: ");
        String dni = sc.nextLine();
        Cliente c = buscarCliente(dni);
        if (c != null) {
            System.out.println(c);
            System.out.println("Historial de alquileres:");
            for (Alquiler a : c.getAlquileres()) {
                System.out.println("- " + a);
            }
        } else {
            System.out.println("Cliente no existe.");
        }
    }

    private void finalizarAlquiler() {
        System.out.print("ID Bicicleta a devolver: ");
        String id = sc.nextLine();
        Bicicleta b = buscarBici(id);
        if (b != null) {
            b.setDisponible(true); 
            System.out.println("Bicicleta devuelta y marcada como disponible.");
        } else {
            System.out.println("ID no encontrado.");
        }
    }


    private Cliente buscarCliente(String dni) {
        for (Cliente c : clientes) {
            if (c.getDni().equalsIgnoreCase(dni)) return c;
        }
        return null;
    }

    private Bicicleta buscarBici(String id) {
        for (Bicicleta b : bicicletas) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }
}