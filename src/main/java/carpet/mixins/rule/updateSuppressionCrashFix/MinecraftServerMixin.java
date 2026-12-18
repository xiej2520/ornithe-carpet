package carpet.mixins.rule.updateSuppressionCrashFix;

import carpet.CarpetSettings;
import carpet.helpers.ThrowableSuppression;
import carpet.utils.Messenger;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.crash.CrashException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @WrapOperation(
            method = "tickWorlds",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/world/ServerWorld;tick()V"
            )
    )
    private void catchTickSuppression(ServerWorld instance, Operation<Void> original) {
        if (CarpetSettings.updateSuppressionCrashFix) {
            try {
                original.call(instance);
            } catch (CrashException e) {
                Throwable throwable = e.getCause();
                if (throwable instanceof ThrowableSuppression) {
                    Messenger.print_server_message(((MinecraftServer) (Object) this), ((ThrowableSuppression) throwable).getSuppressionMessage());
                } else {
                    throw e;
                }
            } catch (Throwable e) {
                if (e instanceof ThrowableSuppression) {
                    Messenger.print_server_message(((MinecraftServer) (Object) this), ((ThrowableSuppression) e).getSuppressionMessage());
                } else {
                    throw e;
                }
            }
        } else {
            original.call(instance);
        }
    }

    @WrapOperation(
            method = "tickWorlds",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/world/ServerWorld;tickEntities()V"
            )
    )
    private void catchTickEntitiesSuppression(ServerWorld instance, Operation<Void> original) {
        if (CarpetSettings.updateSuppressionCrashFix) {
            try {
                original.call(instance);
            } catch (CrashException e) {
                Throwable throwable = e.getCause();
                if (throwable instanceof ThrowableSuppression) {
                    Messenger.print_server_message(((MinecraftServer) (Object) this), ((ThrowableSuppression) throwable).getSuppressionMessage());
                } else {
                    throw e;
                }
            } catch (Throwable e) {
                if (e instanceof ThrowableSuppression) {
                    Messenger.print_server_message(((MinecraftServer) (Object) this), ((ThrowableSuppression) e).getSuppressionMessage());
                } else {
                    throw e;
                }
            }
        } else {
            original.call(instance);
        }
    }
}
