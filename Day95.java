public class Day95 {
    public static double tambah(double a, double b) {
        return a + b;
    }

    public static double kurang(double a, double b) {
        return a - b;
    }

    public static double kali(double a, double b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        double x = 28.0;
        double y = 4.0;

        System.out.println("Penjumlahan: " + tambah(x, y));
        System.out.println("Pengurangan: " + kurang(x, y));
        System.out.println("Perkalian: " + kali(x, y));
        System.out.println("Pembagian: " + bagi(x, y));
    }
}
