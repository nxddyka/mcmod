package com.nxddyka.Tothink.item;

import com.nxddyka.Tothink.effect.ModEffects;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SoberingAgentItem extends Item {
    public SoberingAgentItem(Properties properties) {
        super(properties.food(new FoodProperties.Builder()
                .nutrition(1)
                .saturationMod(0.1f)
                .alwaysEat()
                .build()));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        entity.removeEffect(ModEffects.SWEET_DREAMS.get());
        entity.addEffect(new net.minecraft.world.effect.MobEffectInstance(MobEffects.BLINDNESS, 20, 0));
        return super.finishUsingItem(stack, level, entity);
    }
}