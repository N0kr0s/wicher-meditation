package com.nokros.wichermeditation.mixin;

import com.nokros.wichermeditation.Config;
import com.nokros.wichermeditation.client.MeditationAnimationController;
import com.zigythebird.playeranim.accessors.IAnimatedPlayer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class MeditationCameraMixin {
    @Shadow protected abstract void setPosition(Vec3 position);
    @Shadow protected abstract void setRotation(float yaw, float pitch, float roll);

    @Inject(method = "setup", at = @At("TAIL"))
    private void wichermeditation$followHead(BlockGetter level, Entity entity, boolean detached,
                                           boolean reverse, float partialTick, CallbackInfo ci) {
        if (detached || !Config.FIRST_PERSON_ANIMATION.get() || !(entity instanceof LocalPlayer player) || player != Minecraft.getInstance().player) {
            return;
        }

        var controller = MeditationAnimationController.getController(player);
        if (controller == null || !controller.isActive()) {
            return;
        }

        // Camera setup precedes player rendering. Sample the same frame the arms will use.
        ((IAnimatedPlayer) player).playerAnimLib$getAnimProcessor().handleAnimations(partialTick, false);
        var head = controller.getBone("head");
        // The held pose lowers the head by 8 model pixels. Dampen the nod during the rise.
        float drop = Mth.clamp(-head.getPosY() / 8.0F, 0.0F, 1.0F);
        float bodyYaw = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
        float yaw = Mth.rotLerp(drop, player.getViewYRot(partialTick), bodyYaw);
        float pitch = Mth.lerp(drop, player.getViewXRot(partialTick), 39.0F) + head.getRotX() * Mth.RAD_TO_DEG * 0.5F;

        // Sleeping changes vanilla eye height. The meditation clip starts at standing height.
        Vec3 offset = new Vec3(head.getPosX() * 0.6F, head.getPosY(), -head.getPosZ() * 0.6F)
                .scale(player.getScale() / 16.0F).yRot(-bodyYaw * Mth.DEG_TO_RAD);
        setPosition(player.getPosition(partialTick).add(0, player.getEyeHeight(Pose.STANDING), 0).add(offset));
        setRotation(yaw, Mth.clamp(pitch, -90.0F, 90.0F), 0);
    }
}
