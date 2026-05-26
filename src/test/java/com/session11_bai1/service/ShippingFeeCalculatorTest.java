package com.session11_bai1.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

@DisplayName("ShippingFeeCalculator Tests")
class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    @DisplayName("TC1: Cân nặng <= 1kg, khoảng cách < 10km")
    void testWeightLessThan1kgAndDistanceLessThan10km() {
        // Input: 0.8kg, 5km
        // Expected: 50000 (cân nặng) + 0 (khoảng cách) = 50000
        double result = calculator.calculateFee(0.8, 5);
        assertThat(result).isEqualTo(50000);
    }

    @Test
    @DisplayName("TC2: Cân nặng > 1kg (nguyên), khoảng cách 10-50km")
    void testWeightGreaterThan1kgAndDistanceBetween10And50km() {
        // Input: 3kg, 30km
        // Expected: 50000 + (2*10000) + ((30-10)*5000) = 50000 + 20000 + 100000 = 170000
        double result = calculator.calculateFee(3, 30);
        assertThat(result).isEqualTo(170000);
    }

    @Test
    @DisplayName("TC3: Cân nặng lẻ (1.5kg), khoảng cách > 50km")
    void testWeightDecimalAndDistanceGreaterThan50km() {
        // Input: 1.5kg, 60km
        // Expected: 50000 + (ceil(0.5)*10000) + (60*4000) = 50000 + 10000 + 240000 = 300000
        double result = calculator.calculateFee(1.5, 60);
        assertThat(result).isEqualTo(300000);
    }

    @Test
    @DisplayName("TC4: Cân nặng lẻ (2.3kg), khoảng cách > 50km")
    void testWeightDecimalAndDistanceGreaterThan50kmCase2() {
        // Input: 2.3kg, 75km
        // Expected: 50000 + (ceil(1.3)*10000) + (75*4000) = 50000 + 20000 + 300000 = 370000
        double result = calculator.calculateFee(2.3, 75);
        assertThat(result).isEqualTo(370000);
    }

    @Test
    @DisplayName("TC5: Khoảng cách đúng 10km")
    void testDistanceExactly10km() {
        // Input: 2kg, 10km
        // Expected: 50000 + 10000 + ((10-10)*5000) = 60000 + 0 = 60000
        double result = calculator.calculateFee(2, 10);
        assertThat(result).isEqualTo(60000);
    }

    @Test
    @DisplayName("TC6: Khoảng cách đúng 50km")
    void testDistanceExactly50km() {
        // Input: 2kg, 50km
        // Expected: 50000 + 10000 + (50*4000) = 60000 + 200000 = 260000
        double result = calculator.calculateFee(2, 50);
        assertThat(result).isEqualTo(260000);
    }

    @Test
    @DisplayName("TC7: Cân nặng <= 0 - Invalid Input")
    void testInvalidWeightZeroOrNegative() {
        assertThatThrownBy(() -> calculator.calculateFee(-1, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("TC8: Khoảng cách <= 0 - Invalid Input")
    void testInvalidDistanceZeroOrNegative() {
        assertThatThrownBy(() -> calculator.calculateFee(2, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(2, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}