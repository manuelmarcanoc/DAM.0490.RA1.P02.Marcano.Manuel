package manuel.marcano.ra1.aea12.p02;

import java.util.List;
import java.util.concurrent.RecursiveAction;

public class CalculLloguerEnParalelSenseRetorn extends RecursiveAction {
    private static final int THRESHOLD = 10;
    private List<Immoble> immobles;
    private int start;
    private int end;

    public CalculLloguerEnParalelSenseRetorn(List<Immoble> immobles, int start, int end) {
        this.immobles = immobles;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        if (end - start <= THRESHOLD) {
            for (int i = start; i < end; i++) {
                immobles.get(i).calcularIngresNet();
            }
        } else {
            int mid = (start + end) / 2;
            CalculLloguerEnParalelSenseRetorn left = new CalculLloguerEnParalelSenseRetorn(immobles, start, mid);
            CalculLloguerEnParalelSenseRetorn right = new CalculLloguerEnParalelSenseRetorn(immobles, mid, end);
            invokeAll(left, right);
        }
    }
}
