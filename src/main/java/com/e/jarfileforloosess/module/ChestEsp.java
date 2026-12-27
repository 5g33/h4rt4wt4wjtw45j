package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.render.EspLayers;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.chunk.WorldChunk;

import java.util.ArrayList;
import java.util.List;

/** Sandik = kahverengi, shulker = mor, ender sandigi = mavi. Duvar arkasindan da parlar. */
public class ChestEsp extends Module {
    private static final BufferAllocator ALLOCATOR = new BufferAllocator(262144);

    private record Target(Box box, float r, float g, float b) {}

    private List<Target> targets = List.of();
    private int timer;

    public ChestEsp() {
        super("ChestEsp", "Chests brown, shulkers purple, ender chests blue (through walls)");
    }

    @Override
    protected void onDisable() {
        targets = List.of();
        timer = 0;
    }

    @Override
    public void onTick() {
        if (timer-- > 0) return;
        timer = 10;
        targets = scan();
    }

    private List<Target> scan() {
        ClientWorld world = mc.world;
        int radius = Math.min(mc.options.getClampedViewDistance(), 12);
        int pcx = mc.player.getBlockX() >> 4;
        int pcz = mc.player.getBlockZ() >> 4;

        List<Target> out = new ArrayList<>();
        for (int cx = pcx - radius; cx <= pcx + radius; cx++) {
            for (int cz = pcz - radius; cz <= pcz + radius; cz++) {
                WorldChunk chunk = world.getChunkManager().getWorldChunk(cx, cz);
                if (chunk == null) continue;

                for (BlockEntity be : chunk.getBlockEntities().values()) {
                    float[] c = colorOf(be);
                    if (c == null) continue;

                    BlockPos pos = be.getPos();
                    BlockState state = be.getCachedState();
                    VoxelShape shape = state.getOutlineShape(world, pos);
                    Box box = shape.isEmpty() ? new Box(pos) : shape.getBoundingBox().offset(pos);
                    out.add(new Target(box, c[0], c[1], c[2]));
                }
            }
        }
        return out;
    }

    private static float[] colorOf(BlockEntity be) {
        if (be instanceof EnderChestBlockEntity) return new float[]{0.20f, 0.50f, 1.00f};  // mavi
        if (be instanceof ShulkerBoxBlockEntity) return new float[]{0.65f, 0.25f, 0.95f};  // mor
        if (be instanceof ChestBlockEntity) return new float[]{0.60f, 0.38f, 0.18f};       // kahverengi
        return null;
    }

    /** Fabric WorldRenderEvents'ten cagrilir. */
    public void render(WorldRenderContext ctx) {
        if (targets.isEmpty()) return;
        MatrixStack matrices = ctx.matrixStack();
        if (matrices == null) return;

        Vec3d cam = ctx.camera().getPos();
        VertexConsumerProvider.Immediate imm = VertexConsumerProvider.immediate(ALLOCATOR);

        matrices.push();
        matrices.translate(-cam.x, -cam.y, -cam.z);

        // yari saydam dolgu (parlama)
        VertexConsumer fill = imm.getBuffer(EspLayers.FILLED);
        for (Target t : targets) {
            Box b = t.box();
            VertexRendering.drawFilledBox(matrices, fill,
                    b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ,
                    t.r(), t.g(), t.b(), 0.30f);
        }
        imm.draw(EspLayers.FILLED);

        // parlak kontur
        VertexConsumer lines = imm.getBuffer(EspLayers.LINES);
        for (Target t : targets) {
            VertexRendering.drawBox(matrices, lines, t.box(), t.r(), t.g(), t.b(), 1.0f);
        }
        imm.draw(EspLayers.LINES);

        matrices.pop();
    }
}
