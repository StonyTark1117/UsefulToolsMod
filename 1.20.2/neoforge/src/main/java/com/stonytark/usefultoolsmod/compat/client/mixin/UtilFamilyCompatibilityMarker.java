package com.stonytark.usefultoolsmod.compat.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = {
        "net.minecraft.Util",
        "net.minecraft.Util$1",
        "net.minecraft.Util$2",
        "net.minecraft.Util$5",
        "net.minecraft.Util$6",
        "net.minecraft.Util$7",
        "net.minecraft.Util$8",
        "net.minecraft.Util$9",
        "net.minecraft.Util$10",
        "net.minecraft.Util$11",
        "net.minecraft.Util$IdentityStrategy",
        "net.minecraft.Util$OS",
        "net.minecraft.Util$OS$1",
        "net.minecraft.Util$OS$2"
}, remap = false)
public abstract class UtilFamilyCompatibilityMarker { }
