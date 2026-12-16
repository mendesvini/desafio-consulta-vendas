package com.devsuperior.dsmeta.services;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.devsuperior.dsmeta.dto.SaleDto;
import com.devsuperior.dsmeta.dto.SalesSumaryDto;
import com.devsuperior.dsmeta.projections.ReportProjection;
import com.devsuperior.dsmeta.projections.SumaryProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.repositories.SaleRepository;

@Service
public class SaleService {

	@Autowired
	private SaleRepository repository;
	
	public SaleMinDTO findById(Long id) {
		Optional<Sale> result = repository.findById(id);
		Sale entity = result.get();
		return new SaleMinDTO(entity);
	}

    public Page<SaleDto> findSallesByDataAndName(String data_inicial,
                                                 String datafinal,
                                                 String name, Pageable pageable) {
        LocalDate inicial;
        LocalDate finalDate;

        if (data_inicial == null || data_inicial.isBlank()) {
            inicial = LocalDate.now().minusYears(1);
        } else {
            inicial = LocalDate.parse(data_inicial);
        }

        if (datafinal == null || datafinal.isBlank()) {
            finalDate = LocalDate.now();
        } else {
            finalDate = LocalDate.parse(datafinal);
        }


        Page<ReportProjection> reports = repository.searchSaleByName(inicial,
                finalDate, name, pageable);

        return reports.map(s -> new SaleDto(s));
    }

    public List<SalesSumaryDto> findSumary(String data_inicial,String datafinal){
        LocalDate inicial;
        LocalDate finalDate;

        if (data_inicial == null || data_inicial.isBlank()) {
            inicial = LocalDate.now().minusYears(1);
        }else{
            inicial = LocalDate.parse(data_inicial);
        }

        if (datafinal == null || datafinal.isBlank()) {
            finalDate = LocalDate.now();
        }else {
            finalDate = LocalDate.parse(datafinal);
        }

        List<SumaryProjection> sumaries = repository.searchSaleByDate(inicial, finalDate);

        List<SalesSumaryDto> saleDtos = new ArrayList<>();

        for (SumaryProjection sumaryProjection : sumaries) {
            saleDtos.add(new SalesSumaryDto(sumaryProjection));
        }
        return saleDtos;
    }

}
