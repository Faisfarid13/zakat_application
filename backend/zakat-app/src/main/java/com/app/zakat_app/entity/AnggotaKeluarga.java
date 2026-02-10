package com.app.zakat_app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "anggota_keluarga")
@Data
public class AnggotaKeluarga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_keluarga")
    private Long idKeluarga;

    @ManyToOne
    @JoinColumn(name = "id_zakat", nullable = false)
    private Muzakki muzakki;

    @Column(name = "nama_keluarga")
    private String namaKeluarga;
}
