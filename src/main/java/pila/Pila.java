package pila;

public class Pila<T> {

    private Nodo<T> primero;
    private int tamanio;

    /**
     * Método constructor vacío
     * 
     */
    public Pila() {
        primero = null;
        tamanio = 0;
    }
    
    /**
     * Método constructor, copia de una pila
     * 
     * @param pila 
     */
    public Pila(Pila pila){
        Pila<T> temp = new Pila<>();
        
        while(!pila.isEmpty()) {
            temp.push((T) pila.pop());
        }
        
        while(!temp.isEmpty()) {
            T dato = temp.pop();
            pila.push(dato);
            this.push((T) dato);
        }
    }

    /**
     * Método para cargar un elemento a la pila
     * 
     * @param dato 
     */
    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.referencia = primero;
        primero = nuevo;
        tamanio++;
    }

    /**
     * Método para 
     * 
     * @return 
     */
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow: La pila está vacía.");
        }
        T dato = primero.dato;
        primero = primero.referencia;
        tamanio--;
        return dato;
    }

    /**
     * 
     * @return 
     */
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow: La pila está vacía.");
        }
        return primero.dato;
    }

    /**
     * 
     * @return 
     */
    public boolean isEmpty() {
        return (primero == null);
    }

    /**
     * 
     * @return 
     */
    public int size() {
        return tamanio;
    }
}
