package com.nxddyka.Tothink.item;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.ForgeRegistries;

public class MindfulnessCardsData {
    private static final String TAG_BLOCK_NAME = "BlockName";
    private static final String TAG_REGION_INDEX = "RegionIndex";
    private static final String TAG_IS_INITIALIZED = "IsInitialized";

    public static Block getSelectedBlock(ItemStack stack) {
        if (!stack.hasTag() || !stack.getTag().contains(TAG_BLOCK_NAME)) {
            return Blocks.SMOOTH_STONE;
        }
        String blockName = stack.getTag().getString(TAG_BLOCK_NAME);
        String[] parts = blockName.split(":");
        ResourceLocation loc = ResourceLocation.fromNamespaceAndPath(parts[0], parts[1]);
        Block block = ForgeRegistries.BLOCKS.getValue(loc);
        return block != null ? block : Blocks.SMOOTH_STONE;
    }

    public static void setSelectedBlock(ItemStack stack, Block block) {
        if (!stack.hasTag()) {
            stack.setTag(new CompoundTag());
        }
        ResourceLocation key = ForgeRegistries.BLOCKS.getKey(block);
        if (key != null) {
            stack.getTag().putString(TAG_BLOCK_NAME, key.toString());
        }
    }

    public static boolean isInitialized(ItemStack stack) {
        return stack.hasTag() && stack.getTag().getBoolean(TAG_IS_INITIALIZED);
    }

    public static void setInitialized(ItemStack stack, boolean initialized) {
        if (!stack.hasTag()) {
            stack.setTag(new CompoundTag());
        }
        stack.getTag().putBoolean(TAG_IS_INITIALIZED, initialized);
    }

    public static int getRegionIndex(ItemStack stack) {
        if (!stack.hasTag()) {
            return 0;
        }
        return stack.getTag().getInt(TAG_REGION_INDEX);
    }

    public static void setRegionIndex(ItemStack stack, int index) {
        if (!stack.hasTag()) {
            stack.setTag(new CompoundTag());
        }
        stack.getTag().putInt(TAG_REGION_INDEX, index);
    }

    public static BlockPos getRegionCenter(ItemStack stack) {
        int index = getRegionIndex(stack);
        return calculateRegionCenter(index);
    }

    public static BlockPos calculateRegionCenter(int index) {
        int regionSize = 1000;

        if (index == 0) {
            return new BlockPos(0, 64, 0);
        }

        int ring = (int) Math.ceil((Math.sqrt(index) - 1) / 2);
        int ringStartIndex = (int) Math.pow((ring * 2 - 1), 2);
        int positionInRing = index - ringStartIndex;
        int sideLength = ring * 2;

        int x = 0, z = 0;

        if (positionInRing < sideLength) {
            x = ring * regionSize;
            z = -ring * regionSize + (positionInRing * regionSize);
        } else if (positionInRing < sideLength * 2) {
            x = ring * regionSize - ((positionInRing - sideLength) * regionSize);
            z = ring * regionSize;
        } else if (positionInRing < sideLength * 3) {
            x = -ring * regionSize;
            z = ring * regionSize - ((positionInRing - sideLength * 2) * regionSize);
        } else {
            x = -ring * regionSize + ((positionInRing - sideLength * 3) * regionSize);
            z = -ring * regionSize;
        }

        return new BlockPos(x, 64, z);
    }

    public static void generateTerrain(ItemStack stack, net.minecraft.world.level.Level level, BlockPos center) {
        Block block = getSelectedBlock(stack);
        int size = 500;
        int height = 10;

        for (int dx = -size; dx <= size; dx++) {
            for (int dz = -size; dz <= size; dz++) {
                for (int dy = 0; dy < height; dy++) {
                    BlockPos pos = center.offset(dx, dy, dz);
                    level.setBlock(pos, block.defaultBlockState(), 18);
                }
            }
        }
    }
}