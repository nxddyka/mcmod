package com.nxddyka.Tothink;

import com.mojang.logging.LogUtils;
import com.nxddyka.Tothink.dimension.ModDimensions;
import com.nxddyka.Tothink.effect.ModEffects;
import com.nxddyka.Tothink.item.MindfulnessCardsData;
import com.nxddyka.Tothink.item.ModItems;
import com.nxddyka.Tothink.tab.ModCreativeModeTabs;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

@Mod(TothinkMod.MOD_ID)
public class TothinkMod
{
    public static final String MOD_ID = "to_think";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final int REGION_RADIUS = 500;
    private static final int TERRAIN_HEIGHT = 10;

    public TothinkMod(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);

        ModItems.ITEMS.register(modEventBus);
        ModEffects.EFFECTS.register(modEventBus);
        ModCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        LOGGER.info("HELLO from server starting");
    }

    @SubscribeEvent
    public void onChunkLoad(ChunkEvent.Load event) {
        if (event.getLevel() instanceof Level level && level.dimension().equals(ModDimensions.MEDITATION_LEVEL_KEY)) {
            ChunkAccess chunk = event.getChunk();
            ChunkPos chunkPos = chunk.getPos();
            int chunkX = chunkPos.x;
            int chunkZ = chunkPos.z;

            BlockPos center = findRegionCenter(chunkX, chunkZ);
            if (center == null) {
                return;
            }

            BlockState terrainBlock = Blocks.SMOOTH_STONE.defaultBlockState();
            BlockState glassBlock = Blocks.WHITE_STAINED_GLASS.defaultBlockState();
            BlockState bedrockBlock = Blocks.BEDROCK.defaultBlockState();

            for (int lx = 0; lx < 16; lx++) {
                for (int lz = 0; lz < 16; lz++) {
                    int worldX = (chunkX << 4) + lx;
                    int worldZ = (chunkZ << 4) + lz;

                    int dx = Math.abs(worldX - center.getX());
                    int dz = Math.abs(worldZ - center.getZ());

                    if (dx <= REGION_RADIUS && dz <= REGION_RADIUS) {
                        for (int y = 0; y < TERRAIN_HEIGHT; y++) {
                            BlockPos pos = new BlockPos(worldX, center.getY() + y, worldZ);
                            chunk.setBlockState(pos, terrainBlock, false);
                        }

                        if (dx == REGION_RADIUS || dz == REGION_RADIUS) {
                            for (int y = 0; y <= TERRAIN_HEIGHT; y++) {
                                BlockPos glassPos = new BlockPos(worldX, center.getY() + y, worldZ);
                                chunk.setBlockState(glassPos, glassBlock, false);
                            }
                        }

                        BlockPos bedrockPos = new BlockPos(worldX, center.getY() - 1, worldZ);
                        chunk.setBlockState(bedrockPos, bedrockBlock, false);
                    }
                }
            }
        }
    }

    private BlockPos findRegionCenter(int chunkX, int chunkZ) {
        int worldX = (chunkX << 4) + 8;
        int worldZ = (chunkZ << 4) + 8;

        for (int index = 0; index < 100; index++) {
            BlockPos center = MindfulnessCardsData.calculateRegionCenter(index);
            int dx = Math.abs(worldX - center.getX());
            int dz = Math.abs(worldZ - center.getZ());

            if (dx <= REGION_RADIUS + 8 && dz <= REGION_RADIUS + 8) {
                return center;
            }
        }
        return null;
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
}