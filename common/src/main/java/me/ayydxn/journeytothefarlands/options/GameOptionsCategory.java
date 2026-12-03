package me.ayydxn.journeytothefarlands.options;

import dev.isxander.yacl3.api.ConfigCategory;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface GameOptionsCategory
{
    ConfigCategory createYACLCategory(@NotNull JourneyToTheFarlandsGameOptions gameOptions);
}
