package carpet.mixins.rule.repeaterHalfDelay;

import carpet.CarpetSettings;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.DiodeBlock;
import net.minecraft.block.RedstoneOreBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DiodeBlock.class)
public abstract class DiodeBlockMixin {
    // comparator overrides these two method, so its fine not to check whether this is repeater
    @ModifyExpressionValue(
            method = "checkOutputState",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/block/DiodeBlock;getDelay(Lnet/minecraft/block/state/BlockState;)I"
            )
    )
    private int halfDelay(int original, @Local(argsOnly = true) World world, @Local(argsOnly = true) BlockPos pos) {
        if (CarpetSettings.repeaterHalfDelay && world.getBlockState(pos.down()).getBlock() instanceof RedstoneOreBlock) {
            return Math.max(1, original / 2);
        }

        return original;
    }

    @ModifyExpressionValue(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/block/DiodeBlock;getTickingDelay(Lnet/minecraft/block/state/BlockState;)I")
    )
    private int halfTickDelay(int original, @Local(argsOnly = true) World world, @Local(argsOnly = true) BlockPos pos) {
        if (CarpetSettings.repeaterHalfDelay && world.getBlockState(pos.down()).getBlock() instanceof RedstoneOreBlock) {
            return Math.max(1, original / 2);
        }

        return original;
    }
}
