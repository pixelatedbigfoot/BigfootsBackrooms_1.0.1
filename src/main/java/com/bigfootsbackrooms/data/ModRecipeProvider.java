package com.bigfootsbackrooms.data;

import com.bigfootsbackrooms.BigfootsBackrooms;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    private static final Map<String, Block> TERRACOTTA_MAP = Map.ofEntries(
            Map.entry("white", Blocks.WHITE_TERRACOTTA),
            Map.entry("orange", Blocks.ORANGE_TERRACOTTA),
            Map.entry("magenta", Blocks.MAGENTA_TERRACOTTA),
            Map.entry("light_blue", Blocks.LIGHT_BLUE_TERRACOTTA),
            Map.entry("yellow", Blocks.YELLOW_TERRACOTTA),
            Map.entry("lime", Blocks.LIME_TERRACOTTA),
            Map.entry("pink", Blocks.PINK_TERRACOTTA),
            Map.entry("gray", Blocks.GRAY_TERRACOTTA),
            Map.entry("light_gray", Blocks.LIGHT_GRAY_TERRACOTTA),
            Map.entry("cyan", Blocks.CYAN_TERRACOTTA),
            Map.entry("purple", Blocks.PURPLE_TERRACOTTA),
            Map.entry("blue", Blocks.BLUE_TERRACOTTA),
            Map.entry("brown", Blocks.BROWN_TERRACOTTA),
            Map.entry("green", Blocks.GREEN_TERRACOTTA),
            Map.entry("red", Blocks.RED_TERRACOTTA),
            Map.entry("black", Blocks.BLACK_TERRACOTTA)
    );

    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider) {
        super(pOutput, pLookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {
        // --- Stonecutter Recipes for Colored Backrooms Blocks ---
        for (Map.Entry<String, String> entry : BigfootsBackrooms.RENAMED_BLOCK_MAP.entrySet()) {
            String oldColorName = entry.getKey();
            String newInternalName = entry.getValue();

            Block backroomsBlock = BigfootsBackrooms.BACKROOMS_BLOCKS.get(newInternalName).get();
            Block terracotta = TERRACOTTA_MAP.get(oldColorName);

            SingleItemRecipeBuilder.stonecutting(Ingredient.of(terracotta), RecipeCategory.BUILDING_BLOCKS, backroomsBlock, 1)
                    .unlockedBy("has_" + name(terracotta), has(terracotta))
                    .save(pRecipeOutput, name(backroomsBlock) + "_from_stonecutting");

            Block stairs = BigfootsBackrooms.BACKROOMS_STAIRS.get(newInternalName).get();
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(backroomsBlock), RecipeCategory.BUILDING_BLOCKS, stairs, 1)
                    .unlockedBy("has_" + name(backroomsBlock), has(backroomsBlock))
                    .save(pRecipeOutput, name(stairs) + "_from_stonecutting");

            Block slab = BigfootsBackrooms.BACKROOMS_SLABS.get(newInternalName).get();
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(backroomsBlock), RecipeCategory.BUILDING_BLOCKS, slab, 2)
                    .unlockedBy("has_" + name(backroomsBlock), has(backroomsBlock))
                    .save(pRecipeOutput, name(slab) + "_from_stonecutting");
        }

        // --- Stonecutter Recipe for Backrooms Redstone Lamp ---
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(Blocks.REDSTONE_LAMP), RecipeCategory.BUILDING_BLOCKS, BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP.get(), 1)
                .unlockedBy("has_redstone_lamp", has(Blocks.REDSTONE_LAMP))
                .save(pRecipeOutput, name(BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP.get()) + "_from_redstone_lamp");
    }

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }
}
