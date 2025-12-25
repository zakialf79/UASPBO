public abstract class Karyawan implements DatabaseAction {
    // Encapsulation: protected agar bisa diakses child class
    protected String nama;
    protected String idKaryawan;
    
    public Karyawan(String nama, String idKaryawan) {
        this.nama = nama;
        this.idKaryawan = idKaryawan;
    }

    // Abstract method
    public abstract double hitungGaji();
    
    public String getNama() {
        return nama;
    }
}