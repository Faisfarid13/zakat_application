package com.app.zakat_app.controller;

import com.app.zakat_app.dao.AnggotaKeluargaRepository;
import com.app.zakat_app.dao.MuzakkiRepository;
import com.app.zakat_app.dto.MuzakkiRequest;
import com.app.zakat_app.dto.TotalSummaryDTO;
import com.app.zakat_app.entity.AnggotaKeluarga;
import com.app.zakat_app.entity.Muzakki;
import com.app.zakat_app.service.MuzakkiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@CrossOrigin("http://localhost:5173") // Sesuaikan jika frontend Anda menggunakan domain lain
@RequestMapping("/muzakki")
public class MuzakkiController {
    @Autowired
    MuzakkiService muzakkiService;

    @Autowired
    private MuzakkiRepository muzakkiRepository;

    @Autowired
    private AnggotaKeluargaRepository anggotaKeluargaRepository;

    @PostMapping("/submitMuzakki")
    public ResponseEntity<?> submitMuzakki(@RequestBody MuzakkiRequest request) {
        // Simpan data Muzakki
        Muzakki muzakki = new Muzakki();
        muzakki.setTahunHijriah(request.getTahunHijriah());
        muzakki.setNamaAmil(request.getNamaAmil());
        muzakki.setNamaMuzakki(request.getNamaMuzakki());
        muzakki.setAlamat(request.getAlamat());
        muzakki.setNoTelp(request.getNoTelp());
        muzakki.setJumlahAnggota(request.getJumlahAnggota());
        muzakki.setZakatHarta(request.getZakatHarta());
        muzakki.setInfaq(request.getInfaq());
        muzakki.setZakatFitrahUang(request.getZakatFitrahUang());
        muzakki.setZakatFitrahBeras(request.getZakatFitrahBeras());
        muzakki.setTglTerima(request.getTglTerima());
        muzakki.setKeterangan(request.getKeterangan());

        // Simpan Muzakki ke database
        Muzakki savedMuzakki = muzakkiRepository.save(muzakki);

        // Simpan Anggota Keluarga
        for (String namaKeluarga : request.getAnggotaKeluarga()) {
            AnggotaKeluarga anggotaKeluarga = new AnggotaKeluarga();
            anggotaKeluarga.setNamaKeluarga(namaKeluarga);
            anggotaKeluarga.setMuzakki(savedMuzakki); // Relasi ke Muzakki
            anggotaKeluargaRepository.save(anggotaKeluarga);
        }

        return ResponseEntity.ok("Data berhasil disimpan");
    }

    @PutMapping("/updateMuzakki/{id}")
    public ResponseEntity<?> updateMuzakki(@PathVariable Long id, @RequestBody MuzakkiRequest request) {
        Optional<Muzakki> optionalMuzakki = muzakkiRepository.findById(id);
        if (!optionalMuzakki.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Muzakki muzakki = optionalMuzakki.get();
        // Update field muzakki
        muzakki.setTahunHijriah(request.getTahunHijriah());
        muzakki.setNamaAmil(request.getNamaAmil());
        muzakki.setNamaMuzakki(request.getNamaMuzakki());
        muzakki.setAlamat(request.getAlamat());
        muzakki.setNoTelp(request.getNoTelp());
        muzakki.setJumlahAnggota(request.getJumlahAnggota());
        muzakki.setZakatHarta(request.getZakatHarta());
        muzakki.setInfaq(request.getInfaq());
        muzakki.setZakatFitrahUang(request.getZakatFitrahUang());
        muzakki.setZakatFitrahBeras(request.getZakatFitrahBeras());
        muzakki.setTglTerima(request.getTglTerima());
        muzakki.setKeterangan(request.getKeterangan());

        // Hapus data anggota keluarga yang lama
        muzakki.getAnggotaKeluarga().clear();
        // Loop dan tambahkan anggota keluarga baru dari request
        for (String namaKeluarga : request.getAnggotaKeluarga()) {
            AnggotaKeluarga anggota = new AnggotaKeluarga();
            anggota.setNamaKeluarga(namaKeluarga);
            anggota.setMuzakki(muzakki);
            muzakki.getAnggotaKeluarga().add(anggota);
        }

        Muzakki updatedMuzakki = muzakkiRepository.save(muzakki);
        return ResponseEntity.ok(updatedMuzakki);
    }

    @DeleteMapping("deleteMuzakki/{id}")
    public ResponseEntity<?> deleteMuzakki(@PathVariable Long id) {
        Optional<Muzakki> muzakkiOptional = muzakkiRepository.findById(id);
        if (!muzakkiOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Karena cascade delete telah diatur, penghapusan Muzakki juga akan menghapus anggota keluarganya.
        muzakkiRepository.delete(muzakkiOptional.get());
        return ResponseEntity.ok("Muzakki dan anggota keluarganya berhasil dihapus");
    }

    @GetMapping("/zakatData")
    public TotalSummaryDTO getSummary(){
        return muzakkiService.getTotalSummary();
    }
}
