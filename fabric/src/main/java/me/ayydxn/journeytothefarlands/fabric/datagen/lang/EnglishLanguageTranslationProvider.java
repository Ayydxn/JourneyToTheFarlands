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
        /* -- Create World Tab -- */
        translationBuilder.add("journey-to-the-farlands.gui.createWorld.tab", "Farlands");

        translationBuilder.add("journey-to-the-farlands.options.world.noiseTarget", "Noise Target");
        translationBuilder.add("journey-to-the-farlands.options.world.noiseTarget.description", "Chooses which part of terrain generation breaks down in the Farlands. This cannot be changed after the world is created.\n\nBlended Noise affects the shape of the terrain itself, creating the classic towering walls and shredded landscapes while biomes stay recognizable.\n\nNormal Noise affects the systems that decide biomes, caves, aquifers, and surface layers, which gives more chaotic and unfamiliar results.\n\nNormal Noise always uses Accelerated mode.");
        translationBuilder.add("journey-to-the-farlands.options.world.noiseTarget.value.blended_noise", "Blended Noise");
        translationBuilder.add("journey-to-the-farlands.options.world.noiseTarget.value.normal_noise", "Normal Noise");

        translationBuilder.add("journey-to-the-farlands.options.world.mode", "Mode");
        translationBuilder.add("journey-to-the-farlands.options.world.mode.description", "Determines where the Farlands begin. This cannot be changed after the world is created.\n\nAuthentic lets the terrain break down naturally, with no artificial distance. For classic terrain, this happens roughly 12.5 million blocks from the origin.\n\nAccelerated starts the Farlands at the distance you choose below, so you don't have to travel millions of blocks to see them.");
        translationBuilder.add("journey-to-the-farlands.options.world.mode.value.authentic", "Authentic");
        translationBuilder.add("journey-to-the-farlands.options.world.mode.value.accelerated", "Accelerated");

        translationBuilder.add("journey-to-the-farlands.options.world.farlandsStartCoordinate", "Farlands Start Distance (Blocks)");
        translationBuilder.add("journey-to-the-farlands.options.world.farlandsStartCoordinate.description", "How far from the world origin, in blocks, the Farlands begin when using Accelerated mode.\n\nSmaller values let you reach them quickly, while larger values keep them further away.\n\nThis has no effect in Authentic mode, and it cannot be changed after the world is created.");

        translationBuilder.add("journey-to-the-farlands.options.world.overworldEnabled", "Overworld Farlands");
        translationBuilder.add("journey-to-the-farlands.options.world.overworldEnabled.description", "Controls whether the Farlands can generate in the Overworld.\n\nA dimension with this disabled generates exactly like vanilla. This cannot be changed after the world is created.");
        translationBuilder.add("journey-to-the-farlands.options.world.netherEnabled", "Nether Farlands");
        translationBuilder.add("journey-to-the-farlands.options.world.netherEnabled.description", "Controls whether the Farlands can generate in the Nether.\n\nA dimension with this disabled generates exactly like vanilla. This cannot be changed after the world is created.");
        translationBuilder.add("journey-to-the-farlands.options.world.endEnabled", "End Farlands");
        translationBuilder.add("journey-to-the-farlands.options.world.endEnabled.description", "Controls whether the Farlands can generate in the End.\n\nA dimension with this disabled generates exactly like vanilla. This cannot be changed after the world is created.");

        translationBuilder.add("journey-to-the-farlands.options.world.generateStructures", "Structures");
        translationBuilder.add("journey-to-the-farlands.options.world.generateStructures.description", "If enabled, structures can generate inside the Farlands.\n\nThis cannot be changed after the world is created.");
        translationBuilder.add("journey-to-the-farlands.options.world.generateAnomalies", "Anomalies");
        translationBuilder.add("journey-to-the-farlands.options.world.generateAnomalies.description", "If enabled, anomaly locations such as gravity pockets are placed in the Farlands when the world generates. If disabled, this world has none of them.\n\nThis cannot be changed after the world is created.");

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

        translationBuilder.add("journey-to-the-farlands.options.category.worldDefaults", "New World Defaults");
        translationBuilder.add("journey-to-the-farlands.options.category.worldDefaults.tooltip", "These are the starting values for the Farlands settings on the Create World screen.\n\nThey only affect worlds created after you change them. Each world keeps its own settings, so existing worlds are never affected.");
        translationBuilder.add("journey-to-the-farlands.options.world.generation", "Generation");
        translationBuilder.add("journey-to-the-farlands.options.world.dimensions", "Dimensions");
        translationBuilder.add("journey-to-the-farlands.options.world.content", "Content");
    }
}
