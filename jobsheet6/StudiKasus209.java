import java.util.Locale;
import java.util.Scanner;

public class StudiKasus209 {
    private static final int JUMLAH_DOKUMEN_WAJIB = 4;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Validasi Penghargaan Prestasi Mahasiswa ===");
        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();

        System.out.print("Masukkan jenis kegiatan (BELMAWA, BAKORMA, Mandiri, PKM, Lainnya): ");
        String kegiatan = input.nextLine().trim().toUpperCase(Locale.ROOT);

        boolean memenuhiSyarat = false;
        String alasan = "Jenis kegiatan tidak dikenal.";

        if (kegiatan.equals("BELMAWA")
                || kegiatan.equals("BAKORMA")
                || kegiatan.equals("MANDIRI")) {
            System.out.print("Masukkan peringkat juara (1, 2, atau 3): ");
            int peringkat = input.nextInt();

            if (peringkat >= 1 && peringkat <= 3) {
                if (periksaDokumen(input)) {
                    memenuhiSyarat = true;
                    alasan = "Peringkat memenuhi syarat dan semua dokumen sudah diunggah.";
                } else {
                    alasan = "Dokumen persyaratan belum lengkap.";
                }
            } else {
                alasan = "Tidak memenuhi syarat karena peringkat harus 1, 2, atau 3.";
            }
        } else if (kegiatan.equals("PKM")) {
            System.out.print("Apakah proposal PKM mendapatkan pendanaan? (1 = ya, 0 = tidak): ");
            int didanai = input.nextInt();

            if (didanai == 1) {
                if (periksaDokumen(input)) {
                    memenuhiSyarat = true;
                    alasan = "Proposal PKM didanai dan semua dokumen sudah diunggah.";
                } else {
                    alasan = "Dokumen persyaratan belum lengkap.";
                }
            } else if (didanai == 0) {
                alasan = "Tidak memenuhi syarat karena proposal PKM tidak didanai.";
            } else {
                alasan = "Pilihan pendanaan tidak valid.";
            }
        } else if (kegiatan.equals("LAINNYA")) {
            alasan = "Kegiatan Lainnya tidak memenuhi syarat.";
        }

        System.out.println();
        System.out.println("Nama mahasiswa: " + nama);
        System.out.println("Status: " + (memenuhiSyarat ? "Memenuhi syarat" : "Tidak memenuhi syarat"));
        System.out.println("Alasan: " + alasan);

        input.close();
    }

    private static boolean periksaDokumen(Scanner input) {
        System.out.println("Dokumen wajib: Assignment Letter, Certificate, Activity Photo, dan Activity Poster.");
        System.out.print("Masukkan jumlah dokumen yang sudah diunggah: ");
        int jumlahDokumen = input.nextInt();

        if (jumlahDokumen >= JUMLAH_DOKUMEN_WAJIB) {
            return true;
        } else if (jumlahDokumen >= 0) {
            int dokumenKurang = JUMLAH_DOKUMEN_WAJIB - jumlahDokumen;
            System.out.println("Dokumen yang masih kurang: " + dokumenKurang);
        } else {
            System.out.println("Jumlah dokumen tidak boleh negatif.");
        }

        return false;
    }
}
