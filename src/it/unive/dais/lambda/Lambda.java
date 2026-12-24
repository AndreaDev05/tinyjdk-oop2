package it.unive.dais.lambda;

import it.unive.dais.tinyjdk.ArrayList;
import it.unive.dais.tinyjdk.Iterable;
import it.unive.dais.tinyjdk.Iterator;
import it.unive.dais.tinyjdk.List;

/** Higher-order functions: they receive other functions as parameters. */
public class Lambda {

    /** Has an input and an output. */
    @FunctionalInterface
    public interface Function<T, R> {
        R apply(T t);
    }

    /** Has an input but no output. */
    @FunctionalInterface
    public interface Consumer<T> {
        void accept(T t);
    }

    /** Has an output but no input. */
    @FunctionalInterface
    public interface Supplier<T> {
        T get();
    }

    private Lambda() {
    }

    /** Runs the function on every element. */
    public static <T> void iter(Iterable<T> c, Consumer<T> f) {
        Iterator<T> it = c.iterator();
        while (it.hasNext()) {
            f.accept(it.next());
        }
    }

    /** Returns a new list with the result of the function for every element. */
    public static <A, B> List<B> map(Iterable<A> c, Function<A, B> f) {
        List<B> result = new ArrayList<>();
        iter(c, e -> result.add(f.apply(e)));
        return result;
    }

    /** Returns a new list with only the elements for which the function is true. */
    public static <T> List<T> filter(Iterable<T> c, Function<T, Boolean> f) {
        List<T> result = new ArrayList<>();
        iter(c, e -> {
            if (f.apply(e)) {
                result.add(e);
            }
        });
        return result;
    }

    /** Returns a new list with n elements created by the function. */
    public static <T> List<T> generate(int n, Supplier<T> f) {
        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(f.get());
        }
        return result;
    }
}
