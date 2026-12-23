package be.glever.antplus.power.datapage.cycling_dynamics;

import be.glever.antplus.power.datapage.AbstractPowerDataPage;
import be.glever.antplus.power.datapage.cycling_dynamics.constants.RiderPosition;

/**
 * Pedal position data page.
 */
public class PowerDataPageE2PedalPosition extends AbstractPowerDataPage {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = (byte) 0xE2;

    /**
     * Constructs a new {@link PowerDataPageE2PedalPosition}.
     *
     * @param dataPageBytes the data page bytes
     */
    public PowerDataPageE2PedalPosition(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    /**
     * Returns the {@link RiderPosition}.
     * 
     * @return the {@link RiderPosition}
     */
    public RiderPosition getRiderPosition() {
        return RiderPosition.fromValue((getPageSpecificBytes()[1] >> 5) & 0b00000011);
    }

    /**
     * The cadence in rpm
     * 
     * Unit: rpm
     * Range: 0 - 254
     * 
     * @return the cadence in rpm
     */
    public int getCadence() {
        return getPageSpecificBytes()[2];
    }

    /**
     * Returns the right PCO (Plaftorm Center Offset) in millimeters
     * 
     * Unit: millimeters
     * Range: -127 - 127 millimeter (-128 - invalid)
     * 
     * @return the right PCO (Plaftorm Center Offset) in millimeters
     */
    public int getRightPCO() {
        return getPageSpecificBytes()[3];
    }

    /**
     * Returns the left PCO (Plaftorm Center Offset) in millimeters
     * 
     * Unit: millimeters
     * Range: -127 - 127 millimeter (-128 - invalid)
     * 
     * @return the left PCO (Plaftorm Center Offset) in millimeters
     */
    public int getLeftPCO() {
        return getPageSpecificBytes()[4];
    }

    /**
     * Returns the update event count.
     *
     * @return the update event count.
     */
    public int getUpdateEventCount() {
        return getPageSpecificBytes()[0];
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    @Override
    public String toString() {
        return String.format(
                "page 0x%02X riderPosition %s cadence %d rightPCO %d leftPCO %d", PAGE_NR,
                getRiderPosition(), getCadence(), getRightPCO(), getLeftPCO());
    }

}
