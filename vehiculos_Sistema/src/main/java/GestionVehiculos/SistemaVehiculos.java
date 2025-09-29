package GestionVehiculos;

// Clase principal para probar el sistema
public class SistemaVehiculos {

    public static void procesarVehiculos(Vehiculo[] vehiculos) {
        for (Vehiculo v : vehiculos) {
            System.out.println("\nProcesando: " + v.getClass().getSimpleName());
            v.mover();
            System.out.println(v.obtenerDetalles());

            if (v instanceof Combustible) {
                Combustible c = (Combustible) v;
                System.out.println("Nivel de combustible: " + c.obtenerNivelCombustible());
                c.recargarCombustible();
                System.out.println("Después de recargar: " + c.obtenerNivelCombustible() + " litros");
            }

            if (v instanceof Mantenimiento) {
                ((Mantenimiento) v).realizarMantenimiento();
            }
        }
    }


    public static void main(String[] args) {
        // Crear instancias de vehículos
        Vehiculo auto = new Automovil("Toyota", "Corolla", 2020, 40.0);
        Vehiculo bici = new Bicicleta("Trek", "Mountain", 2022, 21);
        Vehiculo moto = new Motocicleta("Yamaha","Tenere",2024,700,78.00);

        Vehiculo [] flota = {moto,bici,auto};
        System.out.println("Flota");
        procesarVehiculos(flota);

    }

    /*
        El polimorfismo hace que un sistema sea más fácil de ampliar porque nos permite trabajar con diferentes clases
         de forma uniforme, sin importar sus diferencias internas. Supongamos que tenemos una clase base llamada
         Vehículo con un método mover(), y de ahí salen clases como Carro y Moto. Cada una implementa ese
         método a su manera, pero el programa no necesita saber cómo lo hacen, solo necesita llamarlo.
         Si más adelante quiero agregar un Camión o incluso un Patín eléctrico, lo único que hago es
         crear la nueva clase y darle su propia lógica en mover(), sin tocar el código que ya existía.
         Eso evita errores, mantiene todo ordenado y hace que el sistema no se quede “atascado” cada
         vez que surge un nuevo tipo de objeto.
     */

}
