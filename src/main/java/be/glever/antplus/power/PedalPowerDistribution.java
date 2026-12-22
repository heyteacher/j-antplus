package be.glever.antplus.power;

/**
 * Pedal Power Distribution.
 */
public class PedalPowerDistribution {
    private int percentage;
    private final boolean zeroIsLeft;

    /**
     * Constructs a new {@link PedalPowerDistribution}.
     *
     * @param zeroIsLeft the zero is left
     * @param percentage the percentage
     */
    public PedalPowerDistribution(boolean zeroIsLeft, int percentage) {
        this.zeroIsLeft = zeroIsLeft;
        this.percentage = percentage;
    }

    /**
     * Returns the percentage.
     *
     * @return the percentage.
     */
    public int getPercentage() {
        return percentage;
    }

    /**
     * Sets the percentage.
     *
     * @param percentage the percentage
     */
    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }

    /**
     * Returns whether zero is left is enabled or active.
     *
     * @return {@code true} if zero is left, {@code false} otherwise.
     */
    public boolean getZeroIsLeft() {
        return zeroIsLeft;
    }

    @Override
    public String toString() {
        return String.format("percentage %d zeroIsLeft %b", percentage, zeroIsLeft);
    }
}
