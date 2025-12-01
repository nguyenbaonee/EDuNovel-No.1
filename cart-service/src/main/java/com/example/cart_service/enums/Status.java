package com.example.cart_service.enums;

public enum Status {
    ACTIVE(1),
    DELETED(0);

    private int code;

    Status(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
