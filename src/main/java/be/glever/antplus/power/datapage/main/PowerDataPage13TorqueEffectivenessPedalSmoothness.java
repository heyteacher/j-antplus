package be.glever.antplus.power.datapage.main;

import be.glever.antplus.power.datapage.AbstractPowerDataPage;

/**
 * Default or unknown data page.
 * Used in transmission control patterns.
 * Contains no useful extra info over the generic {@link AbstractPowerDataPage}
 */
public class PowerDataPage13TorqueEffectivenessPedalSmoothness extends AbstractPowerDataPage {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x13;

    /**
     * Constructs a new {@link PowerDataPage13TorqueEffectivenessPedalSmoothness}.
     *
     * @param dataPageBytes the data page bytes
     */
    public PowerDataPage13TorqueEffectivenessPedalSmoothness(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    /**
     * Returns the update event count.
     *
     * @return the update event count.
     */
    public int getUpdateEventCount() {
        return getPageSpecificBytes()[0];
    }

    /**
     * Left crank torque effectiveness
     * <p>
     * Unit: 0.5%
     * Range: 0-100%
     * 
     * @return the left torque effectiveness.
     */
    public int getLeftTorqueEffectiveness() {
        return getPageSpecificBytes()[1];
    }

    /**
     * Right crank torque effectiveness
     * <p>
     * Unit: 0.5%
     * Range: 0-100%
     * 
     * @return the right torque effectiveness.
     */
    public int getRightTorqueEffectiveness() {
        return getPageSpecificBytes()[2];
    }

    /**
     * Returns true if the sensor send combined pedal smoothness
     * (rightPedalSmoothness == 0xFE).
     * 
     * @return true if the sensor send combined pedal smoothness.
     */
    public boolean isCombinedPedalSmoothness() {
        return getPageSpecificBytes()[4] == 0xFE;
    }

    /**
     * Torque smoothness of the left
     * <p>
     * if sensor send combined pedal smoothness
     * (rightPedalSmoothness 0xFE) then returns null.
     * <p>
     * Unit: 0.5%
     * Range: 0-100%
     * 
     * @return the left pedal smoothness.
     */
    public Integer getLeftPedalSmoothness() {
        return !isCombinedPedalSmoothness() ? (int) getPageSpecificBytes()[3] : null;
    }

    /**
     * Torque smoothness of the right crank
     * <p>
     * if sensor send combined pedal smoothness (0xFE),
     * returns null.
     * <p>
     * Unit: 0.5%
     * Range: 0-100%
     * 
     * @return the right pedal smoothness.
     */
    public Integer getRightPedalSmoothness() {
        return !isCombinedPedalSmoothness() ? (int) getPageSpecificBytes()[4] : null;
    }

    /**
     * Combined torque smoothness of the left and right crank.
     * <p>
     * If the sensor is able to split between the left and right
     * (rightPedalSmoothness != 0xFE), returns null.
     * <p>
     * Unit: %
     * Range: 0-100
     * 
     * @return the combined pedal smoothness.
     */
    public Integer getCombinedPedalSmoothness() {
        return isCombinedPedalSmoothness() ? (int) getPageSpecificBytes()[3] : null;
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    @Override
    public String toString() {
        return String.format(
                "page 0x%02X TorqueEffectivenessPedalSmoothness leftTorqueEffectiveness %d rightTorqueEffectiveness %d isCombinedPedalSmoothness %b leftPedalSmoothness %d rightPedalSmoothness %d combinedPedalSmoothness %d",
                PAGE_NR, getLeftTorqueEffectiveness(), getRightTorqueEffectiveness(),
                getLeftPedalSmoothness(), isCombinedPedalSmoothness(), getRightPedalSmoothness(),
                getCombinedPedalSmoothness());
    }
}
