package net.mcreator.thefourelements.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.thefourelements.procedures.BladeofFlamesWennLebewesenMitGegenstandGetroffenWirdProcedure;

public class BladeofFlamesItem extends Item {
	public BladeofFlamesItem() {
		super(new Item.Properties().durability(1500).fireResistant().rarity(Rarity.RARE));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		BladeofFlamesWennLebewesenMitGegenstandGetroffenWirdProcedure.execute(entity);
		return retval;
	}
}