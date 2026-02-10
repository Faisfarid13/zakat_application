-- Membuat database
CREATE DATABASE DB_zakat;

-- Menggunakan database
USE DB_zakat;

-- Membuat tabel muzakki
CREATE TABLE muzakki (
    Id_zakat BIGINT PRIMARY KEY,
    tahun_hijriah VARCHAR(255),
    nama_amil VARCHAR(255),
    nama_muzakki VARCHAR(255),
    alamat VARCHAR(255),
    no_telp VARCHAR(255),
    Jumlah_anggota INT,
    zakat_harta VARCHAR(255),
    infaq VARCHAR(255),
    zakat_fitrah_uang VARCHAR(255),
    Zakat_fitrah_beras VARCHAR(255),
    tgl_terima TIMESTAMP,
    keterangan VARCHAR(255)
);

-- Membuat tabel anggota_keluarga
CREATE TABLE anggota_keluarga (
    Id_zakat BIGINT,
    Id_keluarga BIGINT PRIMARY KEY,
    nama_keluarga VARCHAR(255),
    FOREIGN KEY (Id_zakat) REFERENCES muzakki(Id_zakat)
);