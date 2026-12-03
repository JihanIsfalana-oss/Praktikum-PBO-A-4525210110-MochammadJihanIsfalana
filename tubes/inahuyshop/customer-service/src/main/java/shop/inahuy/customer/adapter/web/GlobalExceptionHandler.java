package shop.inahuy.customer.adapter.web;

import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import shop.inahuy.customer.exception.CatalogUnavailableException;
import shop.inahuy.customer.exception.CustomerNotFoundException;
import shop.inahuy.customer.exception.OrderNotFoundException;
import shop.inahuy.customer.exception.PaymentFailedException;
import shop.inahuy.customer.exception.ProductNotActiveException;
import shop.inahuy.customer.exception.ProductNotFoundException;
import shop.inahuy.customer.exception.ReadingTrialExpiredException;
import shop.inahuy.customer.exception.VoucherRejectedException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, Object>> productNotFound(ProductNotFoundException ex) {
        return error(HttpStatus.NOT_FOUND, ex.getMessage(), "productId", ex.getProductId());
    }

    @ExceptionHandler(ProductNotActiveException.class)
    public ResponseEntity<Map<String, Object>> productNotActive(ProductNotActiveException ex) {
        return error(HttpStatus.CONFLICT, ex.getMessage(), "productId", ex.getProductId());
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, Object>> customerNotFound(CustomerNotFoundException ex) {
        return error(HttpStatus.NOT_FOUND, ex.getMessage(), "customerId", ex.getCustomerId());
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Map<String, Object>> orderNotFound(OrderNotFoundException ex) {
        return error(HttpStatus.NOT_FOUND, ex.getMessage(), "orderId", ex.getOrderId());
    }

    @ExceptionHandler(PaymentFailedException.class)
    public ResponseEntity<Map<String, Object>> paymentFailed(PaymentFailedException ex) {
        return error(HttpStatus.PAYMENT_REQUIRED, ex.getMessage(), "orderId", ex.getOrderId());
    }

    @ExceptionHandler(ReadingTrialExpiredException.class)
    public ResponseEntity<Map<String, Object>> trialExpired(ReadingTrialExpiredException ex) {
        return error(HttpStatus.FORBIDDEN, ex.getMessage(), "expiredAt", ex.getExpiredAt().toString());
    }

    @ExceptionHandler(VoucherRejectedException.class)
    public ResponseEntity<Map<String, Object>> voucherRejected(VoucherRejectedException ex) {
        return error(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage(), "code", ex.getCode());
    }

    @ExceptionHandler(CatalogUnavailableException.class)
    public ResponseEntity<Map<String, Object>> catalogUnavailable(CatalogUnavailableException ex) {
        return error(HttpStatus.SERVICE_UNAVAILABLE, ex.getMessage(), "service", "admin-service");
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> conflict(IllegalStateException ex) {
        return error(HttpStatus.CONFLICT, ex.getMessage(), "reason", "INVALID_STATE");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> dataConflict(DataIntegrityViolationException ex) {
        return error(HttpStatus.CONFLICT, "Email sudah terdaftar", "reason", "DUPLICATE_EMAIL");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> invalid(MethodArgumentNotValidException ex) {
        return error(HttpStatus.BAD_REQUEST, "Validasi input gagal", "reason", "VALIDATION_FAILED");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> badRequest(IllegalArgumentException ex) {
        return error(HttpStatus.BAD_REQUEST, ex.getMessage(), "reason", "BAD_REQUEST");
    }

    private ResponseEntity<Map<String, Object>> error(HttpStatus status, String message, String key, Object value) {
        return ResponseEntity.status(status).body(Map.of("message", message, key, value));
    }
}