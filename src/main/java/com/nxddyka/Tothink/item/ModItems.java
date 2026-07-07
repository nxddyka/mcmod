package com.nxddyka.Tothink.item;

import com.nxddyka.Tothink.TothinkMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TothinkMod.MOD_ID);

    public static final RegistryObject<Item> JIANSHOUQING = ITEMS.register("jianshouqing",
            () -> new JianshouqingItem(new Item.Properties()));

    public static final RegistryObject<Item> PROCESSED_JIANSHOUQING = ITEMS.register("processed_jianshouqing",
            () -> new ProcessedJianshouqingItem(new Item.Properties()));

    public static final RegistryObject<Item> SWEET_DREAMS_SOUP = ITEMS.register("sweet_dreams_soup",
            () -> new SweetDreamsSoupItem(new Item.Properties()));

    public static final RegistryObject<Item> MINDFULNESS_CARDS = ITEMS.register("mindfulness_cards",
            () -> new MindfulnessCardsItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SOBERING_AGENT = ITEMS.register("sobering_agent",
            () -> new SoberingAgentItem(new Item.Properties()));
}