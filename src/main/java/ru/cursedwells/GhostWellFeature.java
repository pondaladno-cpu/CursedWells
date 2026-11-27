
package ru.cursedwells;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class GhostWellFeature extends Feature<NoneFeatureConfiguration> {

    private static final BlockState WALL =
            Blocks.DEEPSLATE_BRICKS.defaultBlockState();

    private static final BlockState TRIM =
            Blocks.POLISHED_DEEPSLATE.defaultBlockState();

    private static final BlockState SHAFT =
            Blocks.COBBLED_DEEPSLATE_BRICKS.defaultBlockState();

    public GhostWellFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();

        // Проверяем, подходит ли место для колодца.
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {

                int worldX = origin.getX() + x;
                int worldZ = origin.getZ() + z;

                int surfaceY = level.getHeight(
                        Heightmap.Types.WORLD_SURFACE_WG,
                        worldX,
                        worldZ
                );

                if (Math.abs(surfaceY - origin.getY()) > 1) {
                    return false;
                }

                BlockPos ground = new BlockPos(
                        worldX,
                        origin.getY() - 1,
                        worldZ
                );

                if (!level.getBlockState(ground).isSolid()) {
                    return false;
                }

                for (int y = 0; y <= 5; y++) {
                    BlockState state = level.getBlockState(
                            new BlockPos(worldX, origin.getY() + y, worldZ)
                    );

                    if (!state.getFluidState().isEmpty()) {
                        return false;
                    }

                    if (!state.isAir() && !state.canBeReplaced()) {
                        return false;
                    }
                }
            }
        }

        // Каменные стены колодца.
        for (int y = 0; y <= 3; y++) {
            for (int x = -2; x <= 2; x++) {
                for (int z = -2; z <= 2; z++) {

                    if (Math.abs(x) == 2 || Math.abs(z) == 2) {
                        set(level, origin, x, y, z, WALL);
                    }
                }
            }
        }

        // Верхняя каменная окантовка.
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {

                if (Math.abs(x) == 2 || Math.abs(z) == 2) {
                    set(level, origin, x, 4, z, TRIM);
                }
            }
        }

        // Подземная часть шахты.
        for (int y = -1; y >= -3; y--) {
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {

                    if (Math.abs(x) == 1 || Math.abs(z) == 1) {
                        set(level, origin, x, y, z, SHAFT);
                    }
                }
            }
        }

        // Вода на дне колодца.
        set(
                level, origin, 0, -3, 0,
                Blocks.WATER.defaultBlockState()
        );

        // Четыре фонаря на стенах.
        set(level, origin, 0, 3, -2,
                Blocks.SOUL_LANTERN.defaultBlockState());

        set(level, origin, 0, 3, 2,
                Blocks.SOUL_LANTERN.defaultBlockState());

        set(level, origin, -2, 3, 0,
                Blocks.SOUL_LANTERN.defaultBlockState());

        set(level, origin, 2, 3, 0,
                Blocks.SOUL_LANTERN.defaultBlockState());

        // Подвесной фонарь внутри шахты.
        set(level, origin, 0, 3, 0,
                Blocks.CHAIN.defaultBlockState());

        set(level, origin, 0, 2, 0,
                Blocks.SOUL_LANTERN.defaultBlockState());

        return true;
    }

    private void set(
            WorldGenLevel level,
            BlockPos origin,
            int x,
            int y,
            int z,
            BlockState state
    ) {
        level.setBlock(origin.offset(x, y, z), state, 2);
    }
}
