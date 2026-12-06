package dev.areamaterials;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.item.HoneycombItem;

import java.util.IdentityHashMap;
import java.util.Map;

/** Explicit vanilla treatment families; unrelated materials and different shapes stay distinct. */
public final class BlockVariantFamilies {
    private BlockVariantFamilies() {}

    public static boolean isRelatedVariant(BlockState expected, BlockState actual) {
        Block wanted = expected.getBlock();
        Block placed = actual.getBlock();
        if (wanted == placed) return false;
        return Families.BASE_BLOCKS.getOrDefault(wanted, wanted) == Families.BASE_BLOCKS.getOrDefault(placed, placed);
    }

    private static final class Families {
        // Immutable after construction: Litematica also classifies overlays on its chunk worker threads.
        static final Map<Block, Block> BASE_BLOCKS = create();

        private static Map<Block, Block> create() {
            Map<Block, Block> result = new IdentityHashMap<>();
            // The game's oxidation chains preserve block/slab/stair/etc. form automatically.
            WeatheringCopper.NEXT_BY_BLOCK.get().forEach((before, after) -> {
                result.put(before, WeatheringCopper.getFirst(before));
                result.put(after, WeatheringCopper.getFirst(after));
            });
            HoneycombItem.WAX_OFF_BY_BLOCK.get().forEach((waxed, unwaxed) ->
                    result.put(waxed, WeatheringCopper.getFirst(unwaxed)));
            // Vanilla 26.3 moved axe stripping into BlockTransformers. These are its exact pairs,
            // including poplar, keeping species and log/wood/stem/hyphae forms separate.
            result.put(Blocks.STRIPPED_OAK_WOOD, Blocks.OAK_WOOD);
            result.put(Blocks.STRIPPED_OAK_LOG, Blocks.OAK_LOG);
            result.put(Blocks.STRIPPED_DARK_OAK_WOOD, Blocks.DARK_OAK_WOOD);
            result.put(Blocks.STRIPPED_DARK_OAK_LOG, Blocks.DARK_OAK_LOG);
            result.put(Blocks.STRIPPED_PALE_OAK_WOOD, Blocks.PALE_OAK_WOOD);
            result.put(Blocks.STRIPPED_PALE_OAK_LOG, Blocks.PALE_OAK_LOG);
            result.put(Blocks.STRIPPED_POPLAR_WOOD, Blocks.POPLAR_WOOD);
            result.put(Blocks.STRIPPED_POPLAR_LOG, Blocks.POPLAR_LOG);
            result.put(Blocks.STRIPPED_ACACIA_WOOD, Blocks.ACACIA_WOOD);
            result.put(Blocks.STRIPPED_ACACIA_LOG, Blocks.ACACIA_LOG);
            result.put(Blocks.STRIPPED_CHERRY_WOOD, Blocks.CHERRY_WOOD);
            result.put(Blocks.STRIPPED_CHERRY_LOG, Blocks.CHERRY_LOG);
            result.put(Blocks.STRIPPED_BIRCH_WOOD, Blocks.BIRCH_WOOD);
            result.put(Blocks.STRIPPED_BIRCH_LOG, Blocks.BIRCH_LOG);
            result.put(Blocks.STRIPPED_JUNGLE_WOOD, Blocks.JUNGLE_WOOD);
            result.put(Blocks.STRIPPED_JUNGLE_LOG, Blocks.JUNGLE_LOG);
            result.put(Blocks.STRIPPED_SPRUCE_WOOD, Blocks.SPRUCE_WOOD);
            result.put(Blocks.STRIPPED_SPRUCE_LOG, Blocks.SPRUCE_LOG);
            result.put(Blocks.STRIPPED_WARPED_STEM, Blocks.WARPED_STEM);
            result.put(Blocks.STRIPPED_WARPED_HYPHAE, Blocks.WARPED_HYPHAE);
            result.put(Blocks.STRIPPED_CRIMSON_STEM, Blocks.CRIMSON_STEM);
            result.put(Blocks.STRIPPED_CRIMSON_HYPHAE, Blocks.CRIMSON_HYPHAE);
            result.put(Blocks.STRIPPED_MANGROVE_WOOD, Blocks.MANGROVE_WOOD);
            result.put(Blocks.STRIPPED_MANGROVE_LOG, Blocks.MANGROVE_LOG);
            result.put(Blocks.STRIPPED_BAMBOO_BLOCK, Blocks.BAMBOO_BLOCK);
            return Map.copyOf(result);
        }
    }
}
