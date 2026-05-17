import json
import os

FILE_NAME = "data_buku.json"


def load_data():
    if not os.path.exists(FILE_NAME):
        return []
    with open(FILE_NAME, "r") as file:
        try:
            return json.load(file)
        except json.JSONDecodeError:
            return []


def save_data(data):
    with open(FILE_NAME, "w") as file:
        json.dump(data, file, indent=4)


def tambah_buku():
    data = load_data()

    print("\n=== Tambah Buku ===")
    id_buku = input("ID Buku : ")
    judul = input("Judul Buku : ")
    penulis = input("Penulis : ")
    tahun_terbit = input("Tahun Terbit : ")

    # Cek ID duplikat
    for buku in data:
        if buku["id"] == id_buku:
            print("ID sudah digunakan!")
            return

    data.append({
        "id": id_buku,
        "judul": judul,
        "penulis": penulis,
        "tahun_terbit": tahun_terbit
    })

    save_data(data)
    print("✔ Buku berhasil ditambahkan!\n")


def tampilkan_buku():
    data = load_data()

    print("\n=== Daftar Buku ===")
    if not data:
        print("Tidak ada data buku.\n")
        return

    for buku in data:
        print(f"ID: {buku['id']}, Judul: {buku['judul']}, Penulis: {buku['penulis']}, Tahun Terbit: {buku.get('tahun_terbit', 'N/A')}")
    print()

def update_buku():
    data = load_data()
    print("\n=== Update Buku ===")

    id_buku = input("Masukkan ID buku yang akan diupdate: ")

    for buku in data:
        if buku["id"] == id_buku:
            print("Data ditemukan!")
            buku["judul"] = input("Judul baru: ")
            buku["penulis"] = input("Penulis baru: ")
            buku["tahun terbit"] = input("Tahun Terbit baru: ")

            save_data(data)
            print("✔ Data buku berhasil diperbarui!\n")
            return

    print("ID buku tidak ditemukan.\n")


def hapus_buku():
    data = load_data()
    print("\n=== Hapus Buku ===")

    id_buku = input("Masukkan ID buku yang akan dihapus: ")

    new_data = [b for b in data if b["id"] != id_buku]

    if len(new_data) == len(data):
        print("ID buku tidak ditemukan.\n")
        return

    save_data(new_data)
    print("✔ Buku berhasil dihapus!\n")


def menu():
    while True:
        print("=== MENU CRUD BUKU ===")
        print("1. Tambah Buku")
        print("2. Tampilkan Buku")
        print("3. Update Buku")
        print("4. Hapus Buku")
        print("5. Keluar")

        pilihan = input("Pilih menu: ")

        if pilihan == "1":
            tambah_buku()
        elif pilihan == "2":
            tampilkan_buku()
        elif pilihan == "3":
            update_buku()
        elif pilihan == "4":
            hapus_buku()
        elif pilihan == "5":
            print("Program selesai.")
            break
        else:
            print("Pilihan tidak valid!\n")


menu()
