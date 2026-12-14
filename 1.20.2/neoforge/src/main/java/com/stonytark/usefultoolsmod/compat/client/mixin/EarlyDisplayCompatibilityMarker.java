package com.stonytark.usefultoolsmod.compat.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "net.neoforged.neoforge.client.loading.NeoForgeLoadingOverlay", remap = false)
public abstract class EarlyDisplayCompatibilityMarker { }
