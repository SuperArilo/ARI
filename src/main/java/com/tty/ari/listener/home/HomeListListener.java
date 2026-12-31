package com.tty.ari.listener.home;

import com.tty.api.annotations.function_type.FunctionHandler;
import com.tty.api.enumType.FunctionType;
import com.tty.api.enumType.NbtGuiValue;
import com.tty.api.listener.BaseGuiListener;
import com.tty.api.persistence.query.Query;
import com.tty.api.utils.FormatUtils;
import com.tty.ari.Ari;
import com.tty.ari.configuration.home.HomeConfig;
import com.tty.ari.dto.state.GuiState;
import com.tty.ari.dto.state.teleport.EntityToLocationState;
import com.tty.ari.entity.ServerHome;
import com.tty.ari.enumType.GuiType;
import com.tty.ari.enumType.TeleportType;
import com.tty.ari.gui.home.HomeEditor;
import com.tty.ari.gui.home.HomeList;
import com.tty.ari.states.gui.GuiManagerStateService;
import com.tty.ari.states.teleport.TeleportStateService;
import com.tty.ari.tool.ConfigUtils;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class HomeListListener extends BaseGuiListener<HomeList> {

    public HomeListListener(GuiType guiType) {
        super(Ari.instance, guiType);
    }

    @Override
    protected @NotNull FunctionHandler<HomeList> registry() {
        FunctionHandler<HomeList> registry = new FunctionHandler<>();

        registry.addSync(FunctionType.BACK, ((event, homeList, player) -> event.getInventory().close()));
        registry.addAsync(FunctionType.DATA, (event, homeList, player) -> {

            ItemStack currentItem = event.getCurrentItem();
            if (currentItem == null) return CompletableFuture.completedFuture(null);

            String homeId = Ari.instance.getNbtManager().getNbt(NbtGuiValue.GUI_DATA_ID, currentItem, PersistentDataType.STRING);
            return Ari.REPOSITORY_MANAGER.homes().forOwner(player.getUniqueId().toString())
                    .findOne(Query.of(ServerHome.class).eq(ServerHome::getHomeId, homeId))
                    .thenAccept(home -> {
                        if (home.isEmpty()) {
                            Ari.instance.getLog().error("can't find homeId: {}", homeId);
                            ConfigUtils.t("function.home.not-found", player).thenAccept(player::sendMessage);
                            return;
                        }
                        ServerHome found = home.get();
                        Ari.instance.getScheduler().runAtEntity(player, i -> {
                            if (event.isLeftClick()) {
                                try {
                                    HomeConfig homeConfig = Ari.instance.getConfigurationManager().get(HomeConfig.class);
                                    Ari.instance.getStatusManager().get(TeleportStateService.class).addState(new EntityToLocationState(
                                            player,
                                            homeConfig.getDelay(),
                                            FormatUtils.parseLocation(found.getLocation()),
                                            TeleportType.HOME));
                                } catch (IllegalArgumentException e) {
                                    Ari.instance.getLog().error(e, "invalid location for home {}: {}", homeId, found.getLocation());
                                    ConfigUtils.t("function.home.not-found", player).thenAccept(player::sendMessage);
                                }
                            } else if (event.isRightClick()) {
                                Ari.instance.getStatusManager().get(GuiManagerStateService.class).addState(new GuiState(player, new HomeEditor(player, found)));
                            }
                        }, null);
                    }).exceptionally(ex -> {
                        Ari.instance.getLog().error(ex, "error on get player homes");
                        return null;
                    }).whenComplete((i , ex) -> Ari.instance.getScheduler().runAtEntity(player, o -> event.getInventory().close(), null));
        });
        registry.addSync(FunctionType.PREV_PAGE, (event, homeList, player) -> homeList.prev());
        registry.addSync(FunctionType.NEXT_PAGE, (event, homeList, player) -> homeList.next());

        return registry;
    }

    @Override
    protected void whenClick(InventoryClickEvent event, HomeList holder) {
        event.setCancelled(true);
    }

    @Override
    protected void whenShiftClick(InventoryClickEvent event, HomeList holder) {
        event.setCancelled(true);
    }

    @Override
    protected void whenDrag(InventoryDragEvent event, HomeList holder) {
        event.setCancelled(true);
    }

}
