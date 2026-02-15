/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thefourelements.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.thefourelements.item.BladeofWindItem;
import net.mcreator.thefourelements.item.BladeofNatureItem;
import net.mcreator.thefourelements.item.BladeofFrostItem;
import net.mcreator.thefourelements.item.BladeofFlamesItem;
import net.mcreator.thefourelements.TheFourElementsMod;

public class TheFourElementsModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, TheFourElementsMod.MODID);
	public static final RegistryObject<Item> BLADEOF_FLAMES;
	public static final RegistryObject<Item> BLADEOF_FROST;
	public static final RegistryObject<Item> EISKRISTALL;
	public static final RegistryObject<Item> BLADEOF_NATURE;
	public static final RegistryObject<Item> BLADEOF_WIND;
	static {
		BLADEOF_FLAMES = REGISTRY.register("bladeof_flames", BladeofFlamesItem::new);
		BLADEOF_FROST = REGISTRY.register("bladeof_frost", BladeofFrostItem::new);
		EISKRISTALL = block(TheFourElementsModBlocks.EISKRISTALL, new Item.Properties().rarity(Rarity.UNCOMMON));
		BLADEOF_NATURE = REGISTRY.register("bladeof_nature", BladeofNatureItem::new);
		BLADEOF_WIND = REGISTRY.register("bladeof_wind", BladeofWindItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}