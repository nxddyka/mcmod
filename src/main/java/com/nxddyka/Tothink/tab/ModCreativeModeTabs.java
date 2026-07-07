package com.nxddyka.Tothink.tab;

import com.nxddyka.Tothink.TothinkMod;
import com.nxddyka.Tothink.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TothinkMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TOTHINK_TAB = CREATIVE_MODE_TABS.register("tothink_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.JIANSHOUQING.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.JIANSHOUQING.get());
                        output.accept(ModItems.PROCESSED_JIANSHOUQING.get());
                        output.accept(ModItems.SWEET_DREAMS_SOUP.get());
                        output.accept(ModItems.MINDFULNESS_CARDS.get());
                        output.accept(ModItems.SOBERING_AGENT.get());
                    })
                    .build());
}