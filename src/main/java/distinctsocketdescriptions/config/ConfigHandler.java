package distinctsocketdescriptions.config;

import distinctsocketdescriptions.Tags;
import distinctsocketdescriptions.compat.ModLoaded;
import fermiumbooter.FermiumRegistryAPI;
import fermiumbooter.annotations.MixinConfig;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

//@Config(modid = Tags.MODID)
@MixinConfig(name = Tags.MODID, classloadEarly = true)
public class ConfigHandler {

    static {
        //Gated so a missing DDD shows the missing dependency screen instead of failing the mixin
        FermiumRegistryAPI.enqueueMixin("mixins.dsd.ddd.json", () -> FermiumRegistryAPI.isModPresent("distinctdamagedescriptions"));
        FermiumRegistryAPI.enqueueMixin("mixins.dsd.firstaid.json", ModLoaded::isFirstAidLoaded);
    }

    public static void reset() {}

//    @Mod.EventBusSubscriber(modid = Tags.MODID)
    public static class EventHandler {
        @SubscribeEvent
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if(event.getModID().equals(Tags.MODID)) {
                ConfigManager.sync(Tags.MODID, Config.Type.INSTANCE);
                ConfigHandler.reset();
            }
        }
    }
}
