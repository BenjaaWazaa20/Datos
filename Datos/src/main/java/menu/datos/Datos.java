package menu.datos;

import java.util.Scanner;

public class Datos {

    public static void main(String[] args) {
        EstructurasDatos sistema = new EstructurasDatos();
        Scanner sc = new Scanner(System.in);

        System.out.println("--- PRUEBA DE ESTRUCTURAS DE DATOS ---");

        // 1. PRUEBA DE LISTA ENLAZADA
        System.out.println("\n[1] Probando Lista Enlazada:");
        sistema.insertarInicio(10); // Lista: 10
        sistema.insertarInicio(20); // Lista: 20 -> 10
        sistema.insertarFinal(30);  // Lista: 20 -> 10 -> 30
        System.out.print("Estado de la Lista: ");
        sistema.recorrerLista();

        // 2. PRUEBA DE PILA (STACK)
        System.out.println("\n[2] Probando Pila (Push 50, Push 100):");
        sistema.push(50);
        sistema.push(100);
        System.out.println("Peek (Cima): " + sistema.peek()); // Debería ser 100
        System.out.println("Pop (Extrayendo): " + sistema.pop()); // Sale el 100
        System.out.println("Nuevo Peek: " + sistema.peek()); // Queda el 50

        // 3. PRUEBA DE COLA (QUEUE)
        System.out.println("\n[3] Probando Cola (Enqueue 1, Enqueue 2):");
        sistema.enqueue(1);
        sistema.enqueue(2);
        System.out.println("Frente de la cola: " + sistema.verFrente());
        System.out.println("Dequeue (Saliendo): " + sistema.dequeue()); // Sale el 1 (el primero que entró)
        System.out.println("Nuevo frente: " + sistema.verFrente());
    }
}
