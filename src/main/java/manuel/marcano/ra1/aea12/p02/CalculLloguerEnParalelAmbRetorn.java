package manuel.marcano.ra1.aea12.p02;

import java.util.List;
import java.util.concurrent.RecursiveTask;

public class CalculLloguerEnParalelAmbRetorn extends RecursiveTask<Double> {
    private static final int THRESHOLD = 10;
    private List<Immoble> immobles;
    private int start;
    private int end;

    public CalculLloguerEnParalelAmbRetorn(List<Immoble> immobles, int start, int end) {
        this.immobles = immobles;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Double compute() {
        if (end - start <= THRESHOLD) {
            double totalNet = 0;
            for (int i = start; i < end; i++) {
                Immoble immoble = immobles.get(i);
                immoble.calcularIngresNet();
                totalNet += immoble.getIngresNet();
            }
            return totalNet;
        } else {
            int mid = (start + end) / 2;
            CalculLloguerEnParalelAmbRetorn left = new CalculLloguerEnParalelAmbRetorn(immobles, start, mid);
            CalculLloguerEnParalelAmbRetorn right = new CalculLloguerEnParalelAmbRetorn(immobles, mid, end);
            
            // Fork the left task, then join the results
            left.fork();
            Double rightResult = right.compute();
            Double leftResult = left.join();
            
            return leftResult + rightResult;
        }
    }
}
