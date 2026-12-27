package com.e.jarfileforloosess.module;

import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class Scaffold extends Module {
    private int previousSlot = -1;

    public Scaffold() {
        super("Scaffold", "Places blocks under your feet from the hotbar");
    }

    @Override
    protected void onEnable() {
        previousSlot = mc.player != null ? mc.player.getInventory().selectedSlot : -1;
    }

    @Override
    protected void onDisable() {
        if (mc.player != null && previousSlot >= 0) {
            mc.player.getInventory().selectedSlot = previousSlot;
        }
        previousSlot = -1;
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null) return;

        ClientPlayerEntity p = mc.player;
        BlockPos below = BlockPos.ofFloored(p.getX(), p.getY() - 1.0, p.getZ());
        if (!mc.world.getBlockState(below).isReplaceable()) return;

        int slot = findBlockSlot(p);
        if (slot == -1) return;
        p.getInventory().selectedSlot = slot;

        for (Direction d : Direction.values()) {
            BlockPos neighbor = below.offset(d);
            if (mc.world.getBlockState(neighbor).isReplaceable()) continue;

            Direction face = d.getOpposite();
            Vec3d hitPos = new Vec3d(
                    neighbor.getX() + 0.5 + face.getOffsetX() * 0.5,
                    neighbor.getY() + 0.5 + face.getOffsetY() * 0.5,
                    neighbor.getZ() + 0.5 + face.getOffsetZ() * 0.5
            );
            BlockHitResult hit = new BlockHitResult(hitPos, face, neighbor, false);

            ActionResult result = mc.interactionManager.interactBlock(p, Hand.MAIN_HAND, hit);
            if (result.isAccepted()) {
                p.swingHand(Hand.MAIN_HAND);
            }
            return;
        }
    }

    private int findBlockSlot(ClientPlayerEntity p) {
        int current = p.getInventory().selectedSlot;
        if (isPlaceable(p.getInventory().getStack(current))) return current;
        for (int i = 0; i < 9; i++) {
            if (isPlaceable(p.getInventory().getStack(i))) return i;
        }
        return -1;
    }

    private boolean isPlaceable(ItemStack stack) {
        if (stack.isEmpty() || !(stack.getItem() instanceof BlockItem bi)) return false;
        Block b = bi.getBlock();
        return !(b instanceof BlockEntityProvider) && !(b instanceof FallingBlock);
    }
}
