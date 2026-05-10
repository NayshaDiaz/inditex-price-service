package com.inditex.prices.price_service.infrastructure.output.jpa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import com.inditex.prices.price_service.domain.model.Price;
import com.inditex.prices.price_service.domain.repository.PriceRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PricePersistenceAdapter implements PriceRepository {

    private final SpringDataPriceRepository springDataPriceRepository;

    @Override
    public Optional<Price> findApplicablePrice(Long productId, Long brandId, LocalDateTime date) {
        return springDataPriceRepository.findApplicablePrices(productId, brandId, date)
                .stream()
                .findFirst() // orden DESC, el primero es el correcto por prioridad
                .map(this::mapToDomain);
    }

    private Price mapToDomain(PriceEntity entity) {
        return new Price(
            entity.getBrandId(),
            entity.getStartDate(),
            entity.getEndDate(),	
            entity.getPriceList(),
            entity.getProductId(),
            entity.getPriority(),
            entity.getPrice(),
            entity.getCurr()
        );
    }
}
