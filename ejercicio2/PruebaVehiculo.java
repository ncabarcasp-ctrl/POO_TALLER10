package ejercicio2;

public class PruebaVehiculo {
    public static void main(String[] args) {
        Vehiculo miVehiculo = new Vehiculo();
        Vehiculo miBicicleta = new Bicicleta();

        miVehiculo.moverse();
        miBicicleta.moverse();
    }
}