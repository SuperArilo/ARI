package com.tty.ari.configuration.common;

import com.google.gson.reflect.TypeToken;
import com.tty.api.dto.gui.BaseMenu;
import com.tty.api.dto.gui.BaseDataMenu;
import com.tty.api.dto.gui.FunctionItems;
import com.tty.api.dto.gui.Mask;
import com.tty.ari.Ari;
import com.tty.ari.configuration.BaseDownloadUrlConfig;
import com.tty.ari.configuration.lang.LangConfig;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GuiConfiguration<T extends BaseMenu> extends BaseDownloadUrlConfig {

    private static final Type LIST_STRING_TYPE = new TypeToken<List<String>>() {}.getType();

    public GuiConfiguration(String path) {
        super(Ari.instance, path);
    }

    public T getMenuConfig(Class<T> type) {
        T menu = Ari.instance.getConfigurationManager().yamlConvertToObj(this.getConfiguration().saveToString(), type);
        this.resolveText(menu);
        return menu;
    }

    private void resolveText(BaseMenu menu) {
        LangConfig lang = Ari.instance.getConfigurationManager().get(LangConfig.class);
        menu.setTitle(resolveString(lang, menu.getTitle()));
        Mask mask = menu.getMask();
        if (mask != null) {
            mask.setName(resolveString(lang, mask.getName()));
            mask.setLore(resolveList(lang, mask.getLore()));
        }
        if (menu.getFunctionItems() != null) {
            for (FunctionItems functionItem : menu.getFunctionItems().values()) {
                functionItem.setName(resolveString(lang, functionItem.getName()));
                functionItem.setLore(resolveList(lang, functionItem.getLore()));
            }
        }
        if (menu instanceof BaseDataMenu dataMenu) {
            if (dataMenu.getDataItems() != null) {
                dataMenu.getDataItems().setLore(resolveList(lang, dataMenu.getDataItems().getLore()));
            }
            if (dataMenu.getPageDisable() != null) {
                dataMenu.getPageDisable().setName(resolveString(lang, dataMenu.getPageDisable().getName()));
            }
        }
    }

    private String resolveString(LangConfig lang, String raw) {
        if (raw == null || raw.isEmpty()) return raw;
        String value = lang.getValue(raw, String.class, null);
        return value != null ? value : raw;
    }

    private List<String> resolveList(LangConfig lang, List<String> raw) {
        if (raw == null || raw.isEmpty()) return raw;
        List<String> result = new ArrayList<>();
        for (String item : raw) {
            if (item == null || item.isEmpty()) {
                result.add(item);
                continue;
            }
            if (lang.getConfiguration().isList(item)) {
                List<String> listValue = lang.getValue(item, LIST_STRING_TYPE, null);
                if (listValue != null) {
                    result.addAll(listValue);
                    continue;
                }
            }
            String value = lang.getValue(item, String.class, null);
            result.add(value != null ? value : item);
        }
        return result;
    }

}
