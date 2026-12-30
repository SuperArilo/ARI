package com.tty.ari.enumType.lang;

import com.tty.api.enumType.PlaceholderTypeEnum;

public enum PlaceholderDebug implements PlaceholderTypeEnum {

    COUNT_UNRESOLVED("cache_count"),
    ENTITY_UNRESOLVED("entity_name"),
    SCOPE_UNRESOLVED("entity_scope"),
    ID_UNRESOLVED("entity_id"),
    SINGLES_UNRESOLVED("single_count"),
    COLLECTIONS_UNRESOLVED("collection_count");

    private final String type;

    PlaceholderDebug(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }

}