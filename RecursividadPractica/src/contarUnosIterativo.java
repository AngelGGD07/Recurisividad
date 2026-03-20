public static int contarUnosIterativo(int[] a) {
    int contador = 0;
    for (int i = 0; i < a.length; i++) {
        if (a[i] == 1) {
            contador++;
        }
    }
    return contador;
}

void main() {
}