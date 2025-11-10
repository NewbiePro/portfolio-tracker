package com.portfolio.tracker.common.enums;

public enum OptionType {
    CALL(1),
    PUT(2);

    private int code;
    OptionType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
