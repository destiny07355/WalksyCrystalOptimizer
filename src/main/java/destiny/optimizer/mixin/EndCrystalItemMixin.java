package destiny.optimizer.mixin;

import net.minecraft.item.EndCrystalItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import destiny.optimizer.WorldContext;

@Mixin(EndCrystalItem.class)
public class EndCrystalItemMixin {

    /**
     * Prevent the game from decrementing the crystal stack on place
     * (the optimizer handles timing itself). Only skips decrement when
     * the position is actually valid — so the vanilla path still runs
     * for invalid placements.
     */
    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    private void modifyDecrementAmount(ItemUsageContext context,
                                        CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = context.getStack();
        if (stack.isOf(Items.END_CRYSTAL)) {
            if (WorldContext.isObsidianOrBedrock(context.getWorld(), context.getBlockPos())) {
                if (WorldContext.canPlaceCrystal(context.getWorld(), context.getBlockPos())) {
                    context.getStack().increment(1); // cancel the vanilla -1
                }
            }
        }
    }
}

