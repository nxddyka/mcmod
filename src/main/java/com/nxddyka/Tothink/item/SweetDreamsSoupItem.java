package com.nxddyka.Tothink.item;

import com.nxddyka.Tothink.effect.ModEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SweetDreamsSoupItem extends Item {
    public SweetDreamsSoupItem(Properties properties) {
        super(properties.food(new FoodProperties.Builder()
                .nutrition(8)
                .saturationMod(1.0f)
                .alwaysEat()
                .build()));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        entity.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.SWEET_DREAMS.get(), 600, 0));
        
        if (!level.isClientSide && entity instanceof net.minecraft.world.entity.player.Player player) {
            player.addItem(new ItemStack(ModItems.SOBERING_AGENT.get()));
        }
        
        return super.finishUsingItem(stack, level, entity);
    }
}