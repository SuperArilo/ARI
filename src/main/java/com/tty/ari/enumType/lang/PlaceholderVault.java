package com.tty.ari.enumType.lang;

import com.tty.api.enumType.PlaceholderTypeEnum;

public enum PlaceholderVault implements PlaceholderTypeEnum {

    COSTED_UNRESOLVED("costed"),
    PLAYER_BALANCE("player_balance"),
    CURRENCY("currency"),
    PAY_TARGET_UNRESOLVED("pay_target"),
    PAY_SENDER_UNRESOLVED("pay_sender"),
    PAY_AMOUNT_UNRESOLVED("pay_amount");

    private final String type;

    PlaceholderVault(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }

}
