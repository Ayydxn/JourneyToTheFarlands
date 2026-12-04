package me.ayydxn.journeytothefarlands.options;

import com.google.gson.FieldNamingPolicy;
import dev.architectury.platform.Platform;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import me.ayydxn.journeytothefarlands.JourneyToTheFarlandsMod;
import net.minecraft.resources.ResourceLocation;

public final class JourneyToTheFarlandsGameOptions
{
    private static final ConfigClassHandler<JourneyToTheFarlandsGameOptions> CONFIG_CLASS_HANDLER = ConfigClassHandler.createBuilder(JourneyToTheFarlandsGameOptions.class)
            .id(new ResourceLocation(JourneyToTheFarlandsMod.MOD_ID, "journey-to-the-farlands-game-options"))
            .serializer(configClassHandler -> GsonConfigSerializerBuilder.create(configClassHandler)
                    .setPath(Platform.getConfigFolder().resolve("journey-to-the-farlands-options.json"))
                    .appendGsonBuilder(gsonBuilder -> gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.IDENTITY))
                    .build())
            .build();

    @SerialEntry
    public ClientSettings clientSettings = new ClientSettings();

    @SerialEntry
    public ServerSettings serverSettings = new ServerSettings();

    @SerialEntry
    public JourneyToTheFarlandsWorldSettings worldDefaults = new JourneyToTheFarlandsWorldSettings();

    public static JourneyToTheFarlandsGameOptions defaults()
    {
        return CONFIG_CLASS_HANDLER.defaults();
    }

    public static JourneyToTheFarlandsGameOptions load()
    {
        if (!CONFIG_CLASS_HANDLER.load())
            throw new IllegalStateException("Failed to load Journey To The Farlands' game options!");

        return CONFIG_CLASS_HANDLER.instance();
    }

    public void save()
    {
        CONFIG_CLASS_HANDLER.save();
    }

    public static final class ClientSettings
    {
        public boolean areAtmosphericVisualsEnabled = true;
        public float fogIntensity = 1.0f;
        public boolean isSkyTintEnabled = true;
        public float skyTintStrength = 1.0f;
        public boolean isBiomeTintEnabled = true;
        public float particleDensity = 1.0f;
        public boolean areCompassesGlitched = true;
        public float compassGlitchIntensity = 0.5f;
    }

    public static final class ServerSettings
    {
        public boolean isPrecisionDriftEnabled = true;
        public float precisionDriftStrength = 1.0f;
        public boolean areAnomaliesEnabled = true;
        public boolean areGravityPocketsEnabled = true;
        public float gravityPocketStrength = 1.0f;
        public boolean isRedstoneJitterEnabled = true;
        public int redstoneJitterMaxTicks = 1;
    }
}
