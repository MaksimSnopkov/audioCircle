package com.example.mixin;

import com.example.Hud;
import net.minecraft.client.sound.SoundListener;
import net.minecraft.client.sound.SoundListenerTransform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundListener.class)
public class SoundListenerMixin {

    @Inject(method = "setTransform", at = @At("RETURN"))
    private void onSetTransform(SoundListenerTransform transform, CallbackInfo ci) {
        Hud.updateHud(transform);
    }
}
