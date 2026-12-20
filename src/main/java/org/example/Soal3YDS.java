// Mengelompokkan kelas ke dalam package org.example sesuai struktur folder Maven saat ini
package org.example;

// Mendeklarasikan kelas utama dengan nama Soal3 sesuai nama file
public class Soal3YDS {
    // Mendefinisikan method statis untuk menghitung biaya parkir berdasarkan durasi jam
    public static int hitungBiaya(int jam) {
        // Mengembalikan 0 jika durasi parkir tidak positif agar tidak menghasilkan tarif aneh
        if (jam <= 0) {
            // Menghentikan method dan mengirim nilai biaya 0
            return 0;
        }

        // Menetapkan tarif jam pertama sebagai dasar biaya parkir
        int biaya = 3000;
        // Mengecek apakah kendaraan parkir lebih dari satu jam
        if (jam > 1) {
            // Menambahkan tarif Rp2.000 untuk setiap jam setelah jam pertama
            biaya += (jam - 1) * 2000;
        }

        // Mengecek apakah total biaya melebihi batas tarif maksimal harian
        if (biaya > 15000) {
            // Membatasi biaya maksimal sebesar Rp15.000 per hari
            biaya = 15000;
        }

        // Mengembalikan hasil perhitungan biaya parkir ke pemanggil method
        return biaya;
    }

    // Mendefinisikan titik awal eksekusi program Java
    public static void main(String[] args) {
        // Menyimpan lama waktu parkir motor pertama dalam satuan jam
        int jamMotor1 = 1;
        // Menyimpan lama waktu parkir motor kedua dalam satuan jam
        int jamMotor2 = 4;
        // Menyimpan lama waktu parkir motor ketiga dalam satuan jam
        int jamMotor3 = 10;

        // Memanggil method hitungBiaya untuk menghitung tarif motor pertama
        int biayaMotor1 = hitungBiaya(jamMotor1);
        // Memanggil method hitungBiaya untuk menghitung tarif motor kedua
        int biayaMotor2 = hitungBiaya(jamMotor2);
        // Memanggil method hitungBiaya untuk menghitung tarif motor ketiga
        int biayaMotor3 = hitungBiaya(jamMotor3);

        // Menjumlahkan seluruh biaya parkir untuk memperoleh total pendapatan
        int totalPendapatan = biayaMotor1 + biayaMotor2 + biayaMotor3;

        // Menampilkan rincian biaya parkir motor pertama
        System.out.println("Motor 1 (" + jamMotor1 + " jam)  : Rp" + biayaMotor1);
        // Menampilkan rincian biaya parkir motor kedua
        System.out.println("Motor 2 (" + jamMotor2 + " jam)  : Rp" + biayaMotor2);
        // Menampilkan rincian biaya parkir motor ketiga
        System.out.println("Motor 3 (" + jamMotor3 + " jam) : Rp" + biayaMotor3);
        // Menampilkan total pendapatan parkir dari ketiga motor
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}