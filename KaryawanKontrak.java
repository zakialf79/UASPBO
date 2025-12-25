import java.sql.*; // Wajib ada untuk JDBC

public class KaryawanKontrak extends Karyawan {
    private double upahHarian;
    private int jumlahHariMasuk;

    public KaryawanKontrak(String nama, String idKaryawan, double upahHarian, int jumlahHariMasuk) {
        super(nama, idKaryawan);
        this.upahHarian = upahHarian;
        this.jumlahHariMasuk = jumlahHariMasuk;
    }

    @Override
    public double hitungGaji() {
        return upahHarian * jumlahHariMasuk;
    }

    @Override
    public void simpanKeDatabase() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/uas_pbo_2025", "root", "");
            String sql = "INSERT INTO karyawan (nama, tipe_karyawan, gaji_total, tanggal_input) VALUES (?, ?, ?, NOW())";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, this.nama);
            pstmt.setString(2, "Kontrak");
            pstmt.setDouble(3, this.hitungGaji());
            
            pstmt.executeUpdate();
            System.out.println("Sukses: Data Karyawan Kontrak berhasil disimpan ke Database.");
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error Database: " + e.getMessage());
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("=== INFO KARYAWAN KONTRAK ===");
        System.out.println("Nama : " + this.nama.toUpperCase());
        System.out.println("Total Gaji : Rp " + this.hitungGaji());
    }
}