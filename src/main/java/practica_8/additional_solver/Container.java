package practica_8.additional_solver;

import java.util.List;

public interface Container<T> {
    void add(T item);

    List<T> get();
}
