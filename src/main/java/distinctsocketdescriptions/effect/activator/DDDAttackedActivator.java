package distinctsocketdescriptions.effect.activator;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import socketed.api.socket.gem.effect.activatable.condition.GenericCondition;

import javax.annotation.Nullable;

public class DDDAttackedActivator extends DDDActivator {
    public static final String TYPE_NAME = "DDD Attacked";

    public DDDAttackedActivator(@Nullable GenericCondition condition, boolean directlyActivated) {
        super(condition, directlyActivated);
    }

    @Override
    public ITextComponent getTooltipComponent() {
        return new TextComponentTranslation("socketed.tooltip.activator.attacked");
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }
}
