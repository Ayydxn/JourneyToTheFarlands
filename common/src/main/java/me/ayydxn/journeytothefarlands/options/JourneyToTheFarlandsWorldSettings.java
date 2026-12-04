package me.ayydxn.journeytothefarlands.options;

import me.ayydxn.journeytothefarlands.JourneyToTheFarlandsMod;

public final class JourneyToTheFarlandsWorldSettings
{
    public static final boolean NORMAL_NOISE_REQUIRES_ACCELERATED = true;
    public static final int MIN_START_COORDINATE = 16;
    public static final int MAX_START_COORDINATE = 29_999_984;
    public static final int DEFAULT_START_COORDINATE = 12_550_821;

    public NoiseTarget noiseTarget = NoiseTarget.BLENDED_NOISE;
    public FarlandsMode mode = FarlandsMode.AUTHENTIC;
    public boolean overworldEnabled = true;
    public boolean netherEnabled = false;
    public boolean endEnabled = false;
    public boolean generateStructures = true;
    public boolean generateAnomalies = true;
    public int farlandsStartCoordinate = DEFAULT_START_COORDINATE;

    public static JourneyToTheFarlandsWorldSettings fromGlobalDefaults()
    {
        JourneyToTheFarlandsWorldSettings settings = JourneyToTheFarlandsMod.getInstance().getGameOptions().worldDefaults.copy();
        settings.sanitize();

        return settings;
    }

    public JourneyToTheFarlandsWorldSettings copy()
    {
        JourneyToTheFarlandsWorldSettings copy = new JourneyToTheFarlandsWorldSettings();
        copy.noiseTarget = this.noiseTarget;
        copy.mode = this.mode;
        copy.farlandsStartCoordinate = this.farlandsStartCoordinate;
        copy.overworldEnabled = this.overworldEnabled;
        copy.netherEnabled = this.netherEnabled;
        copy.endEnabled = this.endEnabled;
        copy.generateStructures = this.generateStructures;
        copy.generateAnomalies = this.generateAnomalies;

        return copy;
    }

    public void sanitize()
    {
        if (this.noiseTarget == null)
            this.noiseTarget = NoiseTarget.BLENDED_NOISE;

        if (this.mode == null)
            this.mode = FarlandsMode.AUTHENTIC;

        this.farlandsStartCoordinate = Math.max(MIN_START_COORDINATE, Math.min(MAX_START_COORDINATE, this.farlandsStartCoordinate));

        if (NORMAL_NOISE_REQUIRES_ACCELERATED && this.noiseTarget == NoiseTarget.NORMAL_NOISE)
            this.mode = FarlandsMode.ACCELERATED;
    }

    public enum NoiseTarget
    {
        BLENDED_NOISE,
        NORMAL_NOISE
    }

    public enum FarlandsMode
    {
        AUTHENTIC,
        ACCELERATED
    }
}
