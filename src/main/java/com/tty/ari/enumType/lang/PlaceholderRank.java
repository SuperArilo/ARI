package com.tty.ari.enumType.lang;

import com.tty.api.enumType.PlaceholderTypeEnum;

public enum PlaceholderRank implements PlaceholderTypeEnum {

    ITEM_RANK_UNRESOLVED("list_item_rank");

    private final String type;

    PlaceholderRank(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }

}