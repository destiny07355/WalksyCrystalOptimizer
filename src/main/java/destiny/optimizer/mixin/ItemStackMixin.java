package destiny.optimizer.mixin;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Suppress the hand-bobbing animation that occurs when the selected item
 * changes. This prevents visual jitter during rapid crystal placement.
 */
@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(method = "getBobbingAnimationTime", at = @At("HEAD"), cancellable = true)
    private void stopBobbingAnimation(CallbackInfoReturnable<Integer> info) {
        info.setReturnValue(0);
    }
}

