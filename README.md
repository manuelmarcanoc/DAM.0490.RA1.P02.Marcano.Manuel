# Programació Paral·lela - Tasca RA1

**Autor:** Manuel Marcano
**Mòdul:** 0490 Programació de serveis i processos

## Descripció del Projecte

Aquest projecte demostra l'ús de la programació paral·lela en Java mitjançant la llibreria `java.util.concurrent.ForkJoinPool`. L'objectiu és processar una gran quantitat d'entitats (en aquest cas, objectes de tipus `Immoble`) repartint la càrrega de càlcul entre els diferents nuclis del processador.

S'han implementat dues versions per al tractament en paral·lel:
1. **Sense Retorn (`RecursiveAction`)**: Divideix la llista d'immobles i demana als fils que cridin directament la funció de càlcul, que actualitza l'estat intern (l'ingrés net) de l'objecte.
2. **Amb Retorn (`RecursiveTask`)**: De forma similar divideix la llista i realitza els càlculs, alhora que la mateixa recursivitat va recollint i sumant el resultat per retornar el benefici net total.

## Execució

Per comprovar la correcte funcionalitat:

1. Clonar el repositori.
2. Compilar les classes utilitzant la comanda:
   ```bash
   javac -d bin src/main/java/manuel/marcano/ra1/aea12/p02/*.java
   ```
3. Executar la classe principal:
   ```bash
   java -cp bin manuel.marcano.ra1.aea12.p02.Main
   ```
