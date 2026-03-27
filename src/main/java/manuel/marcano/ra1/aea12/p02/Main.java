package manuel.marcano.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;

public class Main {
    public static void main(String[] args) {
        // Crear una lista de inmuebles de prueba
        List<Immoble> immobles = new ArrayList<>();
        immobles.add(new Immoble(1, "Carrer de Roger de Ll\u00FAria, 97, Eixample, 08009", "Pis", 1500, 19, 10));
        immobles.add(new Immoble(2, "Barcelona, Passeig de Gr\u00E0cia 45", "Local", 3000, 21, 15));
        immobles.add(new Immoble(3, "Barcelona, Carrer de Balmes 8", "Pis", 1200, 19, 8));
        immobles.add(new Immoble(4, "Barcelona, Rambla de Catalunya 22", "Garatge", 150, 19, 5));
        immobles.add(new Immoble(5, "Barcelona, Carrer d'Arag\u00F3 7", "Local", 2500, 21, 12));

        // Para pruebas m\u00E1s grandes se podr\u00EDa hacer un bucle
        for (int i = 6; i <= 50; i++) {
            immobles.add(new Immoble(i, "Barcelona, Carrer Inventat " + i, i % 3 == 0 ? "Local" : "Pis", 500 + (i * 10), 19, 10));
        }

        System.out.println("--- Prova de CalculLloguerEnParalelSenseRetorn ---");
        ForkJoinPool poolSenseRetorn = new ForkJoinPool();
        CalculLloguerEnParalelSenseRetorn tascaSenseRetorn = new CalculLloguerEnParalelSenseRetorn(immobles, 0,
                immobles.size());
        poolSenseRetorn.invoke(tascaSenseRetorn);
        poolSenseRetorn.shutdown();

        // Mostrar los 5 primeros resultados tras el cálculo
        for (int i = 0; i < 5; i++) {
            System.out.println(immobles.get(i));
        }

        System.out.println("\n--- Prova de CalculLloguerEnParalelAmbRetorn ---");
        // No es necesario reiniciar ingresos porque calcularIngresNet lo sobrescribe.

        ForkJoinPool poolAmbRetorn = new ForkJoinPool();
        CalculLloguerEnParalelAmbRetorn tascaAmbRetorn = new CalculLloguerEnParalelAmbRetorn(immobles, 0,
                immobles.size());
        Double totalNet = poolAmbRetorn.invoke(tascaAmbRetorn);
        poolAmbRetorn.shutdown();

        System.out.println("Total Ingres Net (Suma de tots els immobles): " + totalNet);

        System.out.println("\nProjecte finalitzat correctament per: Manuel Marcano");
    }
}
