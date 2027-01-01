package practica_8.additional_solver;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class NumberBox<T extends Number> {
    private final List<T> list;

    public NumberBox(List<T> list) {
        this.list = list;
    }

    public double getSum() {
        double sum = 0;
        for (T t : list) {
            sum += t.doubleValue();
        }

        return sum;
    }
}
