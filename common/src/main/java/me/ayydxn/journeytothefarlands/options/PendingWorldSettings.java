package me.ayydxn.journeytothefarlands.options;

public final class PendingWorldSettings
{
    private static JourneyToTheFarlandsWorldSettings pending = JourneyToTheFarlandsWorldSettings.fromGlobalDefaults();

    private PendingWorldSettings()
    {
    }

    public static synchronized JourneyToTheFarlandsWorldSettings get()
    {
        // Created lazily so the game options are guaranteed to be loaded by the time the defaults are read.
        if (pending == null)
            pending = JourneyToTheFarlandsWorldSettings.fromGlobalDefaults();

        return pending;
    }

    public static synchronized void reset()
    {
        pending = JourneyToTheFarlandsWorldSettings.fromGlobalDefaults();
    }
}
