package be.glever.antplus.power.datapage.cycling_dynamics;

import be.glever.ant.util.ByteUtils;
import be.glever.antplus.power.datapage.AbstractPowerDataPage;

/**
 * Abstract base class for Force and Angle data pages.
 */
abstract public class AbstractPowerDataPageForceAngle extends AbstractPowerDataPage {

    /**
     * Constructs a new {@link PowerDataPageE0RightForceAngle}.
     *
     * @param dataPageBytes the data page bytes
     */
    protected AbstractPowerDataPageForceAngle(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    /**
     * Returns the angle at which the positive torque begins.
     * 
     * Unit: Degrees
     * Range: 0° - 360° degrees
     * 
     * @return the angle at which the positive torque begins
     */
    public int getStartAngle() {
        return toDegrees(getPageSpecificBytes()[1] & 0xFF);
    }

    /**
     * The angle at which the positive torque ends.
     * 
     * Unit: Degrees
     * Range: 0° - 360° degrees
     * 
     * @return the angle at which the positive torque ends
     */
    public int getEndAngle() {
        return toDegrees(getPageSpecificBytes()[2] & 0xFF);
    }

    /**
     * Returns the angle at which the positive torque peak begins.
     * 
     * Unit: Degrees
     * Range: 0° - 360° degrees
     * 
     * @return the angle at which the positive torque peak begins
     */
    public int getStartPeakAngle() {
        return toDegrees(getPageSpecificBytes()[3] & 0xFF);
    }

    /**
     * Returns the angle at which the positive torque peak ends.
     * 
     * Unit: Degrees
     * Range: 0° - 360° degrees
     * 
     * @return the angle at which the positive torque peak ends
     */
    public int getEndPeakAngle() {
        return toDegrees(getPageSpecificBytes()[4] & 0xFF);
    }

    /**
     * Returns the average torque during the pedal stroke.
     * 
     * Unit: Newtons
     * Range: 0 - 65535 Newtons
     * 
     * @return the average torque during the pedal stroke.
     */
    public int getAverageTorgue() {
        return toNewtons(ByteUtils.fromUShort(getPageSpecificBytes()[5], getPageSpecificBytes()[6]));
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
    public String toString() {
        return String.format(
                "startAngle %d° endAngle %d° startPeakAngle %d° endPeakAngle %d° averageTorque %d",
                getStartAngle(), getEndAngle(), getStartPeakAngle(), getEndPeakAngle(),
                getAverageTorgue());
    }

    /**
     * Converts a value in brads to degrees.
     * 
     * @param brads the value in brads
     * @return the value in degrees
     */
    private static int toDegrees(int brads) {
        return brads * 360 / 256;
    }

    /**
     * Converts a value in 1/32 Newtons to Newtons.
     * 1/32 N -> N
     * 
     * @param value the value in 1/32 Newtons
     * @return the value in Newtons
     */
    private static int toNewtons(int value) {
        return value * 32;
    }
}
