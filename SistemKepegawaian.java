import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class SistemKepegawaian {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Karyawan> listKaryawan = new ArrayList<>();

    public static void main(String[] args) {
        boolean isRunning = true;
        
        Date tanggalSekarang = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("dd MMMM yyyy HH:mm");
        System.out.println("Selamat Datang di HRIS System. Waktu Server: " + formatter.format(tanggalSekarang));

        while (isRunning) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Karyawan Tetap (Create)");
            System.out.println("2. Tambah Karyawan Kontrak (Create)");
            System.out.println("3. Lihat Database (Read)");
            System.out.println("4. Update Nama Karyawan (Update)");
            System.out.println("5. Hapus Data (Delete)");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu [1-6]: ");
            
            int pilihan = 0;
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: Input harus berupa angka!");
                continue; 
            }

            switch (pilihan) {
                case 1: inputKaryawanTetap(); break;
                case 2: inputKaryawanKontrak(); break;
                case 3: lihatDatabase(); break;
                case 4: updateNamaKaryawan(); break;
                case 5: hapusDataDatabase(); break;
                case 6: 
                    isRunning = false; 
                    System.out.println("Program dihentikan. Terima kasih!");
                    break;
                default: System.out.println("Menu tidak tersedia.");
            }
        }
    }

    static void inputKaryawanTetap() {
        System.out.println("\n--- Input Karyawan Tetap ---");
        System.out.print("Nama Lengkap: ");
        String nama = scanner.nextLine();
        System.out.print("ID Karyawan: ");
        String id = scanner.nextLine();
        try {
            System.out.print("Gaji Pokok: ");
            double gapok = Double.parseDouble(scanner.nextLine());
            System.out.print("Tunjangan: ");
            double tunjangan = Double.parseDouble(scanner.nextLine());

            KaryawanTetap kt = new KaryawanTetap(nama, id, gapok, tunjangan);
            listKaryawan.add(kt);
            kt.simpanKeDatabase();
            kt.tampilkanInfo();
        } catch (NumberFormatException e) {
            System.out.println("Gagal: Gaji/Tunjangan harus angka.");
        }
    }

    static void inputKaryawanKontrak() {
        System.out.println("\n--- Input Karyawan Kontrak ---");
        System.out.print("Nama Lengkap: ");
        String nama = scanner.nextLine();
        System.out.print("ID Karyawan: ");
        String id = scanner.nextLine();
        try {
            System.out.print("Upah Harian: ");
            double upah = Double.parseDouble(scanner.nextLine());
            System.out.print("Jumlah Hari Masuk: ");
            int hari = Integer.parseInt(scanner.nextLine());

            KaryawanKontrak kk = new KaryawanKontrak(nama, id, upah, hari);
            listKaryawan.add(kk);
            kk.simpanKeDatabase();
            kk.tampilkanInfo();
        } catch (NumberFormatException e) {
            System.out.println("Gagal: Input upah/hari salah.");
        }
    }

    static void lihatDatabase() {
        System.out.println("\n--- DATA DATABASE (Live Update) ---");
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/uas_pbo_2025", "root", "");
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM karyawan ORDER BY id DESC";
            ResultSet rs = stmt.executeQuery(sql);

            boolean adaData = false;
            while (rs.next()) {
                adaData = true;
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String tipe = rs.getString("tipe_karyawan");
                double gaji = rs.getDouble("gaji_total");
                String tgl = rs.getString("tanggal_input");
                System.out.println(String.format("[%d] %s (%s) - Gaji: Rp %.2f - Tgl: %s", id, nama, tipe, gaji, tgl));
            }
            if (!adaData) System.out.println("Database masih kosong.");
            conn.close();
        } catch (SQLException e) {
            System.out.println("Gagal membaca database: " + e.getMessage());
        }
    }

    static void updateNamaKaryawan() {
        lihatDatabase();
        System.out.println("\n--- UPDATE DATA KARYAWAN ---");
        System.out.print("Masukkan ID Karyawan yang akan diedit namanya: ");
        try {
            int idEdit = Integer.parseInt(scanner.nextLine());
            System.out.print("Masukkan Nama Baru: ");
            String namaBaru = scanner.nextLine();
            
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/uas_pbo_2025", "root", "");
            String sql = "UPDATE karyawan SET nama = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, namaBaru);
            pstmt.setInt(2, idEdit);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) System.out.println("Sukses Update Data.");
            else System.out.println("Gagal: ID tidak ditemukan.");
            conn.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void hapusDataDatabase() {
        lihatDatabase();
        System.out.print("\nMasukkan ID (angka) yang ingin dihapus: ");
        try {
            int idHapus = Integer.parseInt(scanner.nextLine());
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/uas_pbo_2025", "root", "");
            String sql = "DELETE FROM karyawan WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idHapus);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) System.out.println("Sukses Hapus Data.");
            else System.out.println("ID tidak ditemukan.");
            conn.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}