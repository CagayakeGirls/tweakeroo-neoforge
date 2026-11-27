package team.cagayakegirls.tweakerge.network;

import fi.dy.masa.malilib.network.IPluginClientPlayHandler;
import fi.dy.masa.tweakeroo.network.ServuxTweaksHandler;
import fi.dy.masa.tweakeroo.network.ServuxTweaksPacket;

public class PayloadHandler {
    public static void onInit() {
        ServuxTweaksHandler.getInstance().registerPlayPayload(
                ServuxTweaksPacket.Payload.ID, ServuxTweaksPacket.Payload.CODEC, IPluginClientPlayHandler.BOTH_CLIENT);
    }
}
