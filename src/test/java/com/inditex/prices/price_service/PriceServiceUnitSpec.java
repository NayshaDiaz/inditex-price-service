package com.inditex.prices.price_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.inditex.prices.price_service.application.service.GetApplicablePriceUseCase;
import com.inditex.prices.price_service.domain.model.Price;
import com.inditex.prices.price_service.domain.repository.PriceRepository;

@ExtendWith(MockitoExtension.class) // JUnit 5 + Mockito
class PriceServiceUnitSpec {

    @Mock
    private PriceRepository priceRepository; // Simulamos la DB

    @InjectMocks
    private GetApplicablePriceUseCase useCase; // La clase a probar

    @Test
    void shouldReturnPriceWhenRepositoryReturnsData() {
        // Datos de prueba
    	LocalDateTime date = LocalDateTime.parse("2020-06-14T10:00:00");
        Long productId = 35455L;
        Long brandId = 1L;
        
        Price mockPrice = Price.builder()
                .price(new BigDecimal("35.50"))
                .productId(productId)
                .brandId(brandId)
                .build();
        
        when(priceRepository.findApplicablePrice(brandId, productId, date))
            .thenReturn(Optional.of(mockPrice));

       
        Price result = useCase.execute(brandId, productId, date);

        // Verificacion que la logica es correcta
        assertEquals(mockPrice, result);
    }
}