package com.chaosthedude.naturescompass.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.chaosthedude.naturescompass.NaturesCompass;
import com.chaosthedude.naturescompass.util.NaturesCompassAngle;
import com.mojang.serialization.MapCodec;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
@Mixin(RangeSelectItemModelProperties.class)
public class RangeSelectItemModelPropertiesMixin {

	// 26.4: properties are registered into a registry passed to bootstrap() instead of a static ID_MAPPER
	@Inject(method = "bootstrap(Lnet/minecraft/core/WritableRegistry;)V", at = @At(value = "TAIL"))
	private static void registerCompassProperty(WritableRegistry<MapCodec<? extends RangeSelectItemModelProperty>> registry, CallbackInfo info) {
		Registry.register(registry, Identifier.fromNamespaceAndPath(NaturesCompass.MODID, "angle"), NaturesCompassAngle.MAP_CODEC);
	}

}
