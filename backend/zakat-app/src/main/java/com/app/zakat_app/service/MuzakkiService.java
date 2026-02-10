package com.app.zakat_app.service;

import com.app.zakat_app.dto.TotalSummaryDTO;
import com.app.zakat_app.dao.MuzakkiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MuzakkiService {

    @Autowired
    private MuzakkiRepository muzakkiRepository;

    public TotalSummaryDTO getTotalSummary() {
        List<Object[]> results = muzakkiRepository.getTotalSummary();

        if (results.isEmpty()) {
            return new TotalSummaryDTO(0, 0.0, 0.0, 0.0, 0.0);
        }

        Object[] result = results.get(0);

        int totalMuzakki = ((Long) result[0]).intValue();
        double totalInfaq = (Double) result[1];
        double totalZakatHarta = (Double) result[2];
        double totalZakatFitrahUang = (Double) result[3];
        double totalZakatFitrahBeras = (Double) result[4];

        return new TotalSummaryDTO(
                totalMuzakki,
                totalInfaq,
                totalZakatHarta,
                totalZakatFitrahUang,
                totalZakatFitrahBeras
        );
    }

}
