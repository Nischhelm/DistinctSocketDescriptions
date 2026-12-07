package distinctsocketdescriptions.effect.callback;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import socketed.api.socket.gem.effect.activatable.callback.IDamageSourceCallback;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import yeelp.distinctdamagedescriptions.event.classification.DDDClassificationEvent;

import javax.annotation.Nullable;

public class DDDEventCallback<T extends DDDClassificationEvent> implements IEffectCallback, IDamageSourceCallback {
    private final T event;
    @Nullable
    private final EntityLivingBase attacker;

    public DDDEventCallback(T event, @Nullable EntityLivingBase attacker) {
        this.event = event;
        this.attacker = attacker;
    }

    public T getEvent() {
        return this.event;
    }

    @Override
    public DamageSource getSource() {
        return this.event.getSource();
    }

    /**
     * @return the living attacker whose damage is modified, prioritizing the immediate attacker, null if there is none
     */
    @Nullable
    public EntityLivingBase getAttacker() {
        return this.attacker;
    }
}
