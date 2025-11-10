package com.portfolio.tracker.common.constant;

public final class SecurityDBFieldConstants {
    private SecurityDBFieldConstants() {

    }

    public static final String ID = "id";
    public static final String TICKER = "ticker";
    public static final String NAME = "name";
    public static final String CREATED_TIME = "created_time";
    public static final String UPDATED_TIME = "updated_time";

    public final class Option {
        private Option() {

        }
        public static final String UNDERLYING_TICKER = "underlying_ticker";
        public static final String TYPE = "type";
        public static final String STRIKE = "strike";
        public static final String MATURITY = "maturity";
    }

}
