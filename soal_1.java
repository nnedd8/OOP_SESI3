import java.util.Scanner;

public class ArrayTraditionalApp {
    static String[] data = new String[100]; // kapasitas max 100
    static int size = 0;

    // Tambah Data
    public static void addData(String value) {
        data[size] = value;
        size++;
    }

    // Tampilkan Data
    public static void showData() {
        if (size == 0) {
            System.out.println("Data kosong.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
    }

    // Hapus Data
    public static void deleteData(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Index tidak valid.");
            return;
        }
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nMenu Array Tradisional:");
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
