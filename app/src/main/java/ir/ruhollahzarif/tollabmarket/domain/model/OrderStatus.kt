package ir.ruhollahzarif.tollabmarket.domain.model

enum class OrderStatus {
    PENDING,            // در انتظار پرداخت
    PAID,               // پرداخت موفق
    FAILED,             // خطای بانکی یا درگاه
    CANCELLED,          // لغو توسط کاربر یا سیستم
    REFUNDED,           // بازگشت کامل وجه
    PARTIALLY_REFUNDED  // بازگشت بخشی از وجه
}