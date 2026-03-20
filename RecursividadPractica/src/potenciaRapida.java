public static long potenciaRapida(int x, int n) {
    // Casos base
    if (n == 0) return 1;
    if (n == 1) return x;

    // Si n es par: x^n = (x^(n/2))^2
    if (n % 2 == 0) {
        long mitad = potenciaRapida(x, n / 2);
        return mitad * mitad;  // Una sola multiplicación extra
    }
    // Si n es impar: x^n = x * x^(n-1)
    else {
        return x * potenciaRapida(x, n - 1);
    }
}

void main() {
}