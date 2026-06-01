package com.example

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback

object AudioCircle : ModInitializer {
	override fun onInitialize() {
		HudRenderCallback.EVENT.register { context, counter ->
			Hud.renderHud(context)
		}
	}
}