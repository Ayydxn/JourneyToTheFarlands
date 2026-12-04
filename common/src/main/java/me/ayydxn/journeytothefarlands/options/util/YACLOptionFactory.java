package me.ayydxn.journeytothefarlands.options.util;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.controller.*;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class YACLOptionFactory
{
    private YACLOptionFactory()
    {
    }

    public static Option<Boolean> toggle(String translationKey, boolean defaultValue, Supplier<Boolean> getter, Consumer<Boolean> setter,
                                         boolean isAvailable)
    {
        return Option.<Boolean>createBuilder()
                .name(Component.translatable(translationKey))
                .description(OptionDescription.of(Component.translatable(translationKey + ".description")))
                .binding(defaultValue, getter, setter)
                .controller(BooleanControllerBuilder::create)
                .available(isAvailable)
                .build();
    }

    public static Option<Boolean> toggle(String translationKey, boolean defaultValue, Supplier<Boolean> getter, Consumer<Boolean> setter)
    {
        return toggle(translationKey, defaultValue, getter, setter, true);
    }

    public static Option<Float> floatSlider(String translationKey, float defaultValue, Supplier<Float> getter, Consumer<Float> setter, float min, float max,
                                            float step, boolean isAvailable, @Nullable ValueFormatter<Float> formatter)
    {
        return Option.<Float>createBuilder()
                .name(Component.translatable(translationKey))
                .description(OptionDescription.of(Component.translatable(translationKey + ".description")))
                .binding(defaultValue, getter, setter)
                .controller(option ->
                {
                    FloatSliderControllerBuilder builder = FloatSliderControllerBuilder.create(option)
                            .range(min, max)
                            .step(step);

                    if (formatter != null)
                        builder.formatValue(formatter);

                    return builder;
                })
                .available(isAvailable)
                .build();
    }

    public static Option<Integer> intSlider(String translationKey, int defaultValue, Supplier<Integer> getter, Consumer<Integer> setter, int min, int max,
                                            int step, boolean isAvailable, @Nullable ValueFormatter<Integer> formatter)
    {
        return Option.<Integer>createBuilder()
                .name(Component.translatable(translationKey))
                .description(OptionDescription.of(Component.translatable(translationKey + ".description")))
                .binding(defaultValue, getter, setter)
                .controller(option ->
                {
                    IntegerSliderControllerBuilder builder = IntegerSliderControllerBuilder.create(option)
                            .range(min, max)
                            .step(step);

                    if (formatter != null)
                        builder.formatValue(formatter);

                    return builder;
                })
                .available(isAvailable)
                .build();
    }

    public static <E extends Enum<E>> Option<E> enumCycle(String translationKey, Class<E> enumClass, E defaultValue, Supplier<E> getter, Consumer<E> setter)
    {
        return Option.<E>createBuilder()
                .name(Component.translatable(translationKey))
                .description(OptionDescription.of(Component.translatable(translationKey + ".description")))
                .binding(defaultValue, getter, setter)
                .controller(option -> EnumControllerBuilder.create(option)
                        .enumClass(enumClass)
                        .formatValue(value -> Component.translatable(translationKey + ".value." + value.name().toLowerCase(Locale.ROOT))))
                .build();
    }

    public static Option<Integer> intField(String translationKey, int defaultValue, Supplier<Integer> getter, Consumer<Integer> setter, int min, int max)
    {
        return Option.<Integer>createBuilder()
                .name(Component.translatable(translationKey))
                .description(OptionDescription.of(Component.translatable(translationKey + ".description")))
                .binding(defaultValue, getter, setter)
                .controller(option -> IntegerFieldControllerBuilder.create(option).range(min, max))
                .build();
    }

    @SafeVarargs
    public static void bindAvailability(Option<?> child, Option<Boolean>... parents)
    {
        Runnable stateUpdate = () -> child.setAvailable(Arrays.stream(parents).allMatch(Option::pendingValue));

        for (Option<Boolean> parent : parents)
            parent.addEventListener((option, event) -> stateUpdate.run());

        stateUpdate.run();
    }
}
