package carpet.mixins.rule.crashReportFix;

import carpet.CarpetSettings;
import net.minecraft.Bootstrap;
import net.minecraft.util.crash.CrashReport;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Bootstrap.class)
public abstract class BoostrapMixin {
    @Inject(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/Bootstrap;wrapPrintStreams()V"
            )
    )
    private static void initCrashReport(CallbackInfo ci) {
        if (CarpetSettings.crashReportFix) {
            CrashReport.of(new Exception(), "Crash Report Fix");
        }
    }
}
