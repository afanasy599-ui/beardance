package dev.pulse.beardance.mixin;

import dev.pulse.beardance.BearDanceClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public abstract class PlayerEntityModelMixin {
    @Inject(method = "setAngles", at = @At("TAIL"))
    private void beardance$applyLocalDance(PlayerEntityRenderState state, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!BearDanceClient.isDancing() || client.player == null || state.id != client.player.getId()) {
            return;
        }

        PlayerEntityModel model = (PlayerEntityModel) (Object) this;
        float phase = BearDanceClient.getDanceTicks() * ((float) (Math.PI * 2.0) / 48.0F);
        float sway = (float) Math.sin(phase);
        float step = (float) Math.sin(phase * 2.0F);
        float bounce = (float) Math.abs(Math.sin(phase * 2.0F));

        // Arms held across the belly, with a small rhythmic bounce.
        model.rightArm.pitch = -1.18F + 0.10F * bounce;
        model.leftArm.pitch = -1.12F + 0.10F * bounce;
        model.rightArm.yaw = -0.52F - 0.06F * sway;
        model.leftArm.yaw = 0.52F - 0.06F * sway;
        model.rightArm.roll = 0.24F;
        model.leftArm.roll = -0.24F;

        // Side-to-side body groove and alternating forward foot kicks.
        model.body.roll = 0.10F * sway;
        model.body.pitch = 0.04F + 0.035F * bounce;
        model.leftLeg.pitch = -0.62F * Math.max(0.0F, step);
        model.rightLeg.pitch = 0.62F * Math.max(0.0F, -step);
        model.leftLeg.yaw = 0.04F * sway;
        model.rightLeg.yaw = -0.04F * sway;

        model.head.roll = -0.045F * sway;
        model.head.pitch += 0.025F * bounce;

        // Keep the visible outer skin layers aligned with the animated limbs.
        model.leftSleeve.pitch = model.leftArm.pitch;
        model.leftSleeve.yaw = model.leftArm.yaw;
        model.leftSleeve.roll = model.leftArm.roll;
        model.rightSleeve.pitch = model.rightArm.pitch;
        model.rightSleeve.yaw = model.rightArm.yaw;
        model.rightSleeve.roll = model.rightArm.roll;
        model.leftPants.pitch = model.leftLeg.pitch;
        model.leftPants.yaw = model.leftLeg.yaw;
        model.rightPants.pitch = model.rightLeg.pitch;
        model.rightPants.yaw = model.rightLeg.yaw;
    }
}
