package com.inditex.prices.price_service.infrastructure.input.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

public record PriceResponse(
		@Schema(example = "35455", description = "Identificador del producto")
	    Long productId,
	    
	    @Schema(example = "1", description = "Identificador de la cadena (ZARA)")
	    Long brandId,
	    
	    @Schema(example = "1", description = "Identificador de la tarifa de precios aplicable")
	    Integer priceList,
	    
	    @Schema(type = "string", example = "2020-06-14T00:00:00", description = "Fecha de inicio de la tarifa")
	    LocalDateTime startDate,
	    
	    @Schema(type = "string", example = "2020-12-31T23:59:59", description = "Fecha de fin de la tarifa")
	    LocalDateTime endDate,
	    
	    @Schema(type = "number", example = "35.50", description = "Precio final de venta")
	    BigDecimal price,
	    
	    @Schema(example = "EUR", description = "Código de moneda (ISO)")
	    String currency       
) {}
