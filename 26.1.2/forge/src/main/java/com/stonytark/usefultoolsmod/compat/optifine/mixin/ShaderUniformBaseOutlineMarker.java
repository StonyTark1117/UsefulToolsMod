package com.stonytark.usefultoolsmod.compat.optifine.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "net.optifine.shaders.uniform.ShaderUniformBase", remap = false)
public abstract class ShaderUniformBaseOutlineMarker { }
