import java.util.ArrayList;

public class ArrayVsArrayList {

    public static void main(String[] args) {

        String[] kendaraanArray = {"Motor", "Mobil", "Bus"};

        System.out.println("=== Array ===");
        for (String k : kendaraanArray) {
            System.out.println(k);
        }

        ArrayList<String> kendaraanList = new ArrayList<>();

        kendaraanList.add("Motor");
        kendaraanList.add("Mobil");
        kendaraanList.add("Bus");

        System.out.println("\nArrayList sebelum dihapus: " + kendaraanList);

        kendaraanList.remove("Mobil");

        System.out.println("ArrayList setelah dihapus: " + kendaraanList);
    }
}