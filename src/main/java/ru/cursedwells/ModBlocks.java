
package ru.cursedwells;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class ModBlocks {

    public static final Block GHOST_WELL = register(
            "ghost_well",
            Block::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(2.0F)
                    .sound(SoundType.STONE)
    );

    private static Block register(
            String name,
            Function<BlockBehaviour.Properties, Block> factory,
            BlockBehaviour.Properties properties
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(
                CursedWells.MOD_ID, name
        );

        ResourceKey<Block> key =
                ResourceKey.create(Registries.BLOCK, id);

        Block block = factory.apply(properties.setId(key));

        Registry.register(BuiltInRegistries.BLOCK, key, block);

        ResourceKey<Item> itemKey =
                ResourceKey.create(Registries.ITEM, id);

        BlockItem blockItem = new BlockItem(
                block,
                new Item.Properties().setId(itemKey)
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                blockItem
        );

        return block;
    }

    public static void initialize() {
    }
}
