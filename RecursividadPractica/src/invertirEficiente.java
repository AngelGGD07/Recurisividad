public static String invertirEficiente(String s) {
    // Convertimos a array para poder modificar (los arrays sí son mutables)
    char[] caracteres = s.toCharArray();
    invertirRecursivo(caracteres, 0, s.length() - 1);
    return new String(caracteres);
}

private static void invertirRecursivo(char[] arr, int inicio, int fin) {
    // Caso base: índices se cruzan o son iguales
    if (inicio >= fin) {
        return;
    }

    // Intercambiamos los extremos
    char temp = arr[inicio];
    arr[inicio] = arr[fin];
    arr[fin] = temp;

    // Llamada recursiva con los índices movidos hacia el centro
    invertirRecursivo(arr, inicio + 1, fin - 1);
}

void main() {
}