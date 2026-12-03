package me.ayydxn.journeytothefarlands;

import dev.architectury.platform.Platform;
import me.ayydxn.journeytothefarlands.options.JourneyToTheFarlandsGameOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class JourneyToTheFarlandsMod
{
    private static JourneyToTheFarlandsMod INSTANCE;

    public static final Logger LOGGER = LogManager.getLogger("Journey To The Farlands");
    public static final String MOD_ID = "journey_to_the_farlands";

    private final JourneyToTheFarlandsGameOptions gameOptions;

    public JourneyToTheFarlandsMod()
    {
        LOGGER.info("Initializing Journey To The Farlands... (Version: {})", Platform.getMod(MOD_ID).getVersion());

        this.gameOptions = JourneyToTheFarlandsGameOptions.load();
    }

    public static void initialize()
    {
        if (INSTANCE != null)
            return;

        INSTANCE = new JourneyToTheFarlandsMod();
    }

    public static JourneyToTheFarlandsMod getInstance()
    {
        if (INSTANCE == null)
            throw new IllegalStateException("Tried to access an instance of Journey To The Farlands before one was available!");

        return INSTANCE;
    }

    public JourneyToTheFarlandsGameOptions getGameOptions()
    {
        return this.gameOptions;
    }
}
