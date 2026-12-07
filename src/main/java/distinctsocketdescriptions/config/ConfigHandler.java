package distinctsocketdescriptions.config;

import distinctsocketdescriptions.DistinctSocketDescriptions;
import distinctsocketdescriptions.compat.ModLoaded;
import fermiumbooter.FermiumRegistryAPI;
import fermiumbooter.annotations.MixinConfig;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

//@Config(modid = DistinctSocketDescriptions.MODID)
@MixinConfig(name = DistinctSocketDescriptions.MODID, classloadEarly = true)
public class ConfigHandler {

    static {
        //Gated so a missing DDD shows the missing dependency screen instead of failing the mixin
        FermiumRegistryAPI.enqueueMixin("mixins.dsd.ddd.json", () -> FermiumRegistryAPI.isModPresent("distinctdamagedescriptions"));
        FermiumRegistryAPI.enqueueMixin("mixins.dsd.firstaid.json", ModLoaded::isFirstAidLoaded);
    }

    public static void reset() {}

//    @Mod.EventBusSubscriber(modid = DistinctSocketDescriptions.MODID)
    public static class EventHandler {
        @SubscribeEvent
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if(event.getModID().equals(DistinctSocketDescriptions.MODID)) {
                ConfigManager.sync(DistinctSocketDescriptions.MODID, Config.Type.INSTANCE);
                ConfigHandler.reset();
            }
        }
    }
}
