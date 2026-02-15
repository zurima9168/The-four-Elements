/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thefourelements.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.thefourelements.TheFourElementsMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheFourElementsModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TheFourElementsMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(TheFourElementsModItems.BLADEOF_FLAMES.get());
			tabData.accept(TheFourElementsModItems.BLADEOF_FROST.get());
			tabData.accept(TheFourElementsModItems.BLADEOF_NATURE.get());
			tabData.accept(TheFourElementsModItems.BLADEOF_WIND.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(TheFourElementsModBlocks.EISKRISTALL.get().asItem());
		}
	}
}