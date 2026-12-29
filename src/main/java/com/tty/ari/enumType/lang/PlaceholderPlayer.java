package com.tty.ari.enumType.lang;

import com.tty.api.enumType.PlaceholderTypeEnum;

public enum PlaceholderPlayer implements PlaceholderTypeEnum {

    PLAYER_NAME("player_name"),
    PLAYER_WORLD("player_world"),
    PLAYER_LOCATION("player_location"),
    PLAYER_BIOME("player_biome"),
    DEATH_LOCATION("death_location"),
    SPAWN_LOCATION("spawn_location"),
    PLAYER_NAME_PREFIX("player_name_prefix"),
    PLAYER_NAME_SUFFIX("player_name_suffix"),
    PLAYER_GAME_MODE("player_game_mode");

    private final String type;

    PlaceholderPlayer(String type) {
        this.type = type;
    }

    @Override
    public String getType() {
        return this.type;
    }
}
