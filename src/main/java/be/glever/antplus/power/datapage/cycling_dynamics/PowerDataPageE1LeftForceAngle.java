package be.glever.antplus.power.datapage.cycling_dynamics;

/**
 * Left force angle data page.
 */
public class PowerDataPageE1LeftForceAngle extends AbstractPowerDataPageForceAngle {

    /**
     * Data page number.
     */
    public static final byte PAGE_NR = (byte) 0xE1;

    /**
     * Constructs a new {@link PowerDataPageE1LeftForceAngle}.
     *
     * @param dataPageBytes the data page bytes
     */
    public PowerDataPageE1LeftForceAngle(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    @Override
    public String toString() {
        return String.format("page 0x%02X Left %s", PAGE_NR, super.toString());
    }
}
