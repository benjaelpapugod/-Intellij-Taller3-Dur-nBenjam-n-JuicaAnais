import java.util.Random;

public class Caballo implements Runnable {
    private final String nombre;
    private int distanciaRecorrida;
    private final Random random;

    // bandera compartida para controlar al ganador sin problemas
    private static boolean hayGanador = false;
    private static final Object lock = new Object();

    public Caballo(String nombre) {
        this.nombre = nombre;
        this.distanciaRecorrida = 0; // parte en 0 metros
        this.random = new Random();
    }

    @Override
    public void run() {
        // el ciclo sigue mientras la distancia sea menor a 100 metros
        while (this.distanciaRecorrida < 100) {
            try {
                // avance aleatorio entre 1 y 10 metros
                int avance = random.nextInt(10) + 1;
                this.distanciaRecorrida += avance;

                // para que no se pase de 100 en la consola si el ultimo salto es muy grande
                if (this.distanciaRecorrida > 100) {
                    this.distanciaRecorrida = 100;
                }

                // mostrar el progreso con el nombre del caballo
                System.out.println(nombre + " ha avanzado a " + this.distanciaRecorrida + " metros.");

                // revisar si este hilo fue el primero en llegar a los 100
                synchronized (lock) {
                    if (this.distanciaRecorrida >= 100 && !hayGanador) {
                        hayGanador = true;
                        System.out.println("\n¡" + nombre + " ES EL GANADOR!!\n");
                    }
                }

                // pausar el hilo un momento para simular la carrera
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                System.out.println(nombre + " fue interrumpido.");
                Thread.currentThread().interrupt();
            }
        }
    }
}