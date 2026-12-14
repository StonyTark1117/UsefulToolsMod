package com.stonytark.usefultoolsmod.compat.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "net.minecraft.client.renderer.entity.EntityRenderer", remap = false)
public abstract class EntityRendererNameplateMarker { }
