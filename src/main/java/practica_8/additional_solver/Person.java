package practica_8.additional_solver;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Person implements Container<Integer> {
    private final List<Integer> listIds;

    public Person() {
        listIds = new LinkedList<>();
    }

    @Override
    public void add(Integer id) {
        listIds.add(id);
    }

    @Override
    public List<Integer> get() {
        return this.listIds;
    }
}
