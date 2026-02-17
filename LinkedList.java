import java.util.Scanner;

// Class untuk merepresentasikan satu Node dalam LinkedList
class Node {
    String nim;      // Menyimpan NIM mahasiswa
    String nama;     // Menyimpan nama mahasiswa
    Node next;       // Pointer/referensi ke node berikutnya
    
    // Constructor untuk membuat node baru
    Node(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.next = null;  // Awalnya tidak terhubung ke node manapun
    }
}

// Class untuk merepresentasikan LinkedList
class SinglyLinkedList {
    Node head;    // Pointer ke node pertama (head)
    int count;    // Menyimpan jumlah node dalam LinkedList
    
    // Constructor - LinkedList kosong di awal
    SinglyLinkedList() {
        this.head = null;
        this.count = 0;
    }
    
    // 1. INSERT AT BEGINNING
    // Menambahkan node baru di depan (menjadi head baru)
    void insertAtBeginning(String nim, String nama) {
        Node newNode = new Node(nim, nama);  // Buat node baru
        newNode.next = head;                  // Node baru menunjuk ke head lama
        head = newNode;                       // Node baru menjadi head
        count++;                              // Tambah jumlah node
        System.out.println("✓ Data berhasil ditambahkan di awal");
    }
    
    // 2. INSERT AT GIVEN POSITION
    // Menambahkan node di posisi tertentu (1 sampai count+1)
    void insertAtPosition(String nim, String nama, int position) {
        // Validasi posisi
        if (position < 1 || position > count + 1) {
            System.out.println("✗ Posisi tidak valid! Harus antara 1 sampai " + (count + 1));
            return;
        }
        
        // Jika posisi 1, sama dengan insert at beginning
        if (position == 1) {
            insertAtBeginning(nim, nama);
            return;
        }
        
        Node newNode = new Node(nim, nama);
        Node current = head;
        
        // Traverse sampai posisi sebelum tempat insert
        for (int i = 1; i < position - 1; i++) {
            current = current.next;
        }
        
        // Sisipkan node baru
        newNode.next = current.next;  // Node baru menunjuk ke node setelahnya
        current.next = newNode;        // Node sebelumnya menunjuk ke node baru
        count++;
        System.out.println("✓ Data berhasil ditambahkan di posisi " + position);
    }
    
    // 3. INSERT AT END
    // Menambahkan node di akhir LinkedList
    void insertAtEnd(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        
        // Jika LinkedList kosong, node baru menjadi head
        if (head == null) {
            head = newNode;
            count++;
            System.out.println("✓ Data berhasil ditambahkan di akhir");
            return;
        }
        
        // Traverse sampai node terakhir
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        
        // Tambahkan node baru di akhir
        current.next = newNode;
        count++;
        System.out.println("✓ Data berhasil ditambahkan di akhir");
    }
    
    // 4. DELETE FROM BEGINNING
    // Menghapus node pertama (head)
    void deleteFromBeginning() {
        if (head == null) {
            System.out.println("✗ LinkedList kosong!");
            return;
        }
        
        head = head.next;  // Head baru adalah node kedua
        count--;
        System.out.println("✓ Data di awal berhasil dihapus");
    }
    
    // 5. DELETE AT GIVEN POSITION
    // Menghapus node di posisi tertentu (1 sampai count)
    void deleteAtPosition(int position) {
        if (head == null) {
            System.out.println("✗ LinkedList kosong!");
            return;
        }
        
        if (position < 1 || position > count) {
            System.out.println("✗ Posisi tidak valid! Harus antara 1 sampai " + count);
            return;
        }
        
        // Jika posisi 1, hapus head
        if (position == 1) {
            deleteFromBeginning();
            return;
        }
        
        Node current = head;
        
        // Traverse sampai node sebelum yang akan dihapus
        for (int i = 1; i < position - 1; i++) {
            current = current.next;
        }
        
        // Hapus node dengan melewati node tersebut
        current.next = current.next.next;
        count--;
        System.out.println("✓ Data di posisi " + position + " berhasil dihapus");
    }
    
    // 6. DELETE FROM END
    // Menghapus node terakhir
    void deleteFromEnd() {
        if (head == null) {
            System.out.println("✗ LinkedList kosong!");
            return;
        }
        
        // Jika hanya ada 1 node
        if (head.next == null) {
            head = null;
            count--;
            System.out.println("✓ Data di akhir berhasil dihapus");
            return;
        }
        
        // Traverse sampai node sebelum terakhir
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        
        // Hapus node terakhir
        current.next = null;
        count--;
        System.out.println("✓ Data di akhir berhasil dihapus");
    }
    
    // 7. DELETE FIRST OCCURRENCE
    // Menghapus node pertama yang memiliki NIM tertentu
    void deleteByNim(String nim) {
        if (head == null) {
            System.out.println("✗ LinkedList kosong!");
            return;
        }
        
        // Jika node pertama yang dicari
        if (head.nim.equals(nim)) {
            head = head.next;
            count--;
            System.out.println("✓ Data dengan NIM " + nim + " berhasil dihapus");
            return;
        }
        
        // Cari node dengan NIM tersebut
        Node current = head;
        while (current.next != null && !current.next.nim.equals(nim)) {
            current = current.next;
        }
        
        // Jika ditemukan
        if (current.next != null) {
            current.next = current.next.next;
            count--;
            System.out.println("✓ Data dengan NIM " + nim + " berhasil dihapus");
        } else {
            System.out.println("✗ Data dengan NIM " + nim + " tidak ditemukan");
        }
    }
    
    // 8. SHOW DATA
    // Menampilkan semua data dalam LinkedList
    void showData() {
        if (head == null) {
            System.out.println("\n=== LinkedList Kosong ===");
            return;
        }
        
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Total data: " + count);
        System.out.println("-----------------------------------");
        System.out.printf("%-5s %-15s %-20s%n", "No", "NIM", "Nama");
        System.out.println("-----------------------------------");
        
        Node current = head;
        int no = 1;
        
        while (current != null) {
            System.out.printf("%-5d %-15s %-20s%n", no, current.nim, current.nama);
            current = current.next;
            no++;
        }
        System.out.println("-----------------------------------\n");
    }
}

// Class utama dengan menu
public class LinkedList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║    PROGRAM SINGLY LINKED LIST          ║");
            System.out.println("║         DATA MAHASISWA                 ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at Given Position");
            System.out.println("3. Insert at End");
            System.out.println("4. Delete from Beginning");
            System.out.println("5. Delete at Given Position");
            System.out.println("6. Delete from End");
            System.out.println("7. Delete First Occurrence (by NIM)");
            System.out.println("8. Show Data");
            System.out.println("9. Exit");
            System.out.println("─────────────────────────────────────────");
            System.out.print("Pilih menu (1-9): ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    String nim1 = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama1 = scanner.nextLine();
                    list.insertAtBeginning(nim1, nama1);
                    break;
                    
                case 2:
                    System.out.print("Masukkan NIM: ");
                    String nim2 = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama2 = scanner.nextLine();
                    System.out.print("Masukkan Posisi (1-" + (list.count + 1) + "): ");
                    int pos = scanner.nextInt();
                    list.insertAtPosition(nim2, nama2, pos);
                    break;
                    
                case 3:
                    System.out.print("Masukkan NIM: ");
                    String nim3 = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama3 = scanner.nextLine();
                    list.insertAtEnd(nim3, nama3);
                    break;
                    
                case 4:
                    list.deleteFromBeginning();
                    break;
                    
                case 5:
                    System.out.print("Masukkan Posisi (1-" + list.count + "): ");
                    int delPos = scanner.nextInt();
                    list.deleteAtPosition(delPos);
                    break;
                    
                case 6:
                    list.deleteFromEnd();
                    break;
                    
                case 7:
                    System.out.print("Masukkan NIM yang akan dihapus: ");
                    String nimDel = scanner.nextLine();
                    list.deleteByNim(nimDel);
                    break;
                    
                case 8:
                    list.showData();
                    break;
                    
                case 9:
                    System.out.println("\n✓ Terima kasih! Program selesai.");
                    scanner.close();
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("✗ Pilihan tidak valid!");
            }
            if (pilihan != 9) {
                System.out.println("\nTekan Enter untuk melanjutkan...");
                scanner.nextLine();
            }
        }
    }
}
