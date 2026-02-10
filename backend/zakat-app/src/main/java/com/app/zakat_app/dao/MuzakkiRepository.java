package com.app.zakat_app.dao;

import com.app.zakat_app.entity.AnggotaKeluarga;
import com.app.zakat_app.entity.Muzakki;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Date;
import java.util.List;

@RepositoryRestResource(collectionResourceRel = "muzakki", path = "muzakki")
@CrossOrigin("http://localhost:5173")
public interface MuzakkiRepository extends JpaRepository<Muzakki, Long> {
    Page<Muzakki> findByIdZakat(@Param("id") Long id, Pageable pageable);
    Page<Muzakki> findByNamaMuzakkiContaining(@Param("muzakkiName") String nameMuzakki, Pageable pageable);
    List<Muzakki> findByNamaMuzakkiAndTglTerima(@Param("nama") String namaMuzakki,
                                                @Param("tgl") @DateTimeFormat(pattern = "yyyy-MM-dd") Date tglTerima);


    @Query("SELECT COUNT(m), " +
            "COALESCE(SUM(CAST(m.infaq AS double)), 0), " +
            "COALESCE(SUM(CAST(m.zakatHarta AS double)), 0), " +
            "COALESCE(SUM(CAST(m.zakatFitrahUang AS double)), 0), " +
            "COALESCE(SUM(CAST(m.zakatFitrahBeras AS double)), 0) " +
            "FROM Muzakki m")
    List<Object[]> getTotalSummary();

}
