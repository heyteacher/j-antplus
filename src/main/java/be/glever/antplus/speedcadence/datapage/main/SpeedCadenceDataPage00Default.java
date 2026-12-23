package be.glever.antplus.speedcadence.datapage.main;

import be.glever.antplus.speedcadence.datapage.AbstractSpeedCadenceDataPage;

/**
 * Default or unknown data page.
 * Used in transmission control patterns.
 * Contains no useful extra info over the generic
 * {@link AbstractSpeedCadenceDataPage}
 */
public class SpeedCadenceDataPage00Default extends AbstractSpeedCadenceDataPage {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x00;

    /**
     * Constructs a new {@link SpeedCadenceDataPage00Default}.
     *
     * @param dataPageBytes the data page bytes
     */
    public SpeedCadenceDataPage00Default(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }
}
