

public static long factorialCola(int n, long acumulador) {
    if (n <= 1) {
        return acumulador;  // Devolvemos el resultado acumulado
    }
    // Pasamos el resultado parcial: n * lo que llevábamos
    return factorialCola(n - 1, n * acumulador);
}

// Metodo publico que inicia el acumulador en 1
public static long factorialCola(int n) {
    return factorialCola(n, 1);
}

void main() {
}

/*

¿Por qué en Java sigue sin optimizarse el stack?
En algunos lenguajes funcionales (como Haskell, Scala, etc), el compilador detecta que la llamada recursiva es lo último
que hace la función (está "en la cola") y reutiliza el mismo marco de pila en lugar de crear uno nuevo. Pero Java
NO hace optimización de recursión de cola (Tail Call Optimization - TCO). Esto significa que aunque escribamos la
versión de cola, Java igual crea n marcos de pila. No evitamos el StackOverflowError para n grande.

¿Por qué importa escribirla así entonces?
    1. Es conceptualmente más clara (el estado viaja en los parámetros, no queda pendiente)
    2. Si en el futuro Java implementa TCO (o transpilas a otro lenguaje), tu código se beneficiaría automáticamente
    3. Demuestra que entiendes la diferencia entre estado pendiente vs. estado pasado

 */