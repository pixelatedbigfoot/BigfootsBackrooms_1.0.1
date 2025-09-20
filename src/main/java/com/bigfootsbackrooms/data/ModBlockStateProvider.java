package com.bigfootsbackrooms.data;

import com.bigfootsbackrooms.BigfootsBackrooms;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, BigfootsBackrooms.MODID, exFileHelper);
    }

    // Duplicated the list here to resolve the persistent access error.
    private static final List<String> COLORS = List.of("white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black");

    @Override
    protected void registerStatesAndModels() {
        // Loop through each renamed block entry to generate all block variants for it.
        COLORS.forEach(color -> {
            String newInternalName = BigfootsBackrooms.RENAMED_BLOCK_MAP.get(color);

            // --- Get all blocks for the current color/new name ---
            Block originalBlock = BigfootsBackrooms.BACKROOMS_BLOCKS.get(newInternalName).get();
            StairBlock originalStairs = BigfootsBackrooms.BACKROOMS_STAIRS.get(newInternalName).get();
            SlabBlock originalSlab = BigfootsBackrooms.BACKROOMS_SLABS.get(newInternalName).get();

            // Define the texture location based on the NEW internal name, which now matches the texture file name.
            ResourceLocation texture = modLoc("block/" + newInternalName);

            // --- Generate models for original blocks ---
            simpleBlockWithItem(originalBlock, models().cubeAll(name(originalBlock), texture));
            stairsBlock(originalStairs, texture);
            itemModels().withExistingParent(name(originalStairs), modLoc("block/" + name(originalStairs)));
            slabBlock(originalSlab, modLoc("block/" + name(originalBlock)), texture);
            itemModels().withExistingParent(name(originalSlab), modLoc("block/" + name(originalSlab)));
        });

        // --- Generate models for Backrooms Redstone Lamp ---
        ModelFile unlitModel = models().cubeAll(name(BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP.get()), modLoc("block/unlit_backrooms_light"));
        ModelFile litModel = models().cubeAll(name(BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP.get()) + "_on", modLoc("block/lit_backrooms_light"));

        getVariantBuilder(BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP.get())
                .partialState().with(BlockStateProperties.LIT, true).modelForState().modelFile(litModel).addModel()
                .partialState().with(BlockStateProperties.LIT, false).modelForState().modelFile(unlitModel).addModel();

        simpleBlockItem(BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP.get(), unlitModel);

        // --- Generate models for Always-On Lights ---
        ResourceLocation litBackroomsLightTexture = modLoc("block/lit_backrooms_light");

        // Full Bright
        simpleBlockWithItem(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT.get(), models().cubeAll(name(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT.get()), litBackroomsLightTexture));
        stairsBlock(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS.get(), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS.get())));
        slabBlock(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_SLAB.get(), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT.get())), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_SLAB.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_SLAB.get())));

        // Bright
        simpleBlockWithItem(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT.get(), models().cubeAll(name(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT.get()), litBackroomsLightTexture));
        stairsBlock(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_STAIRS.get(), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_STAIRS.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_STAIRS.get())));
        slabBlock(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_SLAB.get(), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT.get())), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_SLAB.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_SLAB.get())));

        // Medium
        simpleBlockWithItem(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM.get(), models().cubeAll(name(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM.get()), litBackroomsLightTexture));
        stairsBlock(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_STAIRS.get(), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_STAIRS.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_STAIRS.get())));
        slabBlock(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_SLAB.get(), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM.get())), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_SLAB.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_SLAB.get())));

        // Dim
        simpleBlockWithItem(BigfootsBackrooms.BACKROOMS_LIGHT_DIM.get(), models().cubeAll(name(BigfootsBackrooms.BACKROOMS_LIGHT_DIM.get()), litBackroomsLightTexture));
        stairsBlock(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_STAIRS.get(), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_STAIRS.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_STAIRS.get())));
        slabBlock(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_SLAB.get(), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_DIM.get())), litBackroomsLightTexture);
        itemModels().withExistingParent(name(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_SLAB.get()), modLoc("block/" + name(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_SLAB.get())));
    }

    private String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }
}
