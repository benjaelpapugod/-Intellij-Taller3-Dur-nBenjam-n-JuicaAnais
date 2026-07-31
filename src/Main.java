public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO SIMULACIÓN DEL CLUB HÍPICO ===\n");

        // instanciar las 4 lineas de ejecucion independientes
        Thread caballo1 = new Thread(new Caballo("Caballo 1 (Carril A)"));
        Thread caballo2 = new Thread(new Caballo("Caballo 2 (Carril B)"));
        Thread caballo3 = new Thread(new Caballo("Caballo 3 (Carril C)"));
        Thread caballo4 = new Thread(new Caballo("Caballo 4 (Carril D)"));

        // inicializar los hilos de forma simultanea usando .start()
        caballo1.start();
        caballo2.start();
        caballo3.start();
        caballo4.start();

        try {
            // garantizar la sincronizacion final con .join()
            caballo1.join();
            caballo2.join();
            caballo3.join();
            caballo4.join();
        } catch (InterruptedException e) {
            System.out.println("El hilo principal fue interrumpido.");
        }

        // ningun mensaje de cierre sale antes de que todos crucen la meta
        System.out.println("\n=============================================");
        System.out.println(" Todos los competidores han cruzado la meta. Fin de la carrera. ");
        System.out.println("=============================================");
    }
}