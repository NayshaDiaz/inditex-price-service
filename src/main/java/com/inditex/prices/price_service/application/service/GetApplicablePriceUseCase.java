package com.inditex.prices.price_service.application.service;

import org.springframework.stereotype.Service;

import com.inditex.prices.price_service.domain.exception.PriceNotFoundException;
import com.inditex.prices.price_service.domain.model.Price;
import com.inditex.prices.price_service.domain.repository.PriceRepository;

import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

/**
 * Servicio que implementa el caso de uso para consultar el precio..
 */
@Service
@RequiredArgsConstructor
public class GetApplicablePriceUseCase {

    private final PriceRepository priceRepository;
    
   
    /**
     * Ejecuta la logica para encontrar el precio correcto.
     */
    public Price execute(Long productId, Long brandId, LocalDateTime date) {
        return priceRepository.findApplicablePrice(productId, brandId, date)
                .orElseThrow(() -> new PriceNotFoundException("Precio no encontrado para los criterios dados"));
    }
}
