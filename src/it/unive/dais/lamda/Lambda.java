package it.unive.dais.lamda;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class Lambda {

    // -----------------------------------------
    // si puo "passare del codice" a una funzione passando un interfaccia con una funzione, quella funzione che implemento e il codice che gli passo come parametro


    // funzione (coerente con la def. matematica) che ha un input e un output
    // HA INPOUT HA OUTPOUT
    @FunctionalInterface
    interface Function<T, R> {
        R apply(T t);
    }

    // funzione (non matematica) che ha input ma non output
    // HA INPOUT NO OUTPOUT
    @FunctionalInterface
    interface Consumer<T>{
        void accept(T e);
    }

    // funzione che è senza input ma no output, es un metodo costrutte: produce qualcosa dal nulla
    // NO INPOUT SI OUTPOUT
    @FunctionalInterface
    interface Supplier<T>
    {
        T get();
    }

    //funzione che non ha input e non ha output
    // NO INPOUT NO OUTPOUT
    @FunctionalInterface
    interface Runnable {
        void run();
    }

    // funzione di ordine superiore -> funzione che ha come parametro un altra funzione (consumer)
    public static <T> void iter(Collection<T> c, Consumer<T> v  ) {
        for (T e : c) {
            v.accept(e);
        }
    }

    public static <A, B>  List<B> map(Collection<A> list, Function<A, B> f) {
        List<B> result = new ArrayList<>();
        for (A a : list) {
            result.add(f.apply(a));
        }
        return result;
    }


    // funzione filtro che ritorna una collection grande o uguale o più piccola di quella passata come parametro
    public static <T> List<T> filter(Collection<T> c, Function<T, Boolean> f) {
        List<T> result = new ArrayList<>();
        // itera tutta la collection, applica la funzione e se ritorna true tengo l'elemeto iterato nell'array che ritornerò
        for (T e : c) {
            if(f.apply(e))
                result.add(e);
        }
        return result;
    }

    // funzione generate che genera n elementi nella lista
    // supplier ritorna qualcoas che ha generato, senza che tu gli passi nulla
    public static <T> List<T> generate(int n, Supplier<T> f) {

        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            T t = f.get();
            result.add(t);
        }
        return result;
    }


    public static void main(String[] args) {

        // uso la funzione consumer per ricevere qualcosa in input e fare qualcosa senza dare output (duplico il contenuto)
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        iter(list, new Consumer<>() {
            @Override
            public void accept(Integer e) {
                list.add(e);
            }
        });

        // uso la funzione map per ricevere qualcosa in input fare qualcosa e dare qualcosa in output (do una lista di stringhe e ritorno una di interi che sono le stringhe trasformate))
        List<String> list2 = new ArrayList<>();
        list2.add("1");
        list2.add("2");
        list2.add("3");
        list2.add("4");

        // MOLTA VERBOSITA devo fare un anonymous class molto verbosa
        List<Integer> u = map(list2, new Function<String, Integer>() {
            @Override
            public Integer apply(String e) {
                return Integer.valueOf(e);
            }
        });

        // le lambda permettono ti togliere questa verbosità da java per fare queste cose
        // le lamnda in java sono una convenienza sintattica per scrivere in maniera molto breve un anonymous class di un interfaccia function con un metodo solo e un campo solo
        // esiste anche una annotazione apposta per queste interfaccie ovvero @functionInterface (non necessaria, le riconosce lo stesso)
        // INOLTRE le lamda ignorano il nome del parametro passato dell'interfaccia apply: non devo chiamarlo per forza è posso chiamarlo anche pippo
        // questo perchè quando non cerano le lambda ogni uno faceva la propria interfaccia e anoymous calss con nomi diversi
        // per far evitare che tutti si dovessero adattare al nome "apply" della jdk, la lambda ingora il nome del parametro passato come input
        List<Integer> u2 = map(list2,  pippo -> Integer.valueOf(pippo));
        System.out.println(u);
        System.out.println(u2);
        // questa riga di codice quindi evita di usare tutta la verbosità della anonymous class scritta sopra e ottenere lo stesso risultato
        // con molta più flessibilità

        // se ho una breve esrpesisone non serve che intido il return o aprire graffe
        List<Integer> u3 = map(list, numero -> numero+1);

        // se ho un espresisone complicata da fare apro le graffe e suo un return
        List<Integer> u4 = map(list, numero -> {
            int a = numero;
            numero=0;
            numero++;
            numero+=a;
            return numero*numero;});

        // esempio d'uso di una funzione filter: tiene solo i numeri pari della lista passata
        List<Integer> u5 = filter(list, numero -> numero%2==0);

        // tengo solo i numeri pari
        List<Integer> u6 = filter(list, numero -> numero%2==1);

        // tengo solo i numeri diversi da 1
        List<Integer> u7 = filter(list, numero -> {
            if(numero==1)
                return false;
            else
                return true;
        });

        //esempio d'uso di un supplier con generate
        // riempie la lista di integer con 5 numeri casuali
        Random random = new Random();
        List<Integer> u8 = generate(5, () -> random.nextInt(100)); // come si può notare coin le lambda posso usare oggetti che stanno fuori lo scope di essa:
                                                                                // es l'oggetto random che uso dentro la lambda ma che è istanziato fuori da esso
                                                                                // fa tutto java ed è molto potente come cosa

        // riempie la lista con 10 stringhe "ciao"
        List<String> u9 = generate( 10, ()->"ciao");


    }

}
