package com.jeff.coordinates;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class CoordinatesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(ClientCommandManager.literal("coordinates")
                        .executes(context -> {
                            var client = context.getSource().getClient();
                            var player = client.player;
                            assert player != null;
                            int x = (int) player.getX();
                            int y = (int) player.getY();
                            int z = (int) player.getZ();

                            String coordinates = x + " " + y + " " + z + " ";
                            context.getSource().sendFeedback(Component.literal(coordinates));
                            return 0;
                        })));
    }
}