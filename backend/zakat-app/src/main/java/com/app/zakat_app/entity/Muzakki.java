package com.app.zakat_app.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "muzakki")
@Data
public class Muzakki {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zakat")
    private Long idZakat;

    @Column(name = "tahun_hijriah")
    private String tahunHijriah;

    @Column(name = "nama_amil")
    private String namaAmil;

    @Column(name = "nama_muzakki")
    private String namaMuzakki;

    @Column(name = "alamat")
    private String alamat;

    @Column(name = "no_telp")
    private String noTelp;

    @Column(name = "jumlah_anggota")
    private int jumlahAnggota;

    @Column(name = "zakat_harta")
    private String zakatHarta;

    @Column(name = "infaq")
    private String infaq;

    @Column(name = "zakat_fitrah_uang")
    private String zakatFitrahUang;

    @Column(name = "zakat_fitrah_beras")
    private String zakatFitrahBeras;

    @Column(name = "tgl_terima")
    @Temporal(TemporalType.DATE)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date tglTerima;

    @Column(name = "keterangan")
    private String keterangan;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "muzakki", orphanRemoval = true)
//    private Set<AnggotaKeluarga> anggotaKeluargas;
    private List<AnggotaKeluarga> anggotaKeluarga = new ArrayList<>();

}
