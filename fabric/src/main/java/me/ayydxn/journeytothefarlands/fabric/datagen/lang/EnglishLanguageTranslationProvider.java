package me.ayydxn.journeytothefarlands.fabric.datagen.lang;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public final class EnglishLanguageTranslationProvider extends FabricLanguageProvider
{
    public EnglishLanguageTranslationProvider(FabricDataOutput dataOutput)
    {
        super(dataOutput);
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder)
    {
        /* -- Game Options -- */
        translationBuilder.add("journey-to-the-farlands.options.category.client", "Client Settings");
        translationBuilder.add("journey-to-the-farlands.options.client.visuals", "Visuals");
        translationBuilder.add("journey-to-the-farlands.options.client.areAtmosphericVisualsEnabled", "Enable Atmospheric Visuals");
        translationBuilder.add("journey-to-the-farlands.options.client.areAtmosphericVisualsEnabled.description", "Controls all visual effects that occur when you are in the Farlands. When disabled, some of the options below will become unavailable and the Farlands look like anywhere else in the Overworld.");
        translationBuilder.add("journey-to-the-farlands.options.client.fogIntensity", "Fog Intensity");
        translationBuilder.add("journey-to-the-farlands.options.client.fogIntensity.description", "Controls how heavily the fog changes as you go deeper into the Farlands.\n\nLower values keep the fog closer to vanilla while higher values will make visibility drop more sharply which can make exploration more difficult.");
        translationBuilder.add("journey-to-the-farlands.options.client.isSkyTintEnabled", "Enable Sky Tint");
        translationBuilder.add("journey-to-the-farlands.options.client.isSkyTintEnabled.description", "If enabled, the sky will be shifted towards a twilight color while you are inside the Farlands.\n\nDisabling this will restore the vanilla sky.");
        translationBuilder.add("journey-to-the-farlands.options.client.skyTintStrength", "Sky Tint Strength");
        translationBuilder.add("journey-to-the-farlands.options.client.skyTintStrength.description", "Determines how strongly the sky shifts towards a twilight color while you are inside the Farlands.\n\nLower values will give a subtle shift while higher values will give the full effect.");
        translationBuilder.add("journey-to-the-farlands.options.client.isBiomeTintEnabled", "Enable Biome Tint");
        translationBuilder.add("journey-to-the-farlands.options.client.isBiomeTintEnabled.description", "If enabled, grass, foliage, and water colors are changed inside the Farlands so the zone is visibly distinct from normal terrain.\n\nDisabling this will keep each biome's usual colors.");
        translationBuilder.add("journey-to-the-farlands.options.client.particleDensity", "Particle Density");
        translationBuilder.add("journey-to-the-farlands.options.client.particleDensity.description", "How many ambient anomaly particles appear in the Farlands.\n\nLower values can help with performance.");
        translationBuilder.add("journey-to-the-farlands.options.client.areCompassesGlitched", "Enable Compass Glitching");
        translationBuilder.add("journey-to-the-farlands.options.client.areCompassesGlitched.description", "Makes compass needles swing erratically while you are in the Farlands, as if the coordinates were too large for the compass to read.\n\nThis is a visual effect only and never changes where a compass actually points once you leave the Farlands.");
        translationBuilder.add("journey-to-the-farlands.options.client.compassGlitchIntensity", "Compass Glitch Intensity");
        translationBuilder.add("journey-to-the-farlands.options.client.compassGlitchIntensity.description", "Determines how wildly the compass needles swing.\n\nThe higher the value, the more unpredictably the needle will swing.");

        translationBuilder.add("journey-to-the-farlands.options.category.server", "Server Settings");
        translationBuilder.add("journey-to-the-farlands.options.category.server.tooltip", "§lNOTE:§r These settings only affect worlds that you host. When joining someone else's server, their server's settings will be used instead.");
        translationBuilder.add("journey-to-the-farlands.options.server.anomalies", "Anomalies");
        translationBuilder.add("journey-to-the-farlands.options.server.areAnomaliesEnabled", "Enable Anomalies");
        translationBuilder.add("journey-to-the-farlands.options.server.areAnomaliesEnabled.description", "Controls whether all of the anomalies on this page can occur.\n\nIf you want a purely visual, non-disruptive Farlands experience, you should disable this setting. The locations of anomalies are fixed when the world is created, so this only controls whether they currently do anything.");
        translationBuilder.add("journey-to-the-farlands.options.server.isPrecisionDriftEnabled", "Enable Precision Drift");
        translationBuilder.add("journey-to-the-farlands.options.server.isPrecisionDriftEnabled.description", "If enabled, a small position jitter is added to entities that are in the Farlands, imitating the precision loss that happens at extreme coordinates.\n\nMovement stays playable, but you may notice slight shaking and imprecise positioning.");
        translationBuilder.add("journey-to-the-farlands.options.server.precisionDriftStrength", "Precision Drift Strength");
        translationBuilder.add("journey-to-the-farlands.options.server.precisionDriftStrength.description", "Determines how strong the position jitter is.\n\nLower values are barely noticeable, while higher values can make doing precise movements noticeably harder.");
        translationBuilder.add("journey-to-the-farlands.options.server.areGravityPocketsEnabled", "Enable Gravity Pockets");
        translationBuilder.add("journey-to-the-farlands.options.server.areGravityPocketsEnabled.description", "If enabled, small regions where gravity behaves oddly, capable of pulling or lifting players and items slightly, can appear.\n\nThese pockets are fixed in place when a world is created, so you can find them, remember them, and avoid them.");
        translationBuilder.add("journey-to-the-farlands.options.server.gravityPocketStrength", "Gravity Pocket Strength");
        translationBuilder.add("journey-to-the-farlands.options.server.gravityPocketStrength.description", "How strong the gravity effect is inside of a gravity pocket.\n\nLower values add a gentle drift, and higher values can fling things noticeably.");
        translationBuilder.add("journey-to-the-farlands.options.server.isRedstoneJitterEnabled", "Enable Redstone Jitter");
        translationBuilder.add("journey-to-the-farlands.options.server.isRedstoneJitterEnabled.description", "If enabled, redstone components inside of the Farlands will occasionally fire a tick early or late.\n\nThis can cause redstone circuits built there to behave unreliably, so if you are building redstone contraptions that require specific tick timings, you'll most likely want to turn this off.");
        translationBuilder.add("journey-to-the-farlands.options.server.redstoneJitterMaxTicks", "Redstone Jitter Max Ticks");
        translationBuilder.add("journey-to-the-farlands.options.server.redstoneJitterMaxTicks.description", "The largest number of game ticks a redstone signal can be shifted by, early or late.");
        translationBuilder.add("journey-to-the-farlands.options.server.redstoneJitterMaxTicks.value.single", "%d Tick");
        translationBuilder.add("journey-to-the-farlands.options.server.redstoneJitterMaxTicks.value.multiple", "%d Ticks");
    }
}
