package com.tty.ari.enumType.lang;

import com.tty.api.enumType.PlaceholderTypeEnum;

public enum PlaceholderMutePlayerType implements PlaceholderTypeEnum {

    MUTE_TOTAL_TIME("mute_total_time"),
    MUTE_REASON("mute_reason"),
    MUTE_OPERATOR("mute_operator"),
    MUTE_END_TIME("mute_end_time");

    private final String type;

    PlaceholderMutePlayerType(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }
}