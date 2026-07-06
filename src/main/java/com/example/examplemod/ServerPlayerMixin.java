package com.example.examplemod;

import com.example.examplemod.MeditationManager;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {

    @Inject(method = "isSleeping", at = @At("HEAD"), cancellable = true)
    private void forceMeditationSleep(CallbackInfoReturnable<Boolean> cir) {

        ServerPlayer player = (ServerPlayer)(Object)this;

        if (MeditationManager.MEDITATING.contains(player.getUUID())) {
            cir.setReturnValue(true);
        }
    }
}