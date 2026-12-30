package com.tty.ari.enumType.lang;

import com.tty.api.enumType.PlaceholderTypeEnum;

public enum PlaceholderLang implements PlaceholderTypeEnum {

    LANG_CODE_UNRESOLVED("lang_code"),
    AVAILABLE_LANGS_UNRESOLVED("available_langs");

    private final String type;

    PlaceholderLang(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }

}