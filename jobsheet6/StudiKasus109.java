import java.util.Scanner;

public class StudiKasus109 {
    private static final int HARGA_PER_CANGKIR = 18000;
    private static final int BATAS_DISKON = 100000;
    private static final int PERSENTASE_DISKON = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Kasir Kedai Kopi Senja ===");
        System.out.println("Harga kopi: Rp" + HARGA_PER_CANGKIR + " per cangkir");
        System.out.print("Masukkan jumlah cangkir: ");
        int jumlahCangkir = input.nextInt();

        long subtotal = (long) jumlahCangkir * HARGA_PER_CANGKIR;
        long diskon = 0;

        if (subtotal >= BATAS_DISKON) {
            diskon = subtotal * PERSENTASE_DISKON / 100;
        }

        long totalPembayaran = subtotal - diskon;

        System.out.println("Subtotal: Rp" + subtotal);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total pembayaran: Rp" + totalPembayaran);
        System.out.print("Masukkan jumlah uang yang diterima: Rp");
        long uangDiterima = input.nextLong();

        if (uangDiterima >= totalPembayaran) {
            long kembalian = uangDiterima - totalPembayaran;
            System.out.println("Kembalian: Rp" + kembalian);
        } else {
            long kekurangan = totalPembayaran - uangDiterima;
            System.out.println("Uang kurang: Rp" + kekurangan);
        }

        input.close();
    }
}
