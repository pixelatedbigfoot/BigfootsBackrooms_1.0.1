package com.bigfootsbackrooms.data;

import com.bigfootsbackrooms.BigfootsBackrooms;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, BigfootsBackrooms.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent(BigfootsBackrooms.TAB_ICON.getId().getPath(), "item/generated")
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(BigfootsBackrooms.MODID, "item/" + BigfootsBackrooms.TAB_ICON.getId().getPath()));
    }
}
