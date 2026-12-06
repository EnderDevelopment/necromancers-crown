package com.example.blackking;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("blackking").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "The Black King rises: silver crown, three glowing gems (blue, cyan, purple), black hoodie with blue and purple stripes."), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
