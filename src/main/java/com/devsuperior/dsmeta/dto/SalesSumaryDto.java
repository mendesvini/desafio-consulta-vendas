package com.devsuperior.dsmeta.dto;

import com.devsuperior.dsmeta.projections.SumaryProjection;

public class SalesSumaryDto {

    private String sellerName;
    private Double total;

    public SalesSumaryDto(SumaryProjection sumaryProjection) {
        sellerName = sumaryProjection.getName();
        total= sumaryProjection.getSoma();
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String name) {
        this.sellerName = name;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double soma) {
        this.total = soma;
    }
}
