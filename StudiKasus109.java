import java.util.Scanner;

public class StudiKasus109 {
    private static final int HARGA_PER_CANGKIR = 18000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Kasir Kedai Kopi Senja ===");
        System.out.println("Harga kopi: Rp" + HARGA_PER_CANGKIR + " per cangkir");
        System.out.print("Masukkan jumlah cangkir: ");
        int jumlahCangkir = input.nextInt();

        input.close();
    }
}
