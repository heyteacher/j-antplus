package be.glever.antplus.power.datapage.cycling_dynamics.constants;

/**
 * The rider position.
 * 
 */
public enum RiderPosition {
    /**
     * constants for rider position {@code SEATED}.
     */
    SEATED(0),
    /**
     * constants for rider position {@code TRANSITION_TO_SEATED}.
     */
    TRANSITION_TO_SEATED(1),
    /**
     * constants for rider position {@code STANDING}.
     */
    STANDING(2),
    /**
     * constants for rider position {@code TRANSITION_TO_STANDING}.
     */
    TRANSITION_TO_STANDING(3);

    final private int value;

    /**
     * Constructor.
     *
     * @param value the value.
     */
    private RiderPosition(int value) {
        this.value = value;
    }

    /**
     * Returns the value.
     *
     * @return the value.
     */
    public int getValue() {
        return value;
    }

    /**
     * Returns the enum constant for the given raw value.
     *
     * @param value the value
     * @return the matching constant.
     */
    public static RiderPosition fromValue(int value) {
        for (RiderPosition readerPosition : RiderPosition.values()) {
            if (readerPosition.value == value) {
                return readerPosition;
            }
        }
        throw new IllegalArgumentException("Unknown reader position type for value [" + value + "]");
    }

    @Override
    public String toString() {
        return switch (value) {
            case 0 -> "SEATED";
            case 1 -> "TRANSITION_TO_SEATED";
            case 2 -> "STANDING";
            case 3 -> "TRANSITION_TO_STANDING";
            default -> "UNKNOWN";
        };
    }
}
