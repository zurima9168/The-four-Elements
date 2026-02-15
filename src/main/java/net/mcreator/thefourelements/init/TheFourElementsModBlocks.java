/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thefourelements.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.thefourelements.block.EiskristallBlock;
import net.mcreator.thefourelements.TheFourElementsMod;

public class TheFourElementsModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, TheFourElementsMod.MODID);
	public static final RegistryObject<Block> EISKRISTALL;
	static {
		EISKRISTALL = REGISTRY.register("eiskristall", EiskristallBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}