class main {

// 1. main menjadi kelas utama karena disana tempat untuk menjalankan semua proses dari anak class yaitu motor dan mobil, motor dan mobil menjadi class turunan karena mereka memiliki atribut sama tetapi ada perbedaan di antaranya seperti class mobil memiliki data tambahan = jumlahPintu dan tipeTransmisi, sedangkan motor memiliki data tambahan = jenisMesin dan kapasitasTangki
// 2.  class induk = nomorPolisi, merek, tahunProduksi, statusService
//     class turunan = jumlahPintu dan tipeTransmisi untuk mobil, jenisMesin dan kapasitasTanki untuk motor.
//     method      = tampikanData(), statusServis()
// 3. dengan cara memberikan penamaan yang sama dengan method yang digunakan, menambahkan this pada constructor seperti this.jenisMesin = jenisMesin, dan pada method harus ada return untuk mengembalikan nilai.
// 4. dengan menjadikan atribut berstatus private, lalu melakukan eksekusi dengan setter untuk mengubah data kita dan getter untuk menampilkan data kita.
// 5. karena pada mobil dan motor memiliki kesamaan atribut yang membuat inharitage cocok untuk digunakan pada projek kali ini, akan tetapi motor dan mobil juga memiliki beberapa perbedaan seperti adanya jumlahPintu dan tipeTransmisi pada mobil dan jenisMesin dan kapasitasTangki pada motor.
// 6. berikut adalah contoh dari minimal 1 objeknya :

    public mobil(String nomorPolisi, String merek, string tahunProduksi, String statusServis, int jumlahPintu, String tipeTransmisi) {
        super(tahunProduksi, nomorPolisi, merek);
        this.tipeTransmisi = tipeTransmisi;
        this.jumlahPintu = jumlahPintu;
    }

}