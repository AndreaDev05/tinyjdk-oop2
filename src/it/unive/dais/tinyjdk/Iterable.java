package it.unive.dais.tinyjdk;

/*
    Posso creare una interfaccia con lo stesso nonme di un'interfaccia già esistente
    in java perché ho un package diverso
*/
public interface Iterable<T>
{
    Iterator<T> iterator();

}
