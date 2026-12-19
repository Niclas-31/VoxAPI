package de.niclasl.voxapi.config;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class VoxAPIConfigBuilder {

    private final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

    private int sectionDepth = 0;
    private boolean built = false;

    public VoxAPIConfigBuilder push(String section) {
        checkNotBuilt();

        if (section == null || section.isBlank()) {
            throw new IllegalArgumentException("Section cannot be empty!");
        }

        builder.push(section);
        sectionDepth++;

        return this;
    }

    public VoxAPIConfigBuilder pop() {
        checkNotBuilt();

        if (sectionDepth <= 0) {
            throw new IllegalStateException("No section available to pop!");
        }

        builder.pop();
        sectionDepth--;

        return this;
    }

    public VoxAPIConfigBuilder comment(String... comments) {
        checkNotBuilt();
        builder.comment(comments);

        return this;
    }

    public ModConfigSpec.BooleanValue defineBoolean(String name, boolean defaultValue) {
        checkNotBuilt();
        return builder.define(name, defaultValue);
    }

    public ModConfigSpec.IntValue defineInt(String name, int defaultValue, int min, int max) {
        checkNotBuilt();
        validateRange(name, defaultValue, min, max);

        return builder.defineInRange(name, defaultValue, min, max);
    }

    public ModConfigSpec.DoubleValue defineDouble(String name, double defaultValue, double min, double max) {
        checkNotBuilt();

        if (!Double.isFinite(defaultValue)
                || !Double.isFinite(min)
                || !Double.isFinite(max)) {
            throw new IllegalArgumentException("Double values must be finite!");
        }

        validateRange(name, defaultValue, min, max);

        return builder.defineInRange(name, defaultValue, min, max);
    }

    public ModConfigSpec.LongValue defineLong(String name, long defaultValue, long min, long max) {
        checkNotBuilt();

        if (min > max) {
            throw new IllegalArgumentException("Minimum cannot exceed maximum!");
        }

        if (defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException("Default value is outside the allowed range!");
        }

        return builder.defineInRange(name, defaultValue, min, max);
    }

    public ModConfigSpec.ConfigValue<Float> defineFloat(String name, float defaultValue, float min, float max) {
        checkNotBuilt();

        if (!Float.isFinite(defaultValue)
                || !Float.isFinite(min)
                || !Float.isFinite(max)) {
            throw new IllegalArgumentException("Float values must be finite!");
        }

        if (min > max) {
            throw new IllegalArgumentException("Minimum cannot exceed maximum!");
        }

        if (defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException("Default value is outside the allowed range!");
        }

        return builder.defineInRange(name, defaultValue, min, max, Float.class);
    }

    public ModConfigSpec.ConfigValue<String> defineString(String name, String defaultValue) {
        checkNotBuilt();

        Objects.requireNonNull(defaultValue, "Default value cannot be null!");

        return builder.define(name, defaultValue);
    }

    public <T extends Enum<T>> ModConfigSpec.EnumValue<T> defineEnum(String name, T defaultValue) {
        checkNotBuilt();

        Objects.requireNonNull(defaultValue, "Default enum value cannot be null!");

        return builder.defineEnum(name, defaultValue);
    }

    public <T> ModConfigSpec.ConfigValue<T> defineInList(String name, T defaultValue, Collection<? extends T> allowedValues) {
        checkNotBuilt();

        Objects.requireNonNull(defaultValue, "Default value cannot be null!");
        Objects.requireNonNull(allowedValues, "Allowed values cannot be null!");

        if (allowedValues.isEmpty() || !allowedValues.contains(defaultValue)) {
            throw new IllegalArgumentException("Default value must be included in the allowed values!");
        }

        return builder.defineInList(name, defaultValue, allowedValues);
    }

    public <T> ModConfigSpec.ConfigValue<List<? extends T>> defineList(String name, List<? extends T> defaultValues, Supplier<T> newElementSupplier, Predicate<Object> validator) {
        checkNotBuilt();

        Objects.requireNonNull(defaultValues, "Default values cannot be null!");
        Objects.requireNonNull(validator, "Validator cannot be null!");

        return builder.defineList(name, defaultValues, newElementSupplier, validator);
    }

    public <T> ModConfigSpec.ConfigValue<List<? extends T>> defineListAllowEmpty(String name, List<? extends T> defaultValues, Supplier<T> newElementSupplier, Predicate<Object> validator) {
        checkNotBuilt();

        Objects.requireNonNull(defaultValues, "Default values cannot be null!");
        Objects.requireNonNull(newElementSupplier, "New element supplier cannot be null!");
        Objects.requireNonNull(validator, "Validator cannot be null!");

        return builder.defineListAllowEmpty(name, defaultValues, newElementSupplier, validator);
    }

    public ModConfigSpec build() {
        checkNotBuilt();

        if (sectionDepth != 0) {
            throw new IllegalStateException("All configuration sections must be closed before building!");
        }

        built = true;
        return builder.build();
    }

    private void validateRange(String name, int defaultValue, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Minimum cannot be greater than maximum for '" + name + "'!");
        }

        if (defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException("Default value is outside the allowed range for '" + name + "'!");
        }
    }

    private void validateRange(String name, double defaultValue, double min, double max) {
        if (min > max || defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException("Invalid range for config value '" + name + "'!");
        }
    }

    private void checkNotBuilt() {
        if (built) {
            throw new IllegalStateException("Config builder has already been built!");
        }
    }
}