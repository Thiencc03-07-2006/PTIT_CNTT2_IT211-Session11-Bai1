# Báo Cáo Phân Tích & Thực Thi - ShippingFeeCalculator

## PHẦN 1: PHÂN TÍCH LOGIC LỖI

### 1.1 Lỗi trong cách tính phí theo cân nặng (Weight Fee)

#### Code hiện tại (SAI):
```java
if (weightKg <= 1) {
    weightFee = 50000;
} else {
    weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
}