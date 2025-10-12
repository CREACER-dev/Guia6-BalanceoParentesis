package cola;

public class Nodo<T> {
    
    T dato;
    Nodo<T> refSiguiente;
    
    /**
     * 
     * @param dato 
     */
    public Nodo(T dato) {
        this.dato = dato;
        this.refSiguiente = null;
    }
}
