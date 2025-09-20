package com.bigfootsbackrooms.data;

import com.bigfootsbackrooms.BigfootsBackrooms;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.apache.commons.lang3.text.WordUtils;

public class ModLanguageProvider extends LanguageProvider {

    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, BigfootsBackrooms.MODID, locale);
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.bigfootsbackrooms", "Bigfoot's Backrooms");
        add(BigfootsBackrooms.TAB_ICON.get(), "Backrooms Icon");

        // Loop through the renamed blocks to add translations for all variants
        BigfootsBackrooms.RENAMED_BLOCK_MAP.forEach((color, newInternalName) -> {
            String baseDisplayName = WordUtils.capitalize(newInternalName.replace('_', ' '));

            // Original Blocks
            add(BigfootsBackrooms.BACKROOMS_BLOCK_ITEMS.get(newInternalName).get(), baseDisplayName);
            add(BigfootsBackrooms.BACKROOMS_STAIR_ITEMS.get(newInternalName).get(), baseDisplayName + " Stairs");
            add(BigfootsBackrooms.BACKROOMS_SLAB_ITEMS.get(newInternalName).get(), baseDisplayName + " Slab");
        });

        // Add the new light block names
        add(BigfootsBackrooms.BACKROOMS_REDSTONE_LAMP_ITEM.get(), "Backrooms Redstone Lamp");

        add(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_ITEM.get(), "Backrooms Light (Full Bright)");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_STAIRS_ITEM.get(), "Backrooms Light (Full Bright) Stairs");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_FULL_BRIGHT_SLAB_ITEM.get(), "Backrooms Light (Full Bright) Slab");

        add(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_ITEM.get(), "Backrooms Light (Bright)");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_STAIRS_ITEM.get(), "Backrooms Light (Bright) Stairs");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_BRIGHT_SLAB_ITEM.get(), "Backrooms Light (Bright) Slab");

        add(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_ITEM.get(), "Backrooms Light (Medium)");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_STAIRS_ITEM.get(), "Backrooms Light (Medium) Stairs");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_MEDIUM_SLAB_ITEM.get(), "Backrooms Light (Medium) Slab");

        add(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_ITEM.get(), "Backrooms Light (Dim)");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_STAIRS_ITEM.get(), "Backrooms Light (Dim) Stairs");
        add(BigfootsBackrooms.BACKROOMS_LIGHT_DIM_SLAB.get(), "Backrooms Light (Dim) Slab");
    }
}
