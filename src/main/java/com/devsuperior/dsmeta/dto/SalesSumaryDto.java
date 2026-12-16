package com.devsuperior.dsmeta.dto;

import com.devsuperior.dsmeta.projections.SumaryProjection;

public class SalesSumaryDto {

    private String name;
    private Double soma;

    public SalesSumaryDto(SumaryProjection sumaryProjection) {
        name = sumaryProjection.getName();
        soma= sumaryProjection.getSoma();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSoma() {
        return soma;
    }

    public void setSoma(Double soma) {
        this.soma = soma;
    }
}
