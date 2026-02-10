package com.app.zakat_app.dto;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class MuzakkiRequest {
    private String tahunHijriah;
    private String namaAmil;
    private String namaMuzakki;
    private String alamat;
    private String noTelp;
    private Integer jumlahAnggota;
    private String zakatHarta;
    private String infaq;
    private String zakatFitrahUang;
    private String zakatFitrahBeras;
    private Date tglTerima;
    private String keterangan;
    private List<String> anggotaKeluarga;
}
