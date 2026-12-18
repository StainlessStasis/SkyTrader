package io.github.stainlessstasis.skytrader;

import io.github.stainlessstasis.skytrader.trader.SkyTraderSpawner;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.server.permissions.Permissions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public class NeoForgeCommands {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("skytrader")
                .requires(Commands.hasPermission(new PermissionCheck.Require(
                        new Permission.HasCommandLevel(PermissionLevel.byId(2)))))
                .then(Commands.literal("forcespawn")
                        .executes(context -> {
                            SkyTraderSpawner.forceSpawn(context.getSource().getPlayer(), context.getSource().getLevel());
                            return 1;
                        })
                )
        );
    }
}