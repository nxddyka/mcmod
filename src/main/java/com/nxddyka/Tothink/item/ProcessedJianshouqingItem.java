package com.nxddyka.Tothink.item;

import com.nxddyka.Tothink.effect.ModEffects;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ProcessedJianshouqingItem extends Item {
    public ProcessedJianshouqingItem(Properties properties) {
        super(properties.food(new FoodProperties.Builder()
                .nutrition(3)
                .saturationMod(0.8f)
                .build()));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        entity.addEffect(new net.minecraft.world.effect.MobEffectInstance(MobEffects.HUNGER, 100, 0));
        
        if (entity.getRandom().nextFloat() < 0.1f) {
            entity.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.SWEET_DREAMS.get(), 600, 0));
        }
        
        return super.finishUsingItem(stack, level, entity);
    }
}