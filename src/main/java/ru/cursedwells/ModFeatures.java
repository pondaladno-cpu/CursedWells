
package ru.cursedwells;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.Feature;

public class ModFeatures {

    public static final Feature<?> GHOST_WELL =
            Registry.register(
                    BuiltInRegistries.FEATURE,
                    Identifier.fromNamespaceAndPath(
                            CursedWells.MOD_ID,
                            "ghost_well"
                    ),
                    new GhostWellFeature()
            );

    public static void initialize() {
    }
}
