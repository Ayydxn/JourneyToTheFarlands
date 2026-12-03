package me.ayydxn.journeytothefarlands.fabric;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.ayydxn.journeytothefarlands.client.gui.screens.JourneyToTheFarlandsOptionsScreen;

public class JourneyToTheFarlandsModMenuEntrypoint implements ModMenuApi
{
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory()
    {
        return previousScreen -> new JourneyToTheFarlandsOptionsScreen(previousScreen).getHandle();
    }
}
