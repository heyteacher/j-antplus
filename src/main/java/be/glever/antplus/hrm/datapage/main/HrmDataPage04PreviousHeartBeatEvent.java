package be.glever.antplus.hrm.datapage.main;

import be.glever.antplus.hrm.datapage.AbstractHRMDataPage;

/**
 * On of the main HRM DataPages. For non-swimming hrm probably THE main
 * DataPage.
 * Adds the previous Heart Beat time to the datapage.
 */
public class HrmDataPage04PreviousHeartBeatEvent extends AbstractHRMDataPage {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x04;

    /**
     * Constructs a new {@link HrmDataPage04PreviousHeartBeatEvent}.
     *
     * @param dataPageBytes the data page bytes
     */
    public HrmDataPage04PreviousHeartBeatEvent(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    /**
     * Similar to {@link AbstractHRMDataPage#getHeartBeatEventTime()}, but for
     * previous heart beat. Provides level of redundancy.
     * 
     * @return the previous heart beat event time.
     */
    public double getPreviousHeartBeatEventTime() {
        return calculateHeartBeatEventTime(getPageSpecificBytes()[1], getPageSpecificBytes()[2]);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + super.getToString() + ",previousEventTime="
                + getPreviousHeartBeatEventTime() + "}";
    }
}
