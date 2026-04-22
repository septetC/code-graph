package com.qrx.common.constant;

/**
 * 业务常量类
 *
 * <p>定义业务级别的常量，包括业务状态码、错误码、业务枚举等</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class BusinessConstant {

    /**
     * 私有构造函数，防止实例化
     */
    private BusinessConstant() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 通用业务错误码范围：1000-1999
     */
    public static final class CommonErrorCode {
        private CommonErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int SUCCESS = 1000;
        public static final int FAILED = 1001;
        public static final int INVALID_PARAMETER = 1002;
        public static final int MISSING_PARAMETER = 1003;
        public static final int UNAUTHORIZED = 1004;
        public static final int FORBIDDEN = 1005;
        public static final int NOT_FOUND = 1006;
        public static final int CONFLICT = 1007;
        public static final int RESOURCE_LOCKED = 1008;
        public static final int OPERATION_TIMEOUT = 1009;
        public static final int SERVICE_UNAVAILABLE = 1010;
        public static final int DATA_VALIDATION_FAILED = 1011;
        public static final int DUPLICATE_DATA = 1012;
    }

    /**
     * 用户业务错误码范围：2000-2999
     */
    public static final class UserErrorCode {
        private UserErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int USER_NOT_FOUND = 2000;
        public static final int USER_ALREADY_EXISTS = 2001;
        public static final int USERNAME_PASSWORD_ERROR = 2002;
        public static final int USERNAME_ALREADY_EXISTS = 2003;
        public static final int EMAIL_ALREADY_EXISTS = 2004;
        public static final int PHONE_ALREADY_EXISTS = 2005;
        public static final int PASSWORD_ERROR = 2006;
        public static final int PASSWORD_SAME = 2007;
        public static final int OLD_PASSWORD_ERROR = 2008;
        public static final int USER_DISABLED = 2009;
        public static final int USER_DELETED = 2010;
        public static final int USER_EXPIRED = 2011;
        public static final int TOKEN_EXPIRED = 2012;
        public static final int TOKEN_INVALID = 2013;
        public static final int TOKEN_REFRESH_FAILED = 2014;
        public static final int VERIFICATION_CODE_ERROR = 2015;
        public static final int VERIFICATION_CODE_EXPIRED = 2016;
        public static final int VERIFICATION_CODE_SEND_FAILED = 2017;
        public static final int EMAIL_NOT_VERIFIED = 2018;
        public static final int PHONE_NOT_VERIFIED = 2019;
        public static final int INSUFFICIENT_PERMISSIONS = 2020;
    }

    /**
     * 订单业务错误码范围：3000-3999
     */
    public static final class OrderErrorCode {
        private OrderErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int ORDER_NOT_FOUND = 3000;
        public static final int ORDER_ALREADY_EXISTS = 3001;
        public static final int ORDER_STATUS_ERROR = 3002;
        public static final int ORDER_CANNOT_CANCEL = 3003;
        public static final int ORDER_CANNOT_MODIFY = 3004;
        public static final int ORDER_AMOUNT_ERROR = 3005;
        public static final int ORDER_ITEM_NOT_FOUND = 3006;
        public static final int ORDER_ITEM_QUANTITY_ERROR = 3007;
        public static final int ORDER_PAYMENT_FAILED = 3008;
        public static final int ORDER_REFUND_FAILED = 3009;
        public static final int ORDER_REFUND_AMOUNT_ERROR = 3010;
        public static final int ORDER_COMPLETED = 3011;
        public static final int ORDER_CANCELLED = 3012;
        public static final int ORDER_CLOSED = 3013;
    }

    /**
     * 支付业务错误码范围：4000-4999
     */
    public static final class PaymentErrorCode {
        private PaymentErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int PAYMENT_NOT_FOUND = 4000;
        public static final int PAYMENT_FAILED = 4001;
        public static final int PAYMENT_TIMEOUT = 4002;
        public static final int PAYMENT_AMOUNT_ERROR = 4003;
        public static final int PAYMENT_METHOD_UNSUPPORTED = 4004;
        public static final int PAYMENT_SIGNATURE_ERROR = 4005;
        public static final int PAYMENT_CHANNEL_ERROR = 4006;
        public static final int PAYMENT_CANCELLED = 4007;
        public static final int PAYMENT_REFUND_FAILED = 4008;
        public static final int PAYMENT_REFUND_AMOUNT_ERROR = 4009;
    }

    /**
     * 账户业务错误码范围：5000-5999
     */
    public static final class AccountErrorCode {
        private AccountErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int ACCOUNT_NOT_FOUND = 5000;
        public static final int ACCOUNT_ALREADY_EXISTS = 5001;
        public static final int ACCOUNT_BALANCE_ERROR = 5002;
        public static final int ACCOUNT_INSUFFICIENT_BALANCE = 5003;
        public static final int ACCOUNT_FROZEN = 5004;
        public static final int ACCOUNT_CLOSED = 5005;
        public static final int ACCOUNT_TYPE_ERROR = 5006;
        public static final int ACCOUNT_TRANSFER_FAILED = 5007;
    }

    /**
     * 商品业务错误码范围：6000-6999
     */
    public static final class ProductErrorCode {
        private ProductErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int PRODUCT_NOT_FOUND = 6000;
        public static final int PRODUCT_ALREADY_EXISTS = 6001;
        public static final int PRODUCT_OFF_SHELF = 6002;
        public static final int PRODUCT_INSUFFICIENT_STOCK = 6003;
        public static final int PRODUCT_PRICE_ERROR = 6004;
        public static final int PRODUCT_CATEGORY_ERROR = 6005;
    }

    /**
     * 消息业务错误码范围：7000-7999
     */
    public static final class MessageErrorCode {
        private MessageErrorCode() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final int MESSAGE_NOT_FOUND = 7000;
        public static final int MESSAGE_SEND_FAILED = 7001;
        public static final int MESSAGE_TEMPLATE_NOT_FOUND = 7002;
        public static final int MESSAGE_TEMPLATE_ERROR = 7003;
        public static final int MESSAGE_RECEIVER_ERROR = 7004;
    }

    /**
     * 通用业务状态
     */
    public static final class CommonStatus {
        private CommonStatus() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String ENABLE = "ENABLE";
        public static final String DISABLE = "DISABLE";
        public static final String DELETED = "DELETED";
        public static final String PENDING = "PENDING";
        public static final String APPROVED = "APPROVED";
        public static final String REJECTED = "REJECTED";
    }

    /**
     * 用户状态
     */
    public static final class UserStatus {
        private UserStatus() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String ACTIVE = "ACTIVE";
        public static final String INACTIVE = "INACTIVE";
        public static final String DISABLED = "DISABLED";
        public static final String DELETED = "DELETED";
        public static final String LOCKED = "LOCKED";
        public static final String EXPIRED = "EXPIRED";
    }

    /**
     * 订单状态
     */
    public static final class OrderStatus {
        private OrderStatus() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String PENDING = "PENDING";
        public static final String PAID = "PAID";
        public static final String SHIPPED = "SHIPPED";
        public static final String DELIVERED = "DELIVERED";
        public static final String COMPLETED = "COMPLETED";
        public static final String CANCELLED = "CANCELLED";
        public static final String CLOSED = "CLOSED";
        public static final String REFUNDING = "REFUNDING";
        public static final String REFUNDED = "REFUNDED";
    }

    /**
     * 支付状态
     */
    public static final class PaymentStatus {
        private PaymentStatus() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String PENDING = "PENDING";
        public static final String PAID = "PAID";
        public static final String FAILED = "FAILED";
        public static final String REFUNDING = "REFUNDING";
        public static final String REFUNDED = "REFUNDED";
        public static final String CANCELLED = "CANCELLED";
    }

    /**
     * 账户状态
     */
    public static final class AccountStatus {
        private AccountStatus() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String NORMAL = "NORMAL";
        public static final String FROZEN = "FROZEN";
        public static final String CLOSED = "CLOSED";
    }

    /**
     * 商品状态
     */
    public static final class ProductStatus {
        private ProductStatus() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String ON_SHELF = "ON_SHELF";
        public static final String OFF_SHELF = "OFF_SHELF";
        public static final String SOLD_OUT = "SOLD_OUT";
        public static final String DELETED = "DELETED";
    }

    /**
     * 通用业务操作
     */
    public static final class CommonOperation {
        private CommonOperation() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String CREATE = "CREATE";
        public static final String UPDATE = "UPDATE";
        public static final String DELETE = "DELETE";
        public static final String QUERY = "QUERY";
        public static final String EXPORT = "EXPORT";
        public static final String IMPORT = "IMPORT";
        public static final String ENABLE = "ENABLE";
        public static final String DISABLE = "DISABLE";
        public static final String APPROVE = "APPROVE";
        public static final String REJECT = "REJECT";
    }

    /**
     * 用户类型
     */
    public static final class UserType {
        private UserType() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String ADMIN = "ADMIN";
        public static final String USER = "USER";
        public static final String GUEST = "GUEST";
        public static final String VIP = "VIP";
    }

    /**
     * 性别
     */
    public static final class Gender {
        private Gender() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String MALE = "MALE";
        public static final String FEMALE = "FEMALE";
        public static final String UNKNOWN = "UNKNOWN";
    }

    /**
     * Yes/No标识
     */
    public static final class YesNo {
        private YesNo() {
            throw new UnsupportedOperationException("Utility class cannot be instantiated");
        }

        public static final String YES = "YES";
        public static final String NO = "NO";
        public static final int YES_VALUE = 1;
        public static final int NO_VALUE = 0;
    }
}
