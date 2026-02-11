# --- DEFINICIÓN DE LA ESTRUCTURA ---

class Nodo:
    """
    Cada nodo es un contenedor con un dato y una referencia al siguiente.
    Puntero 'siguiente': Almacena la ubicación del próximo objeto.
    """
    def __init__(self, dato):
        self.dato = dato
        self.siguiente = None

class MotorEstructuras:
    def __init__(self):
        self.cabeza = None  # Puntero para Lista
        self.tope = None    # Puntero para Pila
        self.frente = None  # Puntero inicio de Cola
        self.final = None   # Puntero fin de Cola

    # --- LÓGICA DE LISTA ---
    def insertar_lista(self, dato):
        """ Inserción al inicio - Complejidad O(1) """
        nuevo = Nodo(dato)
        nuevo.siguiente = self.cabeza
        self.cabeza = nuevo

    def recorrer_lista(self):
        """ Recorrido completo - Complejidad O(n) """
        actual = self.cabeza
        while actual:
            print(f"[{actual.dato}]", end=" -> ")
            actual = actual.siguiente
        print("None")

    # --- LÓGICA DE PILA (Stack) ---
    def push(self, dato):
        """ Apilar - Complejidad O(1) """
        nuevo = Nodo(dato)
        nuevo.siguiente = self.tope
        self.tope = nuevo

    def pop(self):
        """ Desapilar - Complejidad O(1) """
        if not self.tope: return "Vacía"
        valor = self.tope.dato
        self.tope = self.tope.siguiente
        return valor

    # --- LÓGICA DE COLA (Queue) ---
    def enqueue(self, dato):
        """ Encolar - Complejidad O(1) """
        nuevo = Nodo(dato)
        if not self.final:
            self.frente = self.final = nuevo
        else:
            self.final.siguiente = nuevo
            self.final = nuevo

    def dequeue(self):
        """ Desencolar - Complejidad O(1) """
        if not self.frente: return "Vacía"
        valor = self.frente.dato
        self.frente = self.frente.siguiente
        if not self.frente: self.final = None
        return valor

# --- PRUEBAS DIRECTAS ---

instancia = MotorEstructuras()

print(">>> PROBANDO LISTA ENLAZADA")
instancia.insertar_lista("Nodo_C")
instancia.insertar_lista("Nodo_B")
instancia.insertar_lista("Nodo_A")
instancia.recorrer_lista() # Resultado: Nodo_A -> Nodo_B -> Nodo_C

print("\n>>> PROBANDO PILA (El último en entrar es el primero en salir)")
instancia.push(1)
instancia.push(2)
instancia.push(3)
print("Pop:", instancia.pop()) # Sale el 3
print("Pop:", instancia.pop()) # Sale el 2

print("\n>>> PROBANDO COLA (El primero en entrar es el primero en salir)")
instancia.enqueue("Paciente 1")
instancia.enqueue("Paciente 2")
instancia.enqueue("Paciente 3")
print("Atendiendo:", instancia.dequeue()) # Sale Paciente 1
print("Atendiendo:", instancia.dequeue()) # Sale Paciente 2