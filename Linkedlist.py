# Class untuk merepresentasikan satu Node dalam LinkedList
class Node:
    def __init__(self, nim, nama):
        """
        Constructor untuk membuat node baru
        Args:
            nim: NIM mahasiswa
            nama: Nama mahasiswa
        """
        self.nim = nim      # Menyimpan NIM mahasiswa
        self.nama = nama    # Menyimpan nama mahasiswa
        self.next = None    # Pointer/referensi ke node berikutnya


# Class untuk merepresentasikan LinkedList
class SinglyLinkedList:
    def __init__(self):
        """Constructor - LinkedList kosong di awal"""
        self.head = None    # Pointer ke node pertama (head)
        self.count = 0      # Menyimpan jumlah node dalam LinkedList
    
    # 1. INSERT AT BEGINNING
    def insert_at_beginning(self, nim, nama):
        """
        Menambahkan node baru di depan (menjadi head baru)
        Args:
            nim: NIM mahasiswa
            nama: Nama mahasiswa
        """
        new_node = Node(nim, nama)  # Buat node baru
        new_node.next = self.head   # Node baru menunjuk ke head lama
        self.head = new_node        # Node baru menjadi head
        self.count += 1             # Tambah jumlah node
        print("✓ Data berhasil ditambahkan di awal")
    
    # 2. INSERT AT GIVEN POSITION
    def insert_at_position(self, nim, nama, position):
        """
        Menambahkan node di posisi tertentu (1 sampai count+1)
        Args:
            nim: NIM mahasiswa
            nama: Nama mahasiswa
            position: Posisi untuk insert (1-based indexing)
        """
        # Validasi posisi
        if position < 1 or position > self.count + 1:
            print(f"✗ Posisi tidak valid! Harus antara 1 sampai {self.count + 1}")
            return
        
        # Jika posisi 1, sama dengan insert at beginning
        if position == 1:
            self.insert_at_beginning(nim, nama)
            return
        
        new_node = Node(nim, nama)
        current = self.head
        
        # Traverse sampai posisi sebelum tempat insert
        for i in range(1, position - 1):
            current = current.next
        
        # Sisipkan node baru
        new_node.next = current.next  # Node baru menunjuk ke node setelahnya
        current.next = new_node       # Node sebelumnya menunjuk ke node baru
        self.count += 1
        print(f"✓ Data berhasil ditambahkan di posisi {position}")
    
    # 3. INSERT AT END
    def insert_at_end(self, nim, nama):
        """
        Menambahkan node di akhir LinkedList
        Args:
            nim: NIM mahasiswa
            nama: Nama mahasiswa
        """
        new_node = Node(nim, nama)
        
        # Jika LinkedList kosong, node baru menjadi head
        if self.head is None:
            self.head = new_node
            self.count += 1
            print("✓ Data berhasil ditambahkan di akhir")
            return
        
        # Traverse sampai node terakhir
        current = self.head
        while current.next is not None:
            current = current.next
        
        # Tambahkan node baru di akhir
        current.next = new_node
        self.count += 1
        print("✓ Data berhasil ditambahkan di akhir")
    
    # 4. DELETE FROM BEGINNING
    def delete_from_beginning(self):
        """Menghapus node pertama (head)"""
        if self.head is None:
            print("✗ LinkedList kosong!")
            return
        
        self.head = self.head.next  # Head baru adalah node kedua
        self.count -= 1
        print("✓ Data di awal berhasil dihapus")
    
    # 5. DELETE AT GIVEN POSITION
    def delete_at_position(self, position):
        """
        Menghapus node di posisi tertentu (1 sampai count)
        Args:
            position: Posisi untuk delete (1-based indexing)
        """
        if self.head is None:
            print("✗ LinkedList kosong!")
            return
        
        if position < 1 or position > self.count:
            print(f"✗ Posisi tidak valid! Harus antara 1 sampai {self.count}")
            return
        
        # Jika posisi 1, hapus head
        if position == 1:
            self.delete_from_beginning()
            return
        
        current = self.head
        
        # Traverse sampai node sebelum yang akan dihapus
        for i in range(1, position - 1):
            current = current.next
        
        # Hapus node dengan melewati node tersebut
        current.next = current.next.next
        self.count -= 1
        print(f"✓ Data di posisi {position} berhasil dihapus")
    
    # 6. DELETE FROM END
    def delete_from_end(self):
        """Menghapus node terakhir"""
        if self.head is None:
            print("✗ LinkedList kosong!")
            return
        
        # Jika hanya ada 1 node
        if self.head.next is None:
            self.head = None
            self.count -= 1
            print("✓ Data di akhir berhasil dihapus")
            return
        
        # Traverse sampai node sebelum terakhir
        current = self.head
        while current.next.next is not None:
            current = current.next
        
        # Hapus node terakhir
        current.next = None
        self.count -= 1
        print("✓ Data di akhir berhasil dihapus")
    
    # 7. DELETE FIRST OCCURRENCE
    def delete_by_nim(self, nim):
        """
        Menghapus node pertama yang memiliki NIM tertentu
        Args:
            nim: NIM mahasiswa yang akan dihapus
        """
        if self.head is None:
            print("✗ LinkedList kosong!")
            return
        
        # Jika node pertama yang dicari
        if self.head.nim == nim:
            self.head = self.head.next
            self.count -= 1
            print(f"✓ Data dengan NIM {nim} berhasil dihapus")
            return
        
        # Cari node dengan NIM tersebut
        current = self.head
        while current.next is not None and current.next.nim != nim:
            current = current.next
        
        # Jika ditemukan
        if current.next is not None:
            current.next = current.next.next
            self.count -= 1
            print(f"✓ Data dengan NIM {nim} berhasil dihapus")
        else:
            print(f"✗ Data dengan NIM {nim} tidak ditemukan")
    
    # 8. SHOW DATA
    def show_data(self):
        """Menampilkan semua data dalam LinkedList"""
        if self.head is None:
            print("\n=== LinkedList Kosong ===")
            return
        
        print("\n=== DATA MAHASISWA ===")
        print(f"Total data: {self.count}")
        print("-----------------------------------")
        print(f"{'No':<5} {'NIM':<15} {'Nama':<20}")
        print("-----------------------------------")
        
        current = self.head
        no = 1
        
        while current is not None:
            print(f"{no:<5} {current.nim:<15} {current.nama:<20}")
            current = current.next
            no += 1
        
        print("-----------------------------------\n")


# Fungsi untuk menampilkan menu
def display_menu():
    print("\n╔════════════════════════════════════════╗")
    print("║    PROGRAM SINGLY LINKED LIST          ║")
    print("║         DATA MAHASISWA                 ║")
    print("╚════════════════════════════════════════╝")
    print("1. Insert at Beginning")
    print("2. Insert at Given Position")
    print("3. Insert at End")
    print("4. Delete from Beginning")
    print("5. Delete at Given Position")
    print("6. Delete from End")
    print("7. Delete First Occurrence (by NIM)")
    print("8. Show Data")
    print("9. Exit")
    print("─────────────────────────────────────────")


# Program utama
def main():
    linked_list = SinglyLinkedList()
    
    while True:
        display_menu()
        
        try:
            pilihan = int(input("Pilih menu (1-9): "))
            
            if pilihan == 1:
                nim = input("Masukkan NIM: ")
                nama = input("Masukkan Nama: ")
                linked_list.insert_at_beginning(nim, nama)
                
            elif pilihan == 2:
                nim = input("Masukkan NIM: ")
                nama = input("Masukkan Nama: ")
                pos = int(input(f"Masukkan Posisi (1-{linked_list.count + 1}): "))
                linked_list.insert_at_position(nim, nama, pos)
                
            elif pilihan == 3:
                nim = input("Masukkan NIM: ")
                nama = input("Masukkan Nama: ")
                linked_list.insert_at_end(nim, nama)
                
            elif pilihan == 4:
                linked_list.delete_from_beginning()
                
            elif pilihan == 5:
                pos = int(input(f"Masukkan Posisi (1-{linked_list.count}): "))
                linked_list.delete_at_position(pos)
                
            elif pilihan == 6:
                linked_list.delete_from_end()
                
            elif pilihan == 7:
                nim = input("Masukkan NIM yang akan dihapus: ")
                linked_list.delete_by_nim(nim)
                
            elif pilihan == 8:
                linked_list.show_data()
                
            elif pilihan == 9:
                print("\n✓ Terima kasih! Program selesai.")
                break
                
            else:
                print("✗ Pilihan tidak valid!")
                
            if pilihan != 9:
                input("\nTekan Enter untuk melanjutkan...")

        except ValueError:
            print("✗ Input tidak valid! Masukkan angka.")
        except Exception as e:
            print(f"✗ Terjadi kesalahan: {e}")


if __name__ == "__main__":
    main()
