public class Day96 {
    public static int hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        int sisi = 5;
        int luas = hitungLuas(sisi);
        System.out.println("Luas persegi dengan sisi " + sisi + " adalah: " + luas);
    }
}
