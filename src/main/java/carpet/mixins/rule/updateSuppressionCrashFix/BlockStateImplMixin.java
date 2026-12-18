package carpet.mixins.rule.updateSuppressionCrashFix;

import carpet.CarpetSettings;
import carpet.helpers.ThrowableSuppression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.state.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.block.state.StateDefinition$BlockStateImpl")
public abstract class BlockStateImplMixin {
    @WrapOperation(
            method = "getAnalogSignal",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/block/Block;getAnalogSignal(Lnet/minecraft/block/state/BlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I"
            )
    )
    private int wrapCCESuppression(Block instance, BlockState state, World world, BlockPos pos, Operation<Integer> original) {
        if (CarpetSettings.updateSuppressionCrashFix && instance instanceof ShulkerBoxBlock) {
            try {
                return original.call(instance, state, world, pos);
            } catch (ClassCastException e) {
                throw new ThrowableSuppression.ClassCastSuppression(e.toString(), world, pos);
            }
        } else {
            return original.call(instance, state, world, pos);
        }
    }
}
