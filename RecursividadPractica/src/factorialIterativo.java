

public static long factorialIterativo(int n) {
    long resultado = 1;  // Empezamos con 1 (caso base)

    for (int i = 2; i <= n; i++) {
        resultado = resultado * i;  // Acumulamos: 1*2, luego *3, luego *4...
    }

    return resultado;
}

void main() {
}

/*

¿Qué costo desaparece al eliminar la recursión?

La pila de llamadas o stack.
En la versión recursiva cada factorial(k) espera a que termine factorial(k-1), por un lado, por el otro el sistema
operativo debe recordar: Quién me llamó? Qué tengo que multiplicar cuando vuelva?" y Si n=10000 , hay 10000 funciones
esperando simultáneamente (puedes tener un StackOverflowError)

En la versión iterativa solo existe una función activa y usamos una variable resultado que cambia de valor, pero no
creamos nuevos marcos de pila ademas, en el espacio O(1) solo la variable resultado y el contador i

*/