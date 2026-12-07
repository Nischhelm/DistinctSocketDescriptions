package distinctsocketdescriptions;

import distinctsocketdescriptions.config.DefaultJsonAddons;
import distinctsocketdescriptions.effect.DDDApplyImmunityEffect;
import distinctsocketdescriptions.effect.DDDDamageEffect;
import distinctsocketdescriptions.effect.DDDRemoveImmunityEffect;
import distinctsocketdescriptions.effect.DDDResistanceEffect;
import distinctsocketdescriptions.effect.activator.DDDAttackedActivator;
import distinctsocketdescriptions.effect.activator.DDDAttackingActivator;
import socketed.api.ISocketedAddon;
import socketed.api.util.SocketedUtil;

public class DistinctSocketDescriptionsAddon implements ISocketedAddon {

    @Override
    public String getModId() {
        return DistinctSocketDescriptions.MODID;
    }

    @Override
    public void registerTypes() {
        SocketedUtil.registerActivator(DDDAttackingActivator.TYPE_NAME, DDDAttackingActivator.class, DistinctSocketDescriptions.MODID);
        SocketedUtil.registerActivator(DDDAttackedActivator.TYPE_NAME, DDDAttackedActivator.class, DistinctSocketDescriptions.MODID);

        SocketedUtil.registerEffectType(DDDDamageEffect.TYPE_NAME, DDDDamageEffect.class, DistinctSocketDescriptions.MODID);
        SocketedUtil.registerEffectType(DDDResistanceEffect.TYPE_NAME, DDDResistanceEffect.class, DistinctSocketDescriptions.MODID);
        SocketedUtil.registerEffectType(DDDApplyImmunityEffect.TYPE_NAME, DDDApplyImmunityEffect.class, DistinctSocketDescriptions.MODID);
        SocketedUtil.registerEffectType(DDDRemoveImmunityEffect.TYPE_NAME, DDDRemoveImmunityEffect.class, DistinctSocketDescriptions.MODID);
    }

    @Override
    public void registerDefaults() {
        DefaultJsonAddons.initializeBuiltinEntries();
    }
}
