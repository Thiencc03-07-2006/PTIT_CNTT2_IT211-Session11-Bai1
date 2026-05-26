package com.session11_bai1.service;

public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }

        // Tính phí theo cân nặng
        double weightFee = 50000; // Phí cơ bản cho 1kg đầu
        if (weightKg > 1) {
            // Mỗi kg tiếp theo (hoặc phân số) tính thêm 10.000 VND
            // Dùng Math.ceil để làm tròn lên phần lẻ
            double additionalKg = Math.ceil(weightKg - 1);
            weightFee += additionalKg * 10000;
        }

        // Tính phí theo khoảng cách
        double distanceFee = 0;
        if (distanceKm < 10) {
            distanceFee = 0;
        } else if (distanceKm < 50) {
            // Từ 10km đến dưới 50km: 5.000/km (tính từ km thứ 10)
            distanceFee = (distanceKm - 10) * 5000;
        } else {
            // Từ 50km trở lên: 4.000/km (tính tất cả)
            // Hoặc tính từ km thứ 50: ((distanceKm - 10) * 5000) + ((distanceKm - 50) * 1000)
            // Cách 1 (đơn giản): tính toàn bộ từ đầu
            distanceFee = distanceKm * 4000;
        }

        return weightFee + distanceFee;
    }
}