public class Alquiler {
    private Bicicleta bicicleta;
    private int horas;
    private double precio;

    public Alquiler(Bicicleta bicicleta, int horas) {
        this.bicicleta = bicicleta;
        this.horas = horas;

        this.precio = horas * 5.0; 
    }

    @Override
    public String toString() {
        return "Alquiler{" + "bicicleta=" + bicicleta + ", horas=" + horas + ", precio=" + precio + '}';
    }


}