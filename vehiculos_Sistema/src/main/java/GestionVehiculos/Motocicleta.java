package GestionVehiculos;

public class Motocicleta  extends Vehiculo implements Combustible, Mantenimiento {
    private int cilindrada;
    private double nivelCombustible;

    public Motocicleta(String marca, String modelo, int anio, int cilindrada, double nivelCombustible) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
        this.nivelCombustible = nivelCombustible;
    }

    public void mover (){

       if (nivelCombustible >0 ){
           System.out.println("La motocicleta " + marca + " " + modelo + " está acelerando con " + cilindrada + " cc.");
       } else {
           System.out.println("La motocicleta " + marca + " " + modelo + " no tiene combustible.");
       }
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles()+ ", Cilindrada: " + cilindrada + " cc, Combustible: " + nivelCombustible + " litros";
    }

    @Override
    public void recargarCombustible() {
        nivelCombustible = 20;
        System.out.println("La motocicleta " + marca + " " + modelo + " ha sido recargada con combustible.");
    }

    @Override
    public double obtenerNivelCombustible() {
        return 0;
    }

    public double ObtenerNivelCombustible() {

        return nivelCombustible;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.println("Cambiando el aceite y refrigerante de su " + marca + " " + modelo);
    }
}
