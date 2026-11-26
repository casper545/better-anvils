package nl.example.betteranvils.mixin;

import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Anvils never wear down: "damaging" an anvil just returns the same state,
 * so it neither gets more damaged nor breaks (works for using it and for falling).
 */
@Mixin(AnvilBlock.class)
public class AnvilBlockMixin {
    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private static void betteranvils$noDamage(BlockState state, CallbackInfoReturnable<BlockState> cir) {
        cir.setReturnValue(state);
    }
}
