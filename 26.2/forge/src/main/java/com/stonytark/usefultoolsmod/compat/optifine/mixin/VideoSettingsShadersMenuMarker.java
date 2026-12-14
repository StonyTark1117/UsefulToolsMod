package com.stonytark.usefultoolsmod.compat.optifine.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "net.minecraft.client.gui.screens.options.VideoSettingsScreen", remap = false)
public abstract class VideoSettingsShadersMenuMarker { }
