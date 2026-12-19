package be.glever.antplus.power.constants;

import be.glever.ant.util.ByteUtils;

/**
 * Defines the channel period values for the Power Profile.
 * 
 * Possible channel periods are:
 * - ~4.04 Hz (8182/32768 seconds)
 * - ~8.04 Hz (4096/32768 seconds)
 */
public enum PowerChannelPeriod {

    /**
     * The standard mode channel period, ~4.04 Hz (8182/32768 seconds)
     */
    PERIOD_4_HERTZ(ByteUtils.toUShort(8182)),

    /**
     * The advanced mode channel period, ~8.04 Hz (4096/32768 seconds)
     */
    PERIOD_8_HERTZ(ByteUtils.toUShort(4096));

    final private byte[] value;

    /**
     * Constructor.
     *
     * @param value the value.
     */
    private PowerChannelPeriod(byte[] value) {
        this.value = value;
    }

    /**
     * Returns the value.
     *
     * @return the value.
     */
    public byte[] getValue() {
        return value;
    }
}
