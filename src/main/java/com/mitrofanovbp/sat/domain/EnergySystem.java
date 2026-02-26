package com.mitrofanovbp.sat.domain;

/**
 * Energy subsystem configured through Builder.
 * - No public constructors (creation only via builder()).
 * - Builder encapsulates defaults + validation.
 */
public final class EnergySystem {

    private double batteryLevel;
    private final double lowBatteryThreshold;
    private final double maxBattery;
    private final double minBattery;

    private EnergySystem(Builder builder) {
        this.batteryLevel = builder.batteryLevel;
        this.lowBatteryThreshold = builder.lowBatteryThreshold;
        this.maxBattery = builder.maxBattery;
        this.minBattery = builder.minBattery;
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean consume(double amount) {
        if (amount <= 0) return true;
        if (batteryLevel - amount < minBattery) {
            return false;
        }
        batteryLevel -= amount;
        return true;
    }

    public boolean recharge(double amount) {
        if (amount <= 0) return true;
        if (batteryLevel + amount > maxBattery) {
            batteryLevel = maxBattery;
            return true;
        }
        batteryLevel += amount;
        return true;
    }

    public boolean hasSufficientPower() {
        return batteryLevel > lowBatteryThreshold;
    }

    public boolean isCritical() {
        return batteryLevel <= lowBatteryThreshold;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public double getLowBatteryThreshold() {
        return lowBatteryThreshold;
    }

    public double getMaxBattery() {
        return maxBattery;
    }

    public double getMinBattery() {
        return minBattery;
    }

    public static final class Builder {

        // reasonable defaults for a satellite energy system
        private double batteryLevel = 100.0;
        private double lowBatteryThreshold = 20.0;
        private double maxBattery = 100.0;
        private double minBattery = 0.0;

        private Builder() {
        }

        /**
         * Battery is in percent [0..100] by default, but you can change max/min if needed.
         */
        public Builder batteryLevel(double batteryLevel) {
            this.batteryLevel = batteryLevel;
            return this;
        }

        public Builder lowBatteryThreshold(double lowBatteryThreshold) {
            this.lowBatteryThreshold = lowBatteryThreshold;
            return this;
        }

        public Builder maxBattery(double maxBattery) {
            this.maxBattery = maxBattery;
            return this;
        }

        public Builder minBattery(double minBattery) {
            this.minBattery = minBattery;
            return this;
        }

        public EnergySystem build() {
            validateAndNormalize();
            return new EnergySystem(this);
        }

        private void validateAndNormalize() {
            if (maxBattery <= minBattery) {
                throw new IllegalArgumentException("maxBattery must be > minBattery");
            }
            if (lowBatteryThreshold < minBattery || lowBatteryThreshold > maxBattery) {
                throw new IllegalArgumentException("lowBatteryThreshold must be within [minBattery..maxBattery]");
            }
            if (batteryLevel < minBattery) batteryLevel = minBattery;
            if (batteryLevel > maxBattery) batteryLevel = maxBattery;
        }
    }
}
