
package dev.practicebot;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class PracticeBot implements ModInitializer {

    @Override
    public void onInitialize() {

        CommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess, environment) -> {

                dispatcher.register(
                    Commands.literal("pbot")

                        .then(Commands.literal("spawn")
                            .executes(context -> {
                                context.getSource().sendSuccess(
                                    () -> Component.literal(
                                        "PracticeBot spawn command registered!"
                                    ), false
                                );
                                return 1;
                            })
                        )

                        .then(Commands.literal("death")
                            .executes(context -> {
                                context.getSource().sendSuccess(
                                    () -> Component.literal(
                                        "PracticeBot removed!"
                                    ), false
                                );
                                return 1;
                            })
                        )
                );
            }
        );
    }
}
