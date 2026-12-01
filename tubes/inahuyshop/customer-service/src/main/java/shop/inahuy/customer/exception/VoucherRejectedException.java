package shop.inahuy.customer.exception;

public class VoucherRejectedException extends RuntimeException {

    private final String code;

    public VoucherRejectedException(String code, String reason) {
        super("Voucher " + code + " ditolak: " + reason);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}