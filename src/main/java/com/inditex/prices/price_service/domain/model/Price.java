package com.inditex.prices.price_service.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Price {
    private Long brandId;          // Id de la cadena
    private LocalDateTime startDate; // Inicio de aplicacion
    private LocalDateTime endDate;   // Fin de aplicacion
    private Integer priceList;     // Tarifa aplicable
    private Long productId;        // Codigo de producto
    private Integer priority;      // Prioridad (mayor valor gana)
    private BigDecimal price;      // Precio final
    private String currency;       // Moneda (EUR)
}