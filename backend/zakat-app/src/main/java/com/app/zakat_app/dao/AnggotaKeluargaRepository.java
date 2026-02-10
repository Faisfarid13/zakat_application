package com.app.zakat_app.dao;

import com.app.zakat_app.entity.AnggotaKeluarga;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@RepositoryRestResource(collectionResourceRel = "family", path = "family")
@CrossOrigin("http://localhost:5173")
public interface AnggotaKeluargaRepository extends JpaRepository<AnggotaKeluarga, Long> {
    Page<AnggotaKeluarga> findByMuzakki_IdZakat(@Param("id_zakat") Long id, Pageable pageable);
}
