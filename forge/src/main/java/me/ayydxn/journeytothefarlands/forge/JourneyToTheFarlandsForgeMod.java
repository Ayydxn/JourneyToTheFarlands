package me.ayydxn.journeytothefarlands.forge;

import dev.architectury.platform.forge.EventBuses;
import me.ayydxn.journeytothefarlands.JourneyToTheFarlandsMod;
import me.ayydxn.journeytothefarlands.client.gui.screens.JourneyToTheFarlandsOptionsScreen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(JourneyToTheFarlandsMod.MOD_ID)
public final class JourneyToTheFarlandsForgeMod
{
    public JourneyToTheFarlandsForgeMod(FMLJavaModLoadingContext javaModLoadingContext)
    {
        EventBuses.registerModEventBus(JourneyToTheFarlandsMod.MOD_ID, javaModLoadingContext.getModEventBus());

        JourneyToTheFarlandsMod.initialize();

        javaModLoadingContext.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, screen) ->
                        new JourneyToTheFarlandsOptionsScreen(screen).getHandle()));
    }
}
