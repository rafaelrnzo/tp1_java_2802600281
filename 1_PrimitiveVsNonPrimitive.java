public class PrimitiveVsNonPrimitive {

    public static void main(String[] args) {

        // Primitive data types
        int umur = 21;
        double tinggi = 170.5;
        char jenisKelamin = 'L';
        boolean mahasiswa = true;

        System.out.println("=== Primitive Data Types ===");
        System.out.println("Umur: " + umur);
        System.out.println("Tinggi: " + tinggi);
        System.out.println("Jenis Kelamin: " + jenisKelamin);
        System.out.println("Mahasiswa: " + mahasiswa);

        // Non primitive (String)
        String nama = "Rafael";
        String jurusan = "Computer Science";

        System.out.println("\n=== Non Primitive Data Type ===");
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("Jumlah karakter nama: " + nama.length());
    }
}