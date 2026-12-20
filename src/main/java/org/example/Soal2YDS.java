// Mengelompokkan kelas ke dalam package org.example sesuai struktur folder Maven saat ini
package org.example;

// Mendeklarasikan kelas utama dengan nama Soal2 sesuai nama file
public class Soal2YDS {
    // Mendefinisikan titik awal eksekusi program Java
    public static void main(String[] args) {
        // Menyimpan kelima nilai kuis Andi dalam sebuah array bilangan bulat
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Menyiapkan variabel penampung total seluruh nilai dengan nilai awal 0
        int totalNilai = 0;
        // Menginisialisasi nilai tertinggi sementara menggunakan elemen pertama array
        int nilaiTertinggi = nilaiKuis[0];
        // Menginisialisasi nilai terendah sementara menggunakan elemen pertama array
        int nilaiTerendah = nilaiKuis[0];

        // Menelusuri setiap elemen array dari indeks 0 sampai indeks terakhir
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Menambahkan nilai kuis pada indeks saat ini ke dalam total akumulasi
            totalNilai += nilaiKuis[i];

            // Memeriksa apakah nilai saat ini lebih besar dari nilai tertinggi sementara
            if (nilaiKuis[i] > nilaiTertinggi) {
                // Memperbarui nilai tertinggi dengan nilai yang baru ditemukan
                nilaiTertinggi = nilaiKuis[i];
            }

            // Memeriksa apakah nilai saat ini lebih kecil dari nilai terendah sementara
            if (nilaiKuis[i] < nilaiTerendah) {
                // Memperbarui nilai terendah dengan nilai yang baru ditemukan
                nilaiTerendah = nilaiKuis[i];
            }
        }

        // Menghitung rata-rata dalam tipe double agar hasil desimalnya tidak terpotong
        double rataRata = (double) totalNilai / nilaiKuis.length;

        // Menentukan status kelulusan berdasarkan ambang batas rata-rata minimal 70
        String status;
        // Mengecek apakah nilai rata-rata sudah memenuhi syarat lulus
        if (rataRata >= 70) {
            // Menetapkan status Lulus jika rata-rata minimal 70
            status = "Lulus";
        } else {
            // Menetapkan status Remedial jika rata-rata kurang dari 70
            status = "Remedial";
        }

        // Menampilkan nilai rata-rata hasil perhitungan
        System.out.println("Rata-rata      : " + rataRata);
        // Menampilkan nilai kuis tertinggi dari array
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);
        // Menampilkan nilai kuis terendah dari array
        System.out.println("Nilai terendah : " + nilaiTerendah);
        // Menampilkan status kelulusan Andi
        System.out.println("Status         : " + status);
    }
}