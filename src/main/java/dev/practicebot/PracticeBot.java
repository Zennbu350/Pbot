package dev.practicebot;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.entity.decoration.ArmorStand;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PracticeBot implements ModInitializer {

    private static ArmorStand bot;

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("pbot")
                .then(CommandManager.literal("spawn")
                    .executes(context -> {
                        var player = context.getSource().getPlayer();
                        World world = player.getWorld();

                        ArmorStand stand = new ArmorStand(
                            world,
                            player.getX() + 2,
                            player.getY(),
                            player.getZ()
                        );

                        stand.setCustomName(Text.literal("PracticeBot"));
                        stand.setCustomNameVisible(true);
                        stand.setInvulnerable(true);

                        world.spawnEntity(stand);
                        bot = stand;

                        context.getSource().sendFeedback(() -> Text.literal("PracticeBot spawned!"), false);
                        return 1;
                    })
                )
                .then(CommandManager.literal("death")
                    .executes(context -> {
                        if (bot != null) {
                            bot.discard();
                            bot = null;
                        }

                        context.getSource().sendFeedback(() -> Text.literal("PracticeBot removed!"), false);
                        return 1;
                    })
                )
            );
        });
    }
}
