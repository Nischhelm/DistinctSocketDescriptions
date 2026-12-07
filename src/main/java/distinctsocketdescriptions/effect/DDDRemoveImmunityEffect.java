package distinctsocketdescriptions.effect;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import socketed.api.socket.gem.effect.activatable.activator.GenericActivator;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.target.GenericTarget;
import socketed.api.socket.gem.effect.slot.ISlotType;
import yeelp.distinctdamagedescriptions.event.classification.GatherDefensesEvent;

import javax.annotation.Nullable;
import java.util.List;

public class DDDRemoveImmunityEffect extends DDDEffect {
    public static final String TYPE_NAME = "DDD Remove Immunity";

    public DDDRemoveImmunityEffect(ISlotType slotType, GenericActivator activator, List<GenericTarget> targets, @Nullable String tooltipKey, String damageTypeName) {
        super(slotType, activator, targets, tooltipKey, damageTypeName);
    }

    @Override
    public ITextComponent getTooltipComponent() {
        return new TextComponentTranslation("dsd.tooltip.effect.removeimmunity", this.damageType.getDisplayName());
    }

    @Override
    protected boolean affectsAttacker() {
        return false;
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    @Override
    public void performEffect(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        GatherDefensesEvent event = getDefensesEvent(callback, effectTarget);
        if(event == null) return;
        if(event.hasImmunity(this.damageType)) event.removeImmunity(this.damageType);
    }
}
