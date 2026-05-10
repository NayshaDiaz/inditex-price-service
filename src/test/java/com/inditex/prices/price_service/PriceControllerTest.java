package com.inditex.prices.price_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client .TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.inditex.prices.price_service.infrastructure.input.dto.PriceResponse;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PriceControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @ParameterizedTest
    @CsvSource({
    	"2020-06-14T10:00:00, 35.50",
        "2020-06-14T16:00:00, 25.45",
        "2020-06-14T21:00:00, 35.50",
        "2020-06-15T10:00:00, 30.50",
        "2020-06-16T21:00:00, 38.95"
    })
    void testPrices(String applicationDate, String expectedPrice) {
        String url = String.format("/api/v1/prices?applicationDate=%s&productId=35455&brandId=1", applicationDate);

        // Peticion GET
        ResponseEntity<PriceResponse> response = restTemplate.getForEntity(url, PriceResponse.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        BigDecimal actualPrice = response.getBody().price().setScale(2, RoundingMode.HALF_UP);
        BigDecimal expected = new BigDecimal(expectedPrice).setScale(2, RoundingMode.HALF_UP);
        
        assertEquals(expected, actualPrice);
    }
}