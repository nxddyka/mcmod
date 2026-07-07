package com.nxddyka.Tothink.effect;

import com.nxddyka.Tothink.TothinkMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, TothinkMod.MOD_ID);

    public static final RegistryObject<MobEffect> SWEET_DREAMS = EFFECTS.register("sweet_dreams",
            () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFC0CB) {
                @Override
                public void applyEffectTick(LivingEntity entity, int amplifier) {
                    if (entity.level().isClientSide) {
                        return;
                    }
                }

                @Override
                public boolean isDurationEffectTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }
            });
}