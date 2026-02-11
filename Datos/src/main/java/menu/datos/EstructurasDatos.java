package menu.datos;

class Nodo {

    int dato;
    Nodo siguiente; // Referencia al siguiente objeto en memoria

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

public class EstructurasDatos {

    private Nodo cabeza, tope, frente, fin;

    // --- LISTA ENLAZADA SIMPLE ---
    public void insertarInicio(int d) {
        Nodo nuevo = new Nodo(d);
        nuevo.siguiente = cabeza; // Referencia: el nuevo nodo apunta a lo que antes era el inicio
        cabeza = nuevo;           // El inicio ahora es el nuevo nodo
    }

    public void insertarFinal(int d) {
        Nodo nuevo = new Nodo(d);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        Nodo temp = cabeza;
        while (temp.siguiente != null) {
            temp = temp.siguiente;
        } // Recorrido O(n)
        temp.siguiente = nuevo;
    }

    public void recorrerLista() {
        Nodo temp = cabeza;
        while (temp != null) {
            System.out.print(temp.dato + " -> ");
            temp = temp.siguiente;
        }
        System.out.println("null");
    }

    // --- PILA (LIFO) ---
    public void push(int d) {
        Nodo nuevo = new Nodo(d);
        nuevo.siguiente = tope; // El nuevo elemento se pone "encima" del anterior
        tope = nuevo;
    }

    public int pop() {
        if (tope == null) {
            return -1;
        }
        int d = tope.dato;
        tope = tope.siguiente; // El tope baja al siguiente nodo
        return d;
    }

    public int peek() {
        return (tope != null) ? tope.dato : -1;
    }

    // --- COLA (FIFO) ---
    public void enqueue(int d) {
        Nodo nuevo = new Nodo(d);
        if (fin == null) {
            frente = fin = nuevo;
            return;
        }
        fin.siguiente = nuevo; // El último actual apunta al nuevo "detrás" de él
        fin = nuevo;           // El puntero 'fin' se actualiza al nuevo nodo
    }

    public int dequeue() {
        if (frente == null) {
            return -1;
        }
        int d = frente.dato;
        frente = frente.siguiente; // El frente avanza, "abandonando" el primer nodo
        if (frente == null) {
            fin = null;
        }
        return d;
    }

    public int verFrente() {
        return (frente != null) ? frente.dato : -1;
    }
}
