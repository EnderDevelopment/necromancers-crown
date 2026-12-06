package com.example.blackking;

import net.fabricmc.api.ModInitializer;

public class BlackkingMod implements ModInitializer {
    public static final String MOD_ID = "blackking";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
