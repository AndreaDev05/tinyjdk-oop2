/* 17-12-2025 */

package it.unive.dais.tinyjdk;

public class ArrayList<T> implements List<T>
{
    private T[] a;
    private int sz;

    public ArrayList()
    {
        // a = (T[]) new Object[100];
        // sz = 0;
        clear(); // possiamo omettere this.clear() e togliamo la parte sopra perché ha la stessa implementazione della clear()
    }

    @Override
    public void add(T o) 
    {
        if(sz >= a.length)
        {
            T[] newa = (T[]) new Object[a.length * 2];
            System.arraycopy(a, 0, newa, 0, a.length);
            a = newa;  
        }
        a[sz++] = o;
    }

    @Override
    public boolean contains(T t) 
    {
        for(int i = 0; i < size(); i++)
            if (a[i].equals(t)) /* utilizziamo .equals() e non == per permettere di utilizzare il metodo di confronto specifico
                                del tipo generico (se presente altrimenti il metodo standard equivale a ==) */
                return true;
        return false;
    }

    @Override
    public int size() 
    {
        return sz;
    }

    @Override
    public void remove(T o)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'remove'");
    }

    @Override
    public void clear() 
    {
        a = (T[]) new Object[100];
        sz = 0;
    }

    /*

        Possiamo eliminarlo perché lo abbiamo implementato di default sul file dell'interfaccia

    @Override
    public boolean isEmpty() 
    {
        return size() == 0; // usiamo size() e non sz perché facendo così modifichiamo il minimo possibile
    }
    */


    // come iteratore usa l'implementazione di default perchè è gia l'implementazione più ottimizzata
    // da usare in questa struttura dati

    @Override
    public T get(int i) //throws IndexOutOfBoundsException // eccezione Checked
    {
        if(i >= 0 && i < sz)
        {
            return a[i];
        }
        //throw new IndexOutOfBoundsException(); // eccezione Unchecked
        throw new RuntimeException(); // Padre di tutte le eccezioni(?)
    }

    @Override
    public void set(int index, T element) 
    {
        if( index >= 0 && index < sz)
        {
            a[index] = element;
        }
        //throw new IndexOutOfBoundsException(); // eccezione Unchecked
        throw new RuntimeException(); // Padre di tutte le eccezioni(?)
    }
}
