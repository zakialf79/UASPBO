import java.sql.*; // Wajib ada untuk JDBC

public class KaryawanTetap extends Karyawan {
    private double gajiPokok;
    private double tunjangan;

    public KaryawanTetap(String nama, String idKaryawan, double gajiPokok, double tunjangan) {
        super(nama, idKaryawan); 
        this.gajiPokok = gajiPokok;
        this.tunjangan = tunjangan;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjangan; 
    }

    @Override
    public void simpanKeDatabase() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/uas_pbo_2025", "root", "");
            String sql = "INSERT INTO karyawan (nama, tipe_karyawan, gaji_total, tanggal_input) VALUES (?, ?, ?, NOW())";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, this.nama);
            pstmt.setString(2, "Tetap");
            pstmt.setDouble(3, this.hitungGaji());
            
            pstmt.executeUpdate();
            System.out.println("Sukses: Data Karyawan Tetap berhasil disimpan ke Database.");
            conn.close(); 
        } catch (SQLException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("=== INFO KARYAWAN TETAP ===");
        System.out.println("Nama : " + this.nama.toUpperCase());
        System.out.println("Total Gaji : Rp " + this.hitungGaji());
    }
}