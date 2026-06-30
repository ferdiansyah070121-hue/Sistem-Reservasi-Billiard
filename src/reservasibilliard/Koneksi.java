package reservasibilliard;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection koneksi;
    
    public static Connection getKoneksi() {
        // Mengecek apakah koneksi belum ada
        if (koneksi == null) {
            try {
                // Sesuaikan nama database di bagian akhir URL
                String url = "jdbc:mysql://localhost:3306/db_reservasi_billiard";
                String user = "root"; // Username default XAMPP
                String password = ""; // Password default XAMPP (dikosongkan)
                
                // Mendaftarkan driver dan melakukan koneksi
                DriverManager.registerDriver(new com.mysql.jdbc.Driver());
                koneksi = DriverManager.getConnection(url, user, password);
                
                System.out.println("Koneksi Database Berhasil!");
            } catch (SQLException e) {
                System.out.println("Koneksi Database Gagal: " + e.getMessage());
            }
        }
        return koneksi;
    }
    
    // Method ini kita buat khusus untuk ngetes koneksinya jalan atau tidak
    public static void main(String[] args) {
        getKoneksi();
    }
}