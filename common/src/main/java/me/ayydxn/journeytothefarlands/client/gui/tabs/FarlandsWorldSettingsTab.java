package me.ayydxn.journeytothefarlands.client.gui.tabs;

import me.ayydxn.journeytothefarlands.options.JourneyToTheFarlandsWorldSettings;
import me.ayydxn.journeytothefarlands.options.PendingWorldSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.network.chat.Component;

import java.util.Locale;
import java.util.function.Consumer;

public class FarlandsWorldSettingsTab extends GridLayoutTab
{
    private static final Component TITLE = Component.translatable("journey-to-the-farlands.gui.createWorld.tab");
    private static final String KEY_PREFIX = "journey-to-the-farlands.options.world.";
    private static final int BUTTON_WIDTH = 150;
    private static final int FULL_WIDTH = 308;
    private static final int DEFAULT_TEXT_COLOR = 0xE0E0E0;
    private static final int INVALID_TEXT_COLOR = 0xFF5555;

    // Edited live. The object is reset to the global defaults whenever a new Create World screen is constructed, so closing the screen discards any changes.
    private final JourneyToTheFarlandsWorldSettings settings = PendingWorldSettings.get();

    private final CycleButton<JourneyToTheFarlandsWorldSettings.FarlandsMode> modeButton;
    private final EditBox startCoordinateEdit;

    public FarlandsWorldSettingsTab()
    {
        super(TITLE);

        Font font = Minecraft.getInstance().font;

        GridLayout.RowHelper rowHelper = this.layout.columnSpacing(10).rowSpacing(8).createRowHelper(2);
        rowHelper.addChild(this.createEnumButton(
                KEY_PREFIX + "noiseTarget", JourneyToTheFarlandsWorldSettings.NoiseTarget.values(), this.settings.noiseTarget,
                newValue ->
                {
                    this.settings.noiseTarget = newValue;
                    this.refreshAvailability();
                }
        ));

        this.modeButton = rowHelper.addChild(this.createEnumButton(
                KEY_PREFIX + "mode", JourneyToTheFarlandsWorldSettings.FarlandsMode.values(), this.settings.mode,
                newValue ->
                {
                    this.settings.mode = newValue;
                    this.refreshAvailability();
                }
        ));

        GridLayout.RowHelper startCoordinateRowHelper = new GridLayout().rowSpacing(4).createRowHelper(1);
        startCoordinateRowHelper.addChild(new StringWidget(Component.translatable(KEY_PREFIX + "farlandsStartCoordinate"), font).alignLeft());

        this.startCoordinateEdit = startCoordinateRowHelper.addChild(
                new EditBox(font, 0, 0, FULL_WIDTH, 20, Component.translatable(KEY_PREFIX + "farlandsStartCoordinate")),
                rowHelper.newCellSettings().padding(1)
        );
        this.startCoordinateEdit.setTooltip(Tooltip.create(Component.translatable(KEY_PREFIX + "farlandsStartCoordinate.description")));
        this.startCoordinateEdit.setFilter(text -> text.length() <= 8 && text.chars().allMatch(Character::isDigit));
        this.startCoordinateEdit.setValue(Integer.toString(this.settings.farlandsStartCoordinate));
        this.startCoordinateEdit.setResponder(this::onStartCoordinateChanged);

        rowHelper.addChild(startCoordinateRowHelper.getGrid(), 2);

        rowHelper.addChild(this.createToggle(KEY_PREFIX + "overworldEnabled", this.settings.overworldEnabled,
                newValue -> this.settings.overworldEnabled = newValue));

        rowHelper.addChild(this.createToggle(KEY_PREFIX + "netherEnabled", this.settings.netherEnabled,
                newValue -> this.settings.netherEnabled = newValue));

        rowHelper.addChild(this.createToggle(KEY_PREFIX + "endEnabled", this.settings.endEnabled,
                newValue -> this.settings.endEnabled = newValue));

        rowHelper.addChild(this.createToggle(KEY_PREFIX + "generateStructures", this.settings.generateStructures,
                newValue -> this.settings.generateStructures = newValue));

        rowHelper.addChild(this.createToggle(KEY_PREFIX + "generateAnomalies", this.settings.generateAnomalies,
                newValue -> this.settings.generateAnomalies = newValue));

        this.refreshAvailability();
    }

    @Override
    public void tick()
    {
        this.startCoordinateEdit.tick();
    }

    private <E extends Enum<E>> CycleButton<E> createEnumButton(String translationKey, E[] values, E currentValue, Consumer<E> onValueChanged)
    {
        return CycleButton.<E>builder(value -> Component.translatable(translationKey + ".value." + value.name().toLowerCase(Locale.ROOT)))
                .withValues(values)
                .withInitialValue(currentValue)
                .withTooltip(value -> Tooltip.create(Component.translatable(translationKey + ".description")))
                .create(0, 0, BUTTON_WIDTH, 20, Component.translatable(translationKey), (button, newValue) -> onValueChanged.accept(newValue));
    }

    private CycleButton<Boolean> createToggle(String translationKey, boolean currentValue, Consumer<Boolean> onValueChanged)
    {
        return CycleButton.onOffBuilder(currentValue)
                .withTooltip(value -> Tooltip.create(Component.translatable(translationKey + ".description")))
                .create(0, 0, BUTTON_WIDTH, 20, Component.translatable(translationKey), (button, newValue) -> onValueChanged.accept(newValue));
    }

    private void onStartCoordinateChanged(String text)
    {
        boolean isValid = false;

        if (!text.isEmpty())
        {
            try
            {
                int value = Integer.parseInt(text);
                if (value >= JourneyToTheFarlandsWorldSettings.MIN_START_COORDINATE && value <= JourneyToTheFarlandsWorldSettings.MAX_START_COORDINATE)
                {
                    this.settings.farlandsStartCoordinate = value;
                    isValid = true;
                }
            }
            catch (NumberFormatException ignored)
            {
            }
        }

        // An invalid entry keeps the last valid value in the settings and is only flagged here. sanitize() still runs when the snapshot is taken.
        this.startCoordinateEdit.setTextColor(isValid ? DEFAULT_TEXT_COLOR : INVALID_TEXT_COLOR);
    }

    private void refreshAvailability()
    {
        boolean isModeForced = JourneyToTheFarlandsWorldSettings.NORMAL_NOISE_REQUIRES_ACCELERATED && this.settings.noiseTarget == JourneyToTheFarlandsWorldSettings.NoiseTarget.NORMAL_NOISE;

        if (isModeForced && this.settings.mode != JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED)
        {
            this.settings.mode = JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED;
            this.modeButton.setValue(JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED);
        }

        boolean isAccelerated = this.settings.mode == JourneyToTheFarlandsWorldSettings.FarlandsMode.ACCELERATED;

        this.modeButton.active = !isModeForced;
        this.startCoordinateEdit.active = isAccelerated;
        this.startCoordinateEdit.setEditable(isAccelerated);
    }
}
