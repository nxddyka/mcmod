package com.nxddyka.Tothink.event;

import com.nxddyka.Tothink.effect.ModEffects;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = "to_think")
public class EffectEventHandler {
    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        
        if (entity.hasEffect(ModEffects.SWEET_DREAMS.get())) {
            List<net.minecraft.world.effect.MobEffectInstance> harmfulEffects = new ArrayList<>();
            
            for (net.minecraft.world.effect.MobEffectInstance effectInstance : entity.getActiveEffects()) {
                if (effectInstance.getEffect().getCategory() == MobEffectCategory.HARMFUL) {
                    harmfulEffects.add(effectInstance);
                }
            }
            
            for (net.minecraft.world.effect.MobEffectInstance effectInstance : harmfulEffects) {
                entity.removeEffect(effectInstance.getEffect());
            }
        }
    }
}