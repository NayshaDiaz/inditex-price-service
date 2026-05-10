package com.inditex.prices.price_service.domain.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import com.inditex.prices.price_service.domain.model.Price;

public interface PriceRepository {
    /**
     * Busca el precio aplicable segun producto, cadena y fecha
     * Si hay varios(concidencia) la implementacion gestiona por prioridad
     */
    Optional<Price> findApplicablePrice(Long productId, Long brandId, LocalDateTime date);
}
