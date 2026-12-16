package com.devsuperior.dsmeta.controllers;

import com.devsuperior.dsmeta.dto.SaleDto;
import com.devsuperior.dsmeta.dto.SalesSumaryDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.services.SaleService;

import java.util.List;

@RestController
@RequestMapping(value = "/sales")
public class SaleController {

	@Autowired
	private SaleService service;
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<SaleMinDTO> findById(@PathVariable Long id) {
		SaleMinDTO dto = service.findById(id);
		return ResponseEntity.ok(dto);
	}

	@GetMapping(value = "/report")
	public ResponseEntity<Page<SaleDto>> getReport(@RequestParam(name="minDate",defaultValue = "")
                                                       String dataInical,
                                                   @RequestParam(name="maxDate",defaultValue = "")
                                                   String dataFinal,
                                                   @RequestParam(name="name",defaultValue = "") String name,
                                                   Pageable pageable

                                                   ) {

        Page<SaleDto> sales = service.findSallesByDataAndName(dataInical,dataFinal,name,pageable);
        return ResponseEntity.ok(sales);
	}

	@GetMapping(value = "/summary")
	public ResponseEntity<List<SalesSumaryDto>> getSummary(@RequestParam(name="minDate",defaultValue = "")
                                                        String dataInical,
                                                    @RequestParam(name="maxDate",defaultValue = "")
                                                        String dataFinal) {

        List<SalesSumaryDto> salesSumary = service.findSumary(dataInical,dataFinal);
        return ResponseEntity.ok(salesSumary);
	}
}
