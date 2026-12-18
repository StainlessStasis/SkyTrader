package io.github.stainlessstasis.skytrader;

import io.github.stainlessstasis.skytrader.trader.SkyTraderSpawner;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.server.permissions.Permissions;

public class FabricCommands {
    public static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("skytrader")
                    .requires(Commands.hasPermission(new PermissionCheck.Require(
                            new Permission.HasCommandLevel(PermissionLevel.byId(2)))))
                    .then(Commands.literal("forcespawn")
                            .executes(context -> {
                                SkyTraderSpawner.forceSpawn(context.getSource().getPlayer(), context.getSource().getLevel());
                                return 1;
                            })
                    )
            );
        });
    }
}
