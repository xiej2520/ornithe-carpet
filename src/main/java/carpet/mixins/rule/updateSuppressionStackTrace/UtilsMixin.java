package carpet.mixins.rule.updateSuppressionStackTrace;

import carpet.CarpetSettings;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.util.Utils;
import net.minecraft.util.crash.CrashException;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(Utils.class)
public abstract class UtilsMixin {
    @WrapWithCondition(
            method = "run",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;fatal(Ljava/lang/String;Ljava/lang/Throwable;)V",
                    ordinal = 0
            )
    )
    private static boolean updateSuppression(Logger instance, String s, Throwable throwable) {
        if (!CarpetSettings.updateSuppressionStackTrace) {
            Throwable e = throwable.getCause();
            if (e instanceof CrashException) {
                // get actual exception if wrapped by CrashException
                e = e.getCause();
            }
            instance.error("You just caused an update suppression: {}", e.toString());
            return false;
        }

        return true;
    }
}
