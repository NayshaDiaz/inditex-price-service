package com.inditex.prices.price_service.infrastructure.input.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inditex.prices.price_service.application.service.GetApplicablePriceUseCase;
import com.inditex.prices.price_service.domain.model.Price;
import com.inditex.prices.price_service.infrastructure.input.dto.PriceResponse;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/prices")
@RequiredArgsConstructor
@Tag(name = "Prices", description = "API para consultar las tarifas de productos")
public class PriceController {

	private final GetApplicablePriceUseCase getApplicablePriceUseCase;

    @Operation(summary = "Obtiene el precio final aplicable para un producto, cadena y fecha")
    @GetMapping
    public ResponseEntity<PriceResponse> getPrice(
            @Parameter(description = "Fecha de aplicación (formato: yyyy-MM-dd-HH.mm.ss)")
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd-HH.mm.ss") LocalDateTime applicationDate,
            
            @Parameter(description = "Identificador del producto")
            @RequestParam Long productId,
            
            @Parameter(description = "Identificador de la cadena (ej: 1 para ZARA)")
            @RequestParam Long brandId) {

    	Price price = getApplicablePriceUseCase.execute(productId, brandId, applicationDate);
    	
        PriceResponse response = new PriceResponse(
                price.getProductId(),
                price.getBrandId(),
                price.getPriceList(),
                price.getStartDate(),
                price.getEndDate(),
                price.getPrice(),
                price.getCurrency()
        );

        return ResponseEntity.ok(response);
    }
}