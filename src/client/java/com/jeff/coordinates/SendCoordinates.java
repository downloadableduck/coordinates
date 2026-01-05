package com.jeff.coordinates;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public class SendCoordinates implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("sendcoordinates")
                    .executes(context -> {
                        var client = context.getSource().getClient();
                        var player = client.player;

                        assert player != null;
                        var x = (int) player.getX();
                        var y = (int) player.getY();
                        var z = (int) player.getZ();

                        String message = x + " " + y + " " + z + " ";
                        player.connection.sendChat(message);
                        return 0;
                    }));
        });
    }
}
