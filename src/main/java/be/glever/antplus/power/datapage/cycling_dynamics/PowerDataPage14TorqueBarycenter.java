package be.glever.antplus.power.datapage.cycling_dynamics;

import be.glever.antplus.power.datapage.AbstractPowerDataPage;

/**
 * Torque Barycenter data page.
 */
public class PowerDataPage14TorqueBarycenter extends AbstractPowerDataPage {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = (byte) 0x14;

    /**
     * Constructs a new {@link PowerDataPage14TorqueBarycenter}.
     *
     * @param dataPageBytes the data page bytes
     */
    public PowerDataPage14TorqueBarycenter(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    /**
     * Returns the torque barycenter angle in degrees.
     * 
     * Unit: degrees
     * Range: 30° - 157°
     * *
     * 
     * @return the torque barycenter angle in degrees.
     */
    public int getTorqueBarycenterAngle() {
        return (int) (30 + (getPageSpecificBytes()[0] * 0.5));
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
                "page 0x14 %d torqueBarycenterAngle %d",
                getTorqueBarycenterAngle());
    }

}
