package tugas;

public class Main {

    public static void main(String[] args) {

        // Membuat objek KelasKuliah
        KelasKuliah kelas = new KelasKuliah();

        // Menambahkan minimal 5 mahasiswa
        kelas.tambahMahasiswa(new Mahasiswa("Andi", "231001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "231002", 70));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "231003", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Dina", "231004", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Eko", "231005", 45));

        // Array mata kuliah
        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Struktur Data"
        };

        System.out.println("===== DAFTAR MATA KULIAH =====");

        for (String mk : mataKuliah) {
            System.out.println(mk);
        }

        System.out.println();

        // Menampilkan seluruh mahasiswa
        kelas.tampilkanSemua();

        // Menampilkan rata-rata
        System.out.println("Rata-rata Nilai : " + kelas.hitungRataRata());

        // Menampilkan jumlah lulus
        System.out.println("Jumlah Mahasiswa Lulus : " + kelas.jumlahLulus());

        // Menampilkan jumlah data sebelum tambah
        System.out.println("Jumlah Mahasiswa : " + kelas.jumlahMahasiswa());

        // Menambah mahasiswa baru
        kelas.tambahMahasiswa(new Mahasiswa("Fajar", "231006", 80));

        System.out.println();
        System.out.println("Setelah menambah 1 mahasiswa:");

        // Menampilkan jumlah data terbaru
        System.out.println("Jumlah Mahasiswa : " + kelas.jumlahMahasiswa());

        System.out.println();

        // Menampilkan data kembali
        kelas.tampilkanSemua();

    }

}