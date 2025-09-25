import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListApp {
    static ArrayList<String> data = new ArrayList<>();

    // Tambah Data
    public static void addData(String value) {
        data.add(value);
    }

    // Tampilkan Data
    public static void showData() {
        if (data.isEmpty()) {
            System.out.println("Data kosong.");
            return;
        }
        for (int i = 0; i < data.size(); i++) {
            System.out.println((i + 1) + ". " + data.get(i));
        }
    }

    // Hapus Data
    public static void deleteData(int index) {
        if (index < 0 || index >= data.size()) {
            System.out.println("Index tidak valid.");
            return;
        }
        data.remove(index);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nMenu ArrayList:");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Hapus Data");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Masukkan data: ");
                    addData(sc.nextLine());
                }
                case 2 -> showData();
                case 3 -> {
                    System.out.print("Index data yang dihapus (mulai 1): ");
                    deleteData(sc.nextInt() - 1);
                }
                case 4 -> System.exit(0);
            }
        }
    }
}
