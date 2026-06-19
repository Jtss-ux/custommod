package com.jts.custommod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class CustomPickaxeItem extends PickaxeItem {
    public CustomPickaxeItem(Tier pTier, int pAttackDamageModifier, float pAttackSpeedModifier, Properties pProperties) {
        super(pTier, pAttackDamageModifier, pAttackSpeedModifier, pProperties);
    }

    @Override
    public boolean mineBlock(ItemStack pStack, Level pLevel, BlockState pState, BlockPos pPos, LivingEntity pEntityLiving) {
        if (!pLevel.isClientSide && pEntityLiving instanceof ServerPlayer player) {
            // Get the block the player is looking at to determine the face they hit
            BlockHitResult hitResult = getPlayerPOVHitResult(pLevel, player, ClipContext.Fluid.NONE);
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                Direction hitFace = hitResult.getDirection();
                mine3x3(pStack, (ServerLevel) pLevel, pPos, player, hitFace);
            }
        }
        return super.mineBlock(pStack, pLevel, pState, pPos, pEntityLiving);
    }

    private void mine3x3(ItemStack stack, ServerLevel level, BlockPos origin, ServerPlayer player, Direction face) {
        int radius = 1;
        // Determine the plane based on the face hit
        int xMin = face.getAxis() == Direction.Axis.X ? 0 : -radius;
        int xMax = face.getAxis() == Direction.Axis.X ? 0 : radius;
        int yMin = face.getAxis() == Direction.Axis.Y ? 0 : -radius;
        int yMax = face.getAxis() == Direction.Axis.Y ? 0 : radius;
        int zMin = face.getAxis() == Direction.Axis.Z ? 0 : -radius;
        int zMax = face.getAxis() == Direction.Axis.Z ? 0 : radius;

        for (int x = xMin; x <= xMax; x++) {
            for (int y = yMin; y <= yMax; y++) {
                for (int z = zMin; z <= zMax; z++) {
                    BlockPos targetPos = origin.offset(x, y, z);
                    if (targetPos.equals(origin)) continue; // Already mined by the main action

                    BlockState targetState = level.getBlockState(targetPos);
                    // Check if block can be mined and tool is effective
                    if (targetState.getDestroySpeed(level, targetPos) >= 0 && isCorrectToolForDrops(stack, targetState)) {
                        // Destroy block and drop items correctly
                        level.destroyBlock(targetPos, true, player);
                        // Damage the tool for each extra block broken
                        stack.hurtAndBreak(1, player, (e) -> e.broadcastBreakEvent(player.getUsedItemHand()));
                    }
                }
            }
        }
    }
}
