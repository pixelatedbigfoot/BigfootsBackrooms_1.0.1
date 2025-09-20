package com.bigfootsbackrooms;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class is now a dedicated client-side entry point.
// The @Mod annotation with dist=Dist.CLIENT ensures it only loads on the client.
@Mod(value = BigfootsBackrooms.MODID, dist = Dist.CLIENT)
public class BigfootsBackroomsClient {

    public BigfootsBackroomsClient(IEventBus modEventBus, ModContainer modContainer) {
        // Register the FMLClientSetupEvent listener to the mod event bus
        modEventBus.addListener(this::onClientSetup);

        // Register the config screen factory
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    // This method is now an instance method, not static.
    @SubscribeEvent
    public void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        BigfootsBackrooms.LOGGER.info("HELLO FROM CLIENT SETUP");
        BigfootsBackrooms.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
