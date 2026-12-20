// Mengelompokkan kelas ke dalam package org.example sesuai struktur folder Maven saat ini
package org.example;

// Mengimpor kelas Scanner agar program dapat membaca input angka dari keyboard pengguna
import java.util.Scanner;

// Mendeklarasikan kelas utama dengan nama Soal1 sesuai nama file
public class Soal1YDS {
    // Mendefinisikan titik awal eksekusi program Java
    public static void main(String[] args) {
        // Membuat objek Scanner baru untuk mengambil input dari aliran masukan standar (System.in)
        Scanner input = new Scanner(System.in);

        // Menyimpan harga satuan satu gelas kopi sebagai konstanta agar nilainya tidak berubah
        final int HARGA_KOPI = 5000;
        // Menyimpan harga satuan satu gelas teh sebagai konstanta agar nilainya tidak berubah
        final int HARGA_TEH = 3000;
        // Menetapkan batas minimal belanja untuk memperoleh potongan harga sebesar 10%
        final int BATAS_DISKON = 50000;

        // Menampilkan teks panduan agar pengguna memasukkan jumlah kopi yang dibeli
        System.out.print("Jumlah kopi : ");
        // Membaca input bilangan bulat untuk jumlah gelas kopi
        int jumlahKopi = input.nextInt();

        // Menampilkan teks panduan agar pengguna memasukkan jumlah teh yang dibeli
        System.out.print("Jumlah teh  : ");
        // Membaca input bilangan bulat untuk jumlah gelas teh
        int jumlahTeh = input.nextInt();

        // Memastikan jumlah pembelian tidak bernilai negatif agar perhitungan tetap valid
        if (jumlahKopi < 0 || jumlahTeh < 0) {
            // Memberi tahu pengguna bahwa jumlah barang yang dimasukkan tidak valid
            System.out.println("Jumlah pembelian tidak boleh negatif.");
            // Menutup objek Scanner untuk membebaskan sumber daya sistem
            input.close();
            // Menghentikan eksekusi program lebih awal karena input tidak valid
            return;
        }

        // Menghitung total harga awal dari penjumlahan subtotal kopi dan subtotal teh
        int totalHarga = (HARGA_KOPI * jumlahKopi) + (HARGA_TEH * jumlahTeh);

        // Menyiapkan variabel diskon dengan nilai awal 0 jika pembeli tidak memenuhi syarat
        int diskon = 0;
        // Mengecek apakah total belanja sudah mencapai atau melebihi batas minimal diskon
        if (totalHarga >= BATAS_DISKON) {
            // Menghitung besar diskon 10% dari total harga menggunakan pembagian bilangan bulat
            diskon = totalHarga * 10 / 100;
        }

        // Menghitung nominal akhir yang harus dibayar setelah dikurangi diskon
        int totalBayar = totalHarga - diskon;

        // Menampilkan total harga sebelum dipotong diskon
        System.out.println("Total harga : Rp" + totalHarga);
        // Menampilkan nominal potongan harga yang diperoleh pembeli
        System.out.println("Diskon      : Rp" + diskon);
        // Menampilkan total akhir yang harus dibayarkan pembeli
        System.out.println("Total bayar : Rp" + totalBayar);

        // Menutup objek Scanner setelah semua proses pembacaan input selesai
        input.close();
    }
}