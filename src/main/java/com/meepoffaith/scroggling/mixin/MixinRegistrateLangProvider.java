package com.meepoffaith.scroggling.mixin;

import com.tterrag.registrate.fabric.BaseLangProvider;
import com.tterrag.registrate.providers.RegistrateProvider;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.CachedOutput;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import com.tterrag.registrate.providers.RegistrateLangProvider;

import java.util.concurrent.CompletableFuture;

@Mixin(RegistrateLangProvider.class)
abstract class MixinRegistrateLangProvider extends BaseLangProvider implements RegistrateProvider{
	protected MixinRegistrateLangProvider(FabricDataOutput output){
		super(output);
	}

	/**
	 * @author MEEPofFaith
	 * @reason Don't create upside-down lang. Shouldn't affect other mods, as this only exists in datagen.
	 *         Upside-down lang breaks patchouli book formatting, and isn't supported by hexdoc.
	 */
	@Overwrite(remap = false)
	public CompletableFuture<?> run(CachedOutput cache) {
		return CompletableFuture.allOf(super.run(cache));
	}
}
