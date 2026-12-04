package me.ayydxn.journeytothefarlands.client.gui.screens;

import com.google.common.collect.Lists;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import me.ayydxn.journeytothefarlands.JourneyToTheFarlandsMod;
import me.ayydxn.journeytothefarlands.options.GameOptionsCategory;
import me.ayydxn.journeytothefarlands.options.JourneyToTheFarlandsGameOptions;
import me.ayydxn.journeytothefarlands.options.categories.ClientSettingsCategory;
import me.ayydxn.journeytothefarlands.options.categories.ServerSettingsCategory;
import me.ayydxn.journeytothefarlands.options.categories.WorldDefaultsCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class JourneyToTheFarlandsOptionsScreen
{
    private final List<GameOptionsCategory> optionsCategories = Lists.newArrayList(
            new ClientSettingsCategory(),
            new ServerSettingsCategory(),
            new WorldDefaultsCategory()
    );

    private final JourneyToTheFarlandsGameOptions gameOptions;
    private final Screen previousScreen;

    public JourneyToTheFarlandsOptionsScreen(@Nullable Screen previousScreen)
    {
        this.gameOptions = JourneyToTheFarlandsMod.getInstance().getGameOptions();
        this.previousScreen = previousScreen;
    }

    public Screen getHandle()
    {
        List<ConfigCategory> builtConfigCategories = this.optionsCategories.stream()
                .map(category -> category.createYACLCategory(this.gameOptions))
                .toList();

        return YetAnotherConfigLib.createBuilder()
                .title(Component.literal("Journey To The Farlands Options"))
                .save(this.gameOptions::save)
                .categories(builtConfigCategories)
                .build()
                .generateScreen(this.previousScreen);
    }
}
