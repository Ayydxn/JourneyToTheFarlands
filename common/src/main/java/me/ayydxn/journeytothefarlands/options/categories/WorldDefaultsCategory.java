package me.ayydxn.journeytothefarlands.options.categories;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import me.ayydxn.journeytothefarlands.options.GameOptionsCategory;
import me.ayydxn.journeytothefarlands.options.JourneyToTheFarlandsGameOptions;
import me.ayydxn.journeytothefarlands.options.JourneyToTheFarlandsWorldSettings;
import me.ayydxn.journeytothefarlands.options.util.YACLOptionFactory;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public final class WorldDefaultsCategory implements GameOptionsCategory
{
    // Shared with the Create World tab so the names, descriptions, and value labels only exist once.
    private static final String KEY_PREFIX = "journey-to-the-farlands.options.world.";

    @Override
    public ConfigCategory createYACLCategory(@NotNull JourneyToTheFarlandsGameOptions gameOptions)
    {
        JourneyToTheFarlandsWorldSettings worldDefaults = gameOptions.worldDefaults;
        JourneyToTheFarlandsWorldSettings hardcodedDefaults = JourneyToTheFarlandsGameOptions.defaults().worldDefaults;

        Option<JourneyToTheFarlandsWorldSettings.NoiseTarget> noiseTargetOption = YACLOptionFactory.enumCycle(
                KEY_PREFIX + "noiseTarget", JourneyToTheFarlandsWorldSettings.NoiseTarget.class,
                hardcodedDefaults.noiseTarget,
                () -> worldDefaults.noiseTarget,
                newValue -> worldDefaults.noiseTarget = newValue
        );

        Option<JourneyToTheFarlandsWorldSettings.FarlandsMode> farlandsModeOption = YACLOptionFactory.enumCycle(
                KEY_PREFIX + "mode", JourneyToTheFarlandsWorldSettings.FarlandsMode.class,
                hardcodedDefaults.mode,
                () -> worldDefaults.mode,
                newValue -> worldDefaults.mode = newValue
        );

        Option<Integer> startCoordinateOption = YACLOptionFactory.intField(
                KEY_PREFIX + "farlandsStartCoordinate",
                hardcodedDefaults.farlandsStartCoordinate,
                () -> worldDefaults.farlandsStartCoordinate,
                newValue -> worldDefaults.farlandsStartCoordinate = newValue,
                JourneyToTheFarlandsWorldSettings.MIN_START_COORDINATE, JourneyToTheFarlandsWorldSettings.MAX_START_COORDINATE
        );

        // Mode is locked to Accelerated while the target needs it, and the start distance only matters in Accelerated mode.
        Runnable refreshAvailability = () ->
        {
            boolean isModeForced = JourneyToTheFarlandsWorldSettings.NORMAL_NOISE_REQUIRES_ACCELERATED &&
                    noiseTargetOption.pendingValue() == JourneyToTheFarlandsWorldSettings.NoiseTarget.NORMAL_NOISE;

            // Only request a change when needed: requestSet notifies listeners, so an unconditional call could recurse.
            if (isModeForced && farlandsModeOption.pendingValue() != JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED)
                farlandsModeOption.requestSet(JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED);

            farlandsModeOption.setAvailable(!isModeForced);
            startCoordinateOption.setAvailable(farlandsModeOption.pendingValue() == JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED);
        };

        noiseTargetOption.addEventListener((option, event) -> refreshAvailability.run());
        farlandsModeOption.addEventListener((option, event) -> refreshAvailability.run());

        refreshAvailability.run();

        OptionGroup generationGroup = OptionGroup.createBuilder()
                .name(Component.translatable(KEY_PREFIX + "generation"))
                .option(noiseTargetOption)
                .option(farlandsModeOption)
                .option(startCoordinateOption)
                .option(YACLOptionFactory.toggle(
                        KEY_PREFIX + "generateStructures",
                        hardcodedDefaults.generateStructures,
                        () -> worldDefaults.generateStructures,
                        newValue -> worldDefaults.generateStructures = newValue
                ))
                .option(YACLOptionFactory.toggle(
                        KEY_PREFIX + "generateAnomalies",
                        hardcodedDefaults.generateAnomalies,
                        () -> worldDefaults.generateAnomalies,
                        newValue -> worldDefaults.generateAnomalies = newValue
                ))
                .build();

        OptionGroup dimensionsGroup = OptionGroup.createBuilder()
                .name(Component.translatable(KEY_PREFIX + "dimensions"))
                .option(YACLOptionFactory.toggle(
                        KEY_PREFIX + "overworldEnabled",
                        hardcodedDefaults.overworldEnabled,
                        () -> worldDefaults.overworldEnabled,
                        newValue -> worldDefaults.overworldEnabled = newValue
                ))
                .option(YACLOptionFactory.toggle(
                        KEY_PREFIX + "netherEnabled",
                        hardcodedDefaults.netherEnabled,
                        () -> worldDefaults.netherEnabled,
                        newValue -> worldDefaults.netherEnabled = newValue
                ))
                .option(YACLOptionFactory.toggle(
                        KEY_PREFIX + "endEnabled",
                        hardcodedDefaults.endEnabled,
                        () -> worldDefaults.endEnabled,
                        newValue -> worldDefaults.endEnabled = newValue
                ))
                .build();

        return ConfigCategory.createBuilder()
                .name(Component.translatable("journey-to-the-farlands.options.category.worldDefaults"))
                .tooltip(Component.translatable("journey-to-the-farlands.options.category.worldDefaults.tooltip"))
                .group(generationGroup)
                .group(dimensionsGroup)
                .build();
    }
}
