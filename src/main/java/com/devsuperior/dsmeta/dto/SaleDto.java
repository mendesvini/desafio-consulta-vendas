package com.devsuperior.dsmeta.dto;

import com.devsuperior.dsmeta.projections.ReportProjection;
import com.devsuperior.dsmeta.projections.SumaryProjection;

import java.time.LocalDate;

public class SaleDto {
    private Long id;
    private Double amount;
    private LocalDate date;
    private String sellerName;

    public SaleDto(ReportProjection reportProjection) {
        id = reportProjection.getId();
        amount = reportProjection.getAmount();
        date = reportProjection.getDate();
        sellerName = reportProjection.getName();
    }

    public Long getId() {
        return id;
    }

    public Double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getSellerName() {
        return sellerName;
    }
}
