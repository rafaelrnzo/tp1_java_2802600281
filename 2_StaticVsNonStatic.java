class Mahasiswa {

    String nama;

    void tampilkanNama() {
        System.out.println("Nama mahasiswa: " + nama);
    }

    static void infoProgram() {
        System.out.println("Ini adalah contoh static method");
    }
}

public class StaticVsNonStatic {
    public static void main(String[] args) {

        Mahasiswa.infoProgram();

        Mahasiswa mhs = new Mahasiswa();
        mhs.nama = "Rafael";
        mhs.tampilkanNama();
    }
}