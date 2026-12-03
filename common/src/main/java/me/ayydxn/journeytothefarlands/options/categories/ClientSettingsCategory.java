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

public final class ClientSettingsCategory implements GameOptionsCategory
{
    @Override
    public ConfigCategory createYACLCategory(@NotNull JourneyToTheFarlandsGameOptions gameOptions)
    {
        JourneyToTheFarlandsGameOptions.ClientSettings clientSettings = gameOptions.clientSettings;
        JourneyToTheFarlandsGameOptions.ClientSettings defaultClientSettings = JourneyToTheFarlandsGameOptions.defaults().clientSettings;

        Option<Boolean> areAtmosphericVisualsEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.client.areAtmosphericVisualsEnabled",
                defaultClientSettings.areAtmosphericVisualsEnabled,
                () -> clientSettings.areAtmosphericVisualsEnabled,
                newValue -> clientSettings.areAtmosphericVisualsEnabled = newValue,
                true
        );

        Option<Float> fogIntensityOption = YACLOptionFactory.floatSlider(
                "journey-to-the-farlands.options.client.fogIntensity",
                defaultClientSettings.fogIntensity,
                () -> clientSettings.fogIntensity,
                newValue -> clientSettings.fogIntensity = newValue,
                0.0f, 2.0f, 0.01f,
                clientSettings.areAtmosphericVisualsEnabled,
                OptionsFormatting::getPercentValueText
        );

        Option<Boolean> isSkyTintEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.client.isSkyTintEnabled",
                defaultClientSettings.isSkyTintEnabled,
                () -> clientSettings.isSkyTintEnabled,
                newValue -> clientSettings.isSkyTintEnabled = newValue,
                clientSettings.areAtmosphericVisualsEnabled
        );

        Option<Float> skyTintStrengthSetting = YACLOptionFactory.floatSlider(
                "journey-to-the-farlands.options.client.skyTintStrength",
                defaultClientSettings.skyTintStrength,
                () -> clientSettings.skyTintStrength,
                newValue -> clientSettings.skyTintStrength = newValue,
                0.0f, 1.0f, 0.01f,
                clientSettings.areAtmosphericVisualsEnabled && clientSettings.isSkyTintEnabled,
                OptionsFormatting::getPercentValueText
        );

        Option<Boolean> isBiomeTintEnabledOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.client.isBiomeTintEnabled",
                defaultClientSettings.isBiomeTintEnabled,
                () -> clientSettings.isBiomeTintEnabled,
                newValue -> clientSettings.isBiomeTintEnabled = newValue,
                clientSettings.areAtmosphericVisualsEnabled
        );

        Option<Float> particleDensityOption = YACLOptionFactory.floatSlider(
                "journey-to-the-farlands.options.client.particleDensity",
                defaultClientSettings.particleDensity,
                () -> clientSettings.particleDensity,
                newValue -> clientSettings.particleDensity = newValue,
                0.0f, 1.0f, 0.01f,
                clientSettings.areAtmosphericVisualsEnabled,
                OptionsFormatting::getPercentValueText
        );

        Option<Boolean> areCompassesGlitchedOption = YACLOptionFactory.toggle(
                "journey-to-the-farlands.options.client.areCompassesGlitched",
                defaultClientSettings.areCompassesGlitched,
                () -> clientSettings.areCompassesGlitched,
                newValue -> clientSettings.areCompassesGlitched = newValue,
                true
        );

        Option<Float> compassGlitchIntensityOption = YACLOptionFactory.floatSlider(
                "journey-to-the-farlands.options.client.compassGlitchIntensity",
                defaultClientSettings.compassGlitchIntensity,
                () -> clientSettings.compassGlitchIntensity,
                newValue -> clientSettings.compassGlitchIntensity = newValue,
                0.0f, 1.0f, 0.01f,
                clientSettings.areCompassesGlitched,
                OptionsFormatting::getPercentValueText
        );

        YACLOptionFactory.bindAvailability(fogIntensityOption, areAtmosphericVisualsEnabledOption);
        YACLOptionFactory.bindAvailability(isSkyTintEnabledOption, areAtmosphericVisualsEnabledOption);
        YACLOptionFactory.bindAvailability(skyTintStrengthSetting, areAtmosphericVisualsEnabledOption, isSkyTintEnabledOption);
        YACLOptionFactory.bindAvailability(isBiomeTintEnabledOption, areAtmosphericVisualsEnabledOption);
        YACLOptionFactory.bindAvailability(particleDensityOption, areAtmosphericVisualsEnabledOption);
        YACLOptionFactory.bindAvailability(compassGlitchIntensityOption, areCompassesGlitchedOption);

        OptionGroup visualsOptionsGroup = OptionGroup.createBuilder()
                .name(Component.translatable("journey-to-the-farlands.options.client.visuals"))
                .option(areAtmosphericVisualsEnabledOption)
                .option(fogIntensityOption)
                .option(isSkyTintEnabledOption)
                .option(skyTintStrengthSetting)
                .option(isBiomeTintEnabledOption)
                .option(particleDensityOption)
                .option(areCompassesGlitchedOption)
                .option(compassGlitchIntensityOption)
                .build();

        return ConfigCategory.createBuilder()
                .name(Component.translatable("journey-to-the-farlands.options.category.client"))
                .group(visualsOptionsGroup)
                .build();
    }
}
