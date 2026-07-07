package com.nxddyka.Tothink.item;

import com.nxddyka.Tothink.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class MindfulnessCardsItem extends Item {
    private static int globalRegionIndex = 0;

    public MindfulnessCardsItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, net.minecraft.world.InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            ServerLevel meditationLevel = serverPlayer.getServer().getLevel(ModDimensions.MEDITATION_LEVEL_KEY);
            if (meditationLevel == null) {
                player.sendSystemMessage(Component.translatable("message.to_think.error_dimension_not_found"));
                return InteractionResultHolder.fail(stack);
            }

            if (!MindfulnessCardsData.isInitialized(stack)) {
                int nextIndex = globalRegionIndex++;
                MindfulnessCardsData.setRegionIndex(stack, nextIndex);
                MindfulnessCardsData.setInitialized(stack, true);
                BlockPos center = MindfulnessCardsData.getRegionCenter(stack);
                player.sendSystemMessage(Component.translatable("message.to_think.cards_initialized", nextIndex + 1, center.getX(), center.getZ()));
            }

            BlockPos center = MindfulnessCardsData.getRegionCenter(stack);
            BlockPos spawnPos = center.above(10);
            serverPlayer.teleportTo(meditationLevel, spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 0.0f, 0.0f);
            player.sendSystemMessage(Component.translatable("message.to_think.cards_teleported"));
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        Level level = context.getLevel();

        if (!level.isClientSide && player != null) {
            Block block = level.getBlockState(context.getClickedPos()).getBlock();
            MindfulnessCardsData.setSelectedBlock(stack, block);
            player.sendSystemMessage(Component.translatable("message.to_think.cards_block_selected", block.getName().getString()));
        }

        return InteractionResult.SUCCESS;
    }
}