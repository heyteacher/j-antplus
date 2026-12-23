package be.glever.antplus.power.datapage.cycling_dynamics;

/**
 * Right force angle data page.
 */
public class PowerDataPageE0RightForceAngle extends AbstractPowerDataPageForceAngle {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = (byte) 0xE0;

    /**
     * Constructs a new {@link PowerDataPageE0RightForceAngle}.
     *
     * @param dataPageBytes the data page bytes
     */
    public PowerDataPageE0RightForceAngle(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    @Override
    public String toString() {
        return String.format("page 0x%02X Right %s", PAGE_NR, super.toString());
    }
}
