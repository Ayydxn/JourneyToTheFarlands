package me.ayydxn.journeytothefarlands.options.util;

import net.minecraft.network.chat.Component;

import java.util.Locale;

public final class OptionsFormatting
{
    private OptionsFormatting()
    {
    }

    public static Component getPercentValueText(float value)
    {
        String formattedValue = String.format(Locale.ROOT, "%.2f", value * 100.0f);

        return Component.literal(formattedValue + "%");
    }
}
