public class Day99 {
    public static boolean cekPrima(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int batas = 20;
        for (int i = 1; i <= batas; i++) {
            if (cekPrima(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
