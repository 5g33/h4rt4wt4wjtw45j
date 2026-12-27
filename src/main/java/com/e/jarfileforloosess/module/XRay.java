package com.e.jarfileforloosess.module;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

import java.util.Set;

public class XRay extends Module {
    private static final Set<Block> VISIBLE = Set.of(
            Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE,
            Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
            Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE,
            Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE, Blocks.NETHER_GOLD_ORE,
            Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE,
            Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.NETHER_QUARTZ_ORE, Blocks.ANCIENT_DEBRIS,
            Blocks.SPAWNER, Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST
    );

    private boolean addedNightVision;

    public XRay() {
        super("X-Ray", "Hides normal blocks, shows ores and chests (don't use with Sodium)");
    }

    public boolean isVisible(Block block) {
        return VISIBLE.contains(block);
    }

    @Override
    protected void onEnable() {
        reloadWorld();
    }

    @Override
    protected void onDisable() {
        if (addedNightVision && mc.player != null) {
            mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
        }
        addedNightVision = false;
        reloadWorld();
    }

    @Override
    public void onTick() {
        // Tas icinde karanlik olmasin diye client tarafli gece gorusu
        ClientPlayerEntity p = mc.player;
        StatusEffectInstance current = p.getStatusEffect(StatusEffects.NIGHT_VISION);
        if (current == null || current.getDuration() < 400) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 1200, 0, false, false, false));
            addedNightVision = true;
        }
    }

    private void reloadWorld() {
        if (mc.worldRenderer != null) {
            mc.worldRenderer.reload();
        }
    }
}
