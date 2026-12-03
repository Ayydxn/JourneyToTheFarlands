package me.ayydxn.journeytothefarlands.options.categories;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import me.ayydxn.journeytothefarlands.options.GameOptionsCategory;
import me.ayydxn.journeytothefarlands.options.JourneyToTheFarlandsGameOptions;
import me.ayydxn.journeytothefarlands.options.util.OptionsFormatting;
import me.ayydxn.journeytothefarlands.options.util.YACLOptionFactory;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public final class ServerSettingsCategory implements GameOptionsCategory
{
    @Override
    public ConfigCategory createYACLCategory(@NotNull JourneyToTheFarlandsGameOptions gameOptions)
    {
        JourneyToTheFarlandsGameOptions.ServerSettings serverSettings = gameOptions.serverSettings;
        JourneyToTheFarlandsGameOptions.ServerSettings defaultServerSettings = JourneyToTheFarlandsGameOptions.defaults().serverSettings;

        Option<Boolean> areAnomaliedEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.server.areAnomaliesEnabled",
                defaultServerSettings.areAnomaliesEnabled,
                () -> serverSettings.areAnomaliesEnabled,
                newValue -> serverSettings.areAnomaliesEnabled = newValue,
                true
        );

        Option<Boolean> isPrecisionDriftEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.server.isPrecisionDriftEnabled",
                defaultServerSettings.isPrecisionDriftEnabled,
                () -> serverSettings.isPrecisionDriftEnabled,
                newValue -> serverSettings.isPrecisionDriftEnabled = newValue,
                serverSettings.areAnomaliesEnabled
        );

        Option<Float> precisionDriftStrengthOption = YACLOptionFactory.floatSlider(
                "journey-to-the-farlands.options.server.precisionDriftStrength",
                defaultServerSettings.precisionDriftStrength,
                () -> serverSettings.precisionDriftStrength,
                newValue -> serverSettings.precisionDriftStrength = newValue,
                0.0f, 2.0f, 0.01f,
                serverSettings.areAnomaliesEnabled && serverSettings.isPrecisionDriftEnabled,
                OptionsFormatting::getPercentValueText
        );

        Option<Boolean> areGravityPocketsEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.server.areGravityPocketsEnabled",
                defaultServerSettings.areGravityPocketsEnabled,
                () -> serverSettings.areGravityPocketsEnabled,
                newValue -> serverSettings.areGravityPocketsEnabled = newValue,
                serverSettings.areAnomaliesEnabled
        );

        Option<Float> gravityPocketStrengthOption = YACLOptionFactory.floatSlider(
                "journey-to-the-farlands.options.server.gravityPocketStrength",
                defaultServerSettings.gravityPocketStrength,
                () -> serverSettings.gravityPocketStrength,
                newValue -> serverSettings.gravityPocketStrength = newValue,
                0.0f, 2.0f, 0.01f,
                serverSettings.areAnomaliesEnabled && serverSettings.areGravityPocketsEnabled,
                OptionsFormatting::getPercentValueText
        );

        Option<Boolean> isRedstoneJitterEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.server.isRedstoneJitterEnabled",
                defaultServerSettings.isRedstoneJitterEnabled,
                () -> serverSettings.isRedstoneJitterEnabled,
                newValue -> serverSettings.isRedstoneJitterEnabled = newValue,
                serverSettings.areAnomaliesEnabled
        );

        Option<Integer> redstoneJitterMaxTicksOption = YACLOptionFactory.intSlider(
                "journey-to-the-farlands.options.server.redstoneJitterMaxTicks",
                defaultServerSettings.redstoneJitterMaxTicks,
                () -> serverSettings.redstoneJitterMaxTicks,
                newValue -> serverSettings.redstoneJitterMaxTicks = newValue,
                1, 4, 1,
                serverSettings.areAnomaliesEnabled && serverSettings.isRedstoneJitterEnabled,
                value -> value == 1 ? Component.translatable("journey-to-the-farlands.options.server.redstoneJitterMaxTicks.value.single", value) :
                        Component.translatable("journey-to-the-farlands.options.server.redstoneJitterMaxTicks.value.multiple", value)
        );

        YACLOptionFactory.bindAvailability(isPrecisionDriftEnabledOption, areAnomaliedEnabledOption);
        YACLOptionFactory.bindAvailability(precisionDriftStrengthOption, areAnomaliedEnabledOption, isPrecisionDriftEnabledOption);
        YACLOptionFactory.bindAvailability(areGravityPocketsEnabledOption, areAnomaliedEnabledOption);
        YACLOptionFactory.bindAvailability(gravityPocketStrengthOption, areAnomaliedEnabledOption, areGravityPocketsEnabledOption);
        YACLOptionFactory.bindAvailability(isRedstoneJitterEnabledOption, areAnomaliedEnabledOption);
        YACLOptionFactory.bindAvailability(redstoneJitterMaxTicksOption, areAnomaliedEnabledOption, isRedstoneJitterEnabledOption);

        OptionGroup anomaliesOptionsGroup = OptionGroup.createBuilder()
                .name(Component.translatable("journey-to-the-farlands.options.server.anomalies"))
                .option(areAnomaliedEnabledOption)
                .option(isPrecisionDriftEnabledOption)
                .option(precisionDriftStrengthOption)
                .option(areGravityPocketsEnabledOption)
                .option(gravityPocketStrengthOption)
                .option(isRedstoneJitterEnabledOption)
                .option(redstoneJitterMaxTicksOption)
                .build();

        return ConfigCategory.createBuilder()
                .name(Component.translatable("journey-to-the-farlands.options.category.server"))
                .tooltip(Component.translatable("journey-to-the-farlands.options.category.server.tooltip"))
                .group(anomaliesOptionsGroup)
                .build();
    }
}
