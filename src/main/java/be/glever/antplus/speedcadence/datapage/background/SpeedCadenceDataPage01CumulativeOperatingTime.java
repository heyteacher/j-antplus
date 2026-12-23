package be.glever.antplus.speedcadence.datapage.background;

import be.glever.ant.util.ByteUtils;
import be.glever.antplus.speedcadence.datapage.AbstractSpeedCadenceDataPage;
import be.glever.util.logging.Log;

import java.time.Duration;

/**
 * Speed Cadence Data Page 0x01 Cumulative Operating Time.
 */
public class SpeedCadenceDataPage01CumulativeOperatingTime extends AbstractSpeedCadenceDataPage {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x01;
    @SuppressWarnings("unused")
    private static final Log LOG = Log.getLogger(SpeedCadenceDataPage01CumulativeOperatingTime.class);

    /**
     * Constructs a new {@link SpeedCadenceDataPage01CumulativeOperatingTime}.
     *
     * @param dataPageBytes the data page bytes
     */
    public SpeedCadenceDataPage01CumulativeOperatingTime(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    /**
     * How long the device has been operating for, since the last battery
     * replacement
     * <p>
     * Unit: seconds
     * Rollover: 3355443s seconds
     * TODO: It's from byte 1 to 3, is the implementation correct?
     *
     * @return the time the device has been operating for.
     */
    public int getCumulativeOperatingTime() {
        return 2 * ByteUtils.fromUnsignedBytes(getPageSpecificBytes());
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    @Override
    public String toString() {
        return String.format("%s, {%s, CumulativeOperatingTime=%s (%s)}", getClass().getSimpleName(),
                super.getToString(), getCumulativeOperatingTime(), Duration.ofSeconds(getCumulativeOperatingTime()));
    }
}
