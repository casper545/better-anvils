package nl.example.betteranvils.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Halves every anvil level cost (rounded up, so it never becomes 0).
 * The "Too Expensive!" limit is raised from 40 to 79 before halving, so that
 * it still shows up at the same point as before: a cost of 39 or more after halving.
 */
@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {

    @Shadow @Final private DataSlot cost;

    @ModifyConstant(method = "createResult", constant = @Constant(intValue = 40))
    private int betteranvils$raiseTooExpensiveLimit(int original) {
        return 79;
    }

    @Inject(method = "createResult", at = @At("TAIL"))
    private void betteranvils$halveCost(CallbackInfo ci) {
        int current = this.cost.get();
        if (current > 0) {
            this.cost.set((current + 1) / 2);
        }
    }
}
