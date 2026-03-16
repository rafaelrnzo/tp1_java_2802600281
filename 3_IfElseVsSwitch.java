public class IfElseVsSwitch {

    public static void main(String[] args) {
        String kendaraan = "motor";

        System.out.println("=== Menggunakan IF ELSE ===");

        if (kendaraan.equalsIgnoreCase("motor")) {
            System.out.println("Jenis kendaraan adalah Motor");
        } else if (kendaraan.equalsIgnoreCase("mobil")) {
            System.out.println("Jenis kendaraan adalah Mobil");
        } else {
            System.out.println("Jenis kendaraan lainnya");
        }

        System.out.println("\n=== Menggunakan SWITCH CASE ===");

        switch (kendaraan.toLowerCase()) {
            case "motor":
                System.out.println("Jenis kendaraan adalah Motor");
                break;

            case "mobil":
                System.out.println("Jenis kendaraan adalah Mobil");
                break;

            default:
                System.out.println("Jenis kendaraan lainnya");
        }
    }
}