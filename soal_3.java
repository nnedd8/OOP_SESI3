import java.util.ArrayList;
import java.util.Scanner;

public class DataApp {
    // --- Array Tradisional ---
    static String[] arrData = new String[100];
    static int arrSize = 0;

    public static void addArray(String value) {
        arrData[arrSize] = value;
        arrSize++;
    }

    public static void showArray() {
        if (arrSize == 0) {
            System.out.println("Data Array kosong.");
            return;
        }
        for (int i = 0; i < arrSize; i++) {
            System.out.println((i + 1) + ". " + arrData[i]);
        }
    }

    public static void deleteArray(int index) {
        if (index < 0 || index >= arrSize) {
            System.out.println("Index tidak valid.");
            return;
        }
        for (int i = index; i < arrSize - 1; i++) {
            arrData[i] = arrData[i + 1];
        }
        arrSize--;
    }

    // --- ArrayList ---
    static ArrayList<String> listData = new ArrayList<>();

    public static void addList(String value) {
        listData.add(value);
    }

    public static void showList() {
        if (listData.isEmpty()) {
            System.out.println("Data ArrayList kosong.");
            return;
        }
        for (int i = 0; i < listData.size(); i++) {
            System.out.println((i + 1) + ". " + listData.get(i));
        }
    }

    public static void deleteList(int index) {
        if (index < 0 || index >= listData.size()) {
            System.out.println("Index tidak valid.");
            return;
        }
        listData.remove(index);
    }

    // --- Main Program ---
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Pilih Mode ===");
            System.out.println("1. Gunakan Array Tradisional");
            System.out.println("2. Gunakan ArrayList");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            int mode = sc.nextInt();
            sc.nextLine();

            if (mode == 3) break;

            while (true) {
                if (mode == 1) {
                    System.out.println("\n--- Menu Array Tradisional ---");
                    System.out.println("1. Tambah Data");
                    System.out.println("2. Tampilkan Data");
                    System.out.println("3. Hapus Data");
                    System.out.println("4. Kembali ke Menu Utama");
                    System.out.print("Pilih: ");
                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Masukkan data: ");
                            addArray(sc.nextLine());
                        }
                        case 2 -> showArray();
                        case 3 -> {
                            System.out.print("Index data yang dihapus (mulai 1): ");
                            deleteArray(sc.nextInt() - 1);
                        }
                        case 4 -> { break; }
                    }
                    if (choice == 4) break;
                } else if (mode == 2) {
                    System.out.println("\n--- Menu ArrayList ---");
                    System.out.println("1. Tambah Data");
                    System.out.println("2. Tampilkan Data");
                    System.out.println("3. Hapus Data");
                    System.out.println("4. Kembali ke Menu Utama");
                    System.out.print("Pilih: ");
                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Masukkan data: ");
                            addList(sc.nextLine());
                        }
                        case 2 -> showList();
                        case 3 -> {
                            System.out.print("Index data yang dihapus (mulai 1): ");
                            deleteList(sc.nextInt() - 1);
                        }
                        case 4 -> { break; }
                    }
                    if (choice == 4) break;
                }
            }
        }
    }
}
