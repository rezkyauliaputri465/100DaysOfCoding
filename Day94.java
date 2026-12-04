public class Day94 {
    public static void cetakPesan(String pesan, int jumlah) {
        for (int i = 0; i < jumlah; i++) {
            System.out.println(pesan);
        }
    }

    public static void main(String[] args) {
        cetakPesan("Belajar Java itu seru!", 3);
    }
}
