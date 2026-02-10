package com.app.zakat_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TotalSummaryDTO {
    private int totalMuzakki;
    private double totalInfaq;
    private double totalZakatHarta;
    private double totalZakatFitrahUang;
    private double totalZakatFitrahBeras;
}
