package com.bigfootsbackrooms;

import com.bigfootsbackrooms.blocks.BackroomsLightBlock;
import com.bigfootsbackrooms.data.DataGenerators;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mod(BigfootsBackrooms.MODID)
public class BigfootsBackrooms {
    public static final String MODID = "bigfootsbackrooms";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final Map<String, String> RENAMED_BLOCK_MAP = Map.ofEntries(
            Map.entry("yellow", "backrooms_wallpaper_1"),
            Map.entry("orange", "backrooms_wallpaper_2"),
            Map.entry("green", "backrooms_wallpaper_3"),
            Map.entry("brown", "backrooms_carpet"),
            Map.entry("blue", "backrooms_ceiling"),
            Map.entry("white", "backrooms_wallpaper_4"),
            Map.entry("cyan", "square_pool_tiles"),
            Map.entry("lime", "vertical_pool_tiles"),
            Map.entry("black", "darkness"),
            Map.entry("pink", "pool_ceiling"),
            Map.entry("purple", "pool_wall"),
            Map.entry("gray", "concrete_1"),
            Map.entry("magenta", "concrete_2"),
            Map.entry("light_gray", "concrete_3"),
            Map.entry("light_blue", "concrete_4"),
            Map.entry("red", "concrete_5")
    );

    // Block Maps
    public static final Map<String, DeferredBlock<Block>> BACKROOMS_BLOCKS = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<StairBlock>> BACKROOMS_STAIRS = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<SlabBlock>> BACKROOMS_SLABS = new LinkedHashMap<>();

    // Item Maps
    public static final Map<String, DeferredItem<BlockItem>> BACKROOMS_BLOCK_ITEMS = new LinkedHashMap<>();
    public static final Map<String, DeferredItem<BlockItem>> BACKROOMS_STAIR_ITEMS = new LinkedHashMap<>();
    public static final Map<String, DeferredItem<BlockItem>> BACKROOMS_SLAB_ITEMS = new LinkedHashMap<>();

    public static final DeferredItem<Item> TAB_ICON = ITEMS.register("tab_icon", () -> new Item(new Item.Properties()));

    // --- Block and Item Registration ---
    // Backrooms Redstone Lamp (switchable light)
    public static DeferredBlock<Block> BACKROOMS_REDSTONE_LAMP;
    public static DeferredItem<BlockItem> BACKROOMS_REDSTONE_LAMP_ITEM;

    // Always-on lights
    public static DeferredBlock<Block> BACKROOMS_LIGHT_FULL_BRIGHT;
    public static DeferredBlock<StairBlock> BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS;
    public static DeferredBlock<SlabBlock> BACKROOMS_LIGHT_FULL_BRIGHT_SLAB;

    public static DeferredBlock<Block> BACKROOMS_LIGHT_BRIGHT;
    public static DeferredBlock<StairBlock> BACKROOMS_LIGHT_BRIGHT_STAIRS;
    public static DeferredBlock<SlabBlock> BACKROOMS_LIGHT_BRIGHT_SLAB;

    public static DeferredBlock<Block> BACKROOMS_LIGHT_MEDIUM;
    public static DeferredBlock<StairBlock> BACKROOMS_LIGHT_MEDIUM_STAIRS;
    public static DeferredBlock<SlabBlock> BACKROOMS_LIGHT_MEDIUM_SLAB;

    public static DeferredBlock<Block> BACKROOMS_LIGHT_DIM;
    public static DeferredBlock<StairBlock> BACKROOMS_LIGHT_DIM_STAIRS;
    public static DeferredBlock<SlabBlock> BACKROOMS_LIGHT_DIM_SLAB;

    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_FULL_BRIGHT_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_FULL_BRIGHT_SLAB_ITEM;

    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_BRIGHT_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_BRIGHT_STAIRS_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_BRIGHT_SLAB_ITEM;

    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_MEDIUM_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_MEDIUM_STAIRS_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_MEDIUM_SLAB_ITEM;

    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_DIM_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_DIM_STAIRS_ITEM;
    public static DeferredItem<BlockItem> BACKROOMS_LIGHT_DIM_SLAB_ITEM;

    static {
        // Initialize colored blocks
        RENAMED_BLOCK_MAP.forEach((color, newName) -> {
            BlockBehaviour.Properties blockProperties;
            switch (newName) {
                case "backrooms_wallpaper_1":
                case "backrooms_wallpaper_2":
                case "backrooms_wallpaper_3":
                case "backrooms_wallpaper_4":
                    blockProperties = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.WOOD);
                    break;
                case "backrooms_carpet":
                case "backrooms_ceiling":
                    blockProperties = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.WOOL);
                    break;
                case "square_pool_tiles":
                case "vertical_pool_tiles":
                case "pool_ceiling":
                case "pool_wall":
                    blockProperties = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.COPPER);
                    break;
                case "concrete_1":
                case "concrete_2":
                case "concrete_3":
                case "concrete_4":
                case "concrete_5":
                    blockProperties = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.STONE);
                    break;
                case "darkness":
                    blockProperties = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.EMPTY);
                    break;
                default:
                    blockProperties = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA);
                    break;
            }

            DeferredBlock<Block> registeredBlock = BLOCKS.register(newName, () -> new Block(blockProperties));
            BACKROOMS_BLOCKS.put(newName, registeredBlock);
            BACKROOMS_BLOCK_ITEMS.put(newName, ITEMS.register(newName, () -> new BlockItem(registeredBlock.get(), new Item.Properties())));

            String stairsName = newName + "_stairs";
            DeferredBlock<StairBlock> registeredStairs = BLOCKS.register(stairsName, () -> new StairBlock(registeredBlock.get().defaultBlockState(), blockProperties));
            BACKROOMS_STAIRS.put(newName, registeredStairs);
            BACKROOMS_STAIR_ITEMS.put(newName, ITEMS.register(stairsName, () -> new BlockItem(registeredStairs.get(), new Item.Properties())));

            String slabName = newName + "_slab";
            DeferredBlock<SlabBlock> registeredSlab = BLOCKS.register(slabName, () -> new SlabBlock(blockProperties));
            BACKROOMS_SLABS.put(newName, registeredSlab);
            BACKROOMS_SLAB_ITEMS.put(newName, ITEMS.register(slabName, () -> new BlockItem(registeredSlab.get(), new Item.Properties())));
        });

        // Initialize light blocks
        BACKROOMS_REDSTONE_LAMP = BLOCKS.register("backrooms_redstone_lamp", () -> new BackroomsLightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_LAMP).sound(SoundType.AMETHYST)));
        BACKROOMS_REDSTONE_LAMP_ITEM = ITEMS.register("backrooms_redstone_lamp", () -> new BlockItem(BACKROOMS_REDSTONE_LAMP.get(), new Item.Properties()));

        BACKROOMS_LIGHT_FULL_BRIGHT = BLOCKS.register("backrooms_light_full_bright", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN).lightLevel(s -> 15).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS = BLOCKS.register("backrooms_light_full_bright_stairs", () -> new StairBlock(BACKROOMS_LIGHT_FULL_BRIGHT.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN).lightLevel(s -> 15).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_FULL_BRIGHT_SLAB = BLOCKS.register("backrooms_light_full_bright_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN).lightLevel(s -> 15).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_FULL_BRIGHT_ITEM = ITEMS.register("backrooms_light_full_bright", () -> new BlockItem(BACKROOMS_LIGHT_FULL_BRIGHT.get(), new Item.Properties()));
        BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS_ITEM = ITEMS.register("backrooms_light_full_bright_stairs", () -> new BlockItem(BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS.get(), new Item.Properties()));
        BACKROOMS_LIGHT_FULL_BRIGHT_SLAB_ITEM = ITEMS.register("backrooms_light_full_bright_slab", () -> new BlockItem(BACKROOMS_LIGHT_FULL_BRIGHT_SLAB.get(), new Item.Properties()));

        BACKROOMS_LIGHT_BRIGHT = BLOCKS.register("backrooms_light_bright", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.VERDANT_FROGLIGHT).lightLevel(s -> 12).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_BRIGHT_STAIRS = BLOCKS.register("backrooms_light_bright_stairs", () -> new StairBlock(BACKROOMS_LIGHT_BRIGHT.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.VERDANT_FROGLIGHT).lightLevel(s -> 12).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_BRIGHT_SLAB = BLOCKS.register("backrooms_light_bright_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.VERDANT_FROGLIGHT).lightLevel(s -> 12).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_BRIGHT_ITEM = ITEMS.register("backrooms_light_bright", () -> new BlockItem(BACKROOMS_LIGHT_BRIGHT.get(), new Item.Properties()));
        BACKROOMS_LIGHT_BRIGHT_STAIRS_ITEM = ITEMS.register("backrooms_light_bright_stairs", () -> new BlockItem(BACKROOMS_LIGHT_BRIGHT_STAIRS.get(), new Item.Properties()));
        BACKROOMS_LIGHT_BRIGHT_SLAB_ITEM = ITEMS.register("backrooms_light_bright_slab", () -> new BlockItem(BACKROOMS_LIGHT_BRIGHT_SLAB.get(), new Item.Properties()));

        BACKROOMS_LIGHT_MEDIUM = BLOCKS.register("backrooms_light_medium", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT).lightLevel(s -> 8).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_MEDIUM_STAIRS = BLOCKS.register("backrooms_light_medium_stairs", () -> new StairBlock(BACKROOMS_LIGHT_MEDIUM.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT).lightLevel(s -> 8).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_MEDIUM_SLAB = BLOCKS.register("backrooms_light_medium_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT).lightLevel(s -> 8).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_MEDIUM_ITEM = ITEMS.register("backrooms_light_medium", () -> new BlockItem(BACKROOMS_LIGHT_MEDIUM.get(), new Item.Properties()));
        BACKROOMS_LIGHT_MEDIUM_STAIRS_ITEM = ITEMS.register("backrooms_light_medium_stairs", () -> new BlockItem(BACKROOMS_LIGHT_MEDIUM_STAIRS.get(), new Item.Properties()));
        BACKROOMS_LIGHT_MEDIUM_SLAB_ITEM = ITEMS.register("backrooms_light_medium_slab", () -> new BlockItem(BACKROOMS_LIGHT_MEDIUM_SLAB.get(), new Item.Properties()));

        BACKROOMS_LIGHT_DIM = BLOCKS.register("backrooms_light_dim", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PEARLESCENT_FROGLIGHT).lightLevel(s -> 4).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_DIM_STAIRS = BLOCKS.register("backrooms_light_dim_stairs", () -> new StairBlock(BACKROOMS_LIGHT_DIM.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.PEARLESCENT_FROGLIGHT).lightLevel(s -> 4).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_DIM_SLAB = BLOCKS.register("backrooms_light_dim_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PEARLESCENT_FROGLIGHT).lightLevel(s -> 4).sound(SoundType.AMETHYST)));
        BACKROOMS_LIGHT_DIM_ITEM = ITEMS.register("backrooms_light_dim", () -> new BlockItem(BACKROOMS_LIGHT_DIM.get(), new Item.Properties()));
        BACKROOMS_LIGHT_DIM_STAIRS_ITEM = ITEMS.register("backrooms_light_dim_stairs", () -> new BlockItem(BACKROOMS_LIGHT_DIM_STAIRS.get(), new Item.Properties()));
        BACKROOMS_LIGHT_DIM_SLAB_ITEM = ITEMS.register("backrooms_light_dim_slab", () -> new BlockItem(BACKROOMS_LIGHT_DIM_SLAB.get(), new Item.Properties()));
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_TAB = CREATIVE_MODE_TABS.register("backrooms_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.bigfootsbackrooms"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> TAB_ICON.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                List<Item> fullBlocks = new ArrayList<>();
                List<Item> stairs = new ArrayList<>();
                List<Item> slabs = new ArrayList<>();

                // Collect all colored blocks
                RENAMED_BLOCK_MAP.values().stream()
                        .sorted(Comparator.comparing(name -> BACKROOMS_BLOCK_ITEMS.get(name).get().getDescription().getString()))
                        .forEach(name -> fullBlocks.add(BACKROOMS_BLOCK_ITEMS.get(name).get()));

                // Add light full blocks
                fullBlocks.add(BACKROOMS_REDSTONE_LAMP_ITEM.get());
                fullBlocks.add(BACKROOMS_LIGHT_FULL_BRIGHT_ITEM.get());
                fullBlocks.add(BACKROOMS_LIGHT_BRIGHT_ITEM.get());
                fullBlocks.add(BACKROOMS_LIGHT_MEDIUM_ITEM.get());
                fullBlocks.add(BACKROOMS_LIGHT_DIM_ITEM.get());

                // Collect all colored stairs
                RENAMED_BLOCK_MAP.values().stream()
                        .sorted(Comparator.comparing(name -> BACKROOMS_STAIR_ITEMS.get(name).get().getDescription().getString()))
                        .forEach(name -> stairs.add(BACKROOMS_STAIR_ITEMS.get(name).get()));

                // Add light stairs
                stairs.add(BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS_ITEM.get());
                stairs.add(BACKROOMS_LIGHT_BRIGHT_STAIRS_ITEM.get());
                stairs.add(BACKROOMS_LIGHT_MEDIUM_STAIRS_ITEM.get());
                stairs.add(BACKROOMS_LIGHT_DIM_STAIRS_ITEM.get());

                // Collect all colored slabs
                RENAMED_BLOCK_MAP.values().stream()
                        .sorted(Comparator.comparing(name -> BACKROOMS_SLAB_ITEMS.get(name).get().getDescription().getString()))
                        .forEach(name -> slabs.add(BACKROOMS_SLAB_ITEMS.get(name).get()));

                // Add light slabs
                slabs.add(BACKROOMS_LIGHT_FULL_BRIGHT_SLAB_ITEM.get());
                slabs.add(BACKROOMS_LIGHT_BRIGHT_SLAB_ITEM.get());
                slabs.add(BACKROOMS_LIGHT_MEDIUM_SLAB_ITEM.get());
                slabs.add(BACKROOMS_LIGHT_DIM_SLAB_ITEM.get());

                // Sort all lists alphabetically by display name
                fullBlocks.sort(Comparator.comparing(item -> item.getDescription().getString()));
                stairs.sort(Comparator.comparing(item -> item.getDescription().getString()));
                slabs.sort(Comparator.comparing(item -> item.getDescription().getString()));

                // Add all sorted lists to the output
                fullBlocks.forEach(output::accept);
                stairs.forEach(output::accept);
                slabs.forEach(output::accept);
            }).build());


    public BigfootsBackrooms(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");
    }
}
