public static String invertirIterativo(String s) {
    char[] caracteres = s.toCharArray();
    int inicio = 0;
    int fin = s.length() - 1;

    while (inicio < fin) {
        // Intercambio
        char temp = caracteres[inicio];
        caracteres[inicio] = caracteres[fin];
        caracteres[fin] = temp;

        inicio++;
        fin--;
    }
    return new String(caracteres);
}

void main() {
}