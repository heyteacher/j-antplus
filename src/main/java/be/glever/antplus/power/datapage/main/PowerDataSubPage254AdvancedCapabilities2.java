package be.glever.antplus.power.datapage.main;

import static java.lang.String.format;

import be.glever.ant.util.ByteArrayBuilder;
import be.glever.antplus.power.datapage.AbstractPowerDataSubPage;

/**
 * ANT+ Power Data Sub-Page 254: Advanced Capabilities2.
 */
public class PowerDataSubPage254AdvancedCapabilities2 extends AbstractPowerDataSubPage {

    /**
     * Sub-page number.
     */
    public static final byte SUB_PAGE_NR = (byte) 0xFE;

    /**
     * Constructs a new {@link PowerDataSubPage254AdvancedCapabilities2}.
     *
     * @param dataSubPageBytes the data sub page bytes
     */
    public PowerDataSubPage254AdvancedCapabilities2(byte[] dataSubPageBytes) {
        super(dataSubPageBytes);
    }

    /**
     * Subpage crank parameters.
     *
     * @param interoperableCapabilitiesMask  the interoperable capabilities mask
     * @param interoperableCapabilitiesValue the interoperable capabilities value
     */
    private PowerDataSubPage254AdvancedCapabilities2(byte interoperableCapabilitiesMask,
            byte interoperableCapabilitiesValue) {
        super(new ByteArrayBuilder().
        // 0 Page Number (ignored)
                write((byte) SUB_PAGE_NR). // 1 Subpage number
                write((byte) 0xFF). // 2 Reserved
                write((byte) 0xFF). // 3 Reserved
                write(interoperableCapabilitiesMask). // 4 Crank Length Value
                write((byte) 0xFF). // 5 From Display: Read only, set to 0x00
                write(interoperableCapabilitiesValue). // 6 From Display: Read only, set to 0x00
                write((byte) 0xFF). // 7 Reserved
                toByteArray());
    }

    /**
     * Creates sub-page for setting Hertz capabilities (4Hz or 8Hz).
     * 
     * @param enable8Hertz if true enable 8Hz and disable 4Hz capabilities,
     *                     otherwise enable 4Hz
     *                     and disable 8Hz capabilities.
     * @return the sub-page for setting Hertz capabilities (4Hz or 8Hz).
     */
    public static PowerDataSubPage254AdvancedCapabilities2 createHertzSetter(boolean enable8Hertz) {
        // mask ~3 = 11111100 (apply bit 0 and bit 1, ignore others)
        // 4Hz : 1 = 00000010 (bit 0 = 0 -> transmit 4Hz, bit 1 = 1 -> do not transmit
        // 8Hz)
        // 8Hz : 2 = 00000001 (bit 0 = 1 -> do not transmit 4Hz, bit 1 = 0 -> transmit
        // 8Hz)
        return new PowerDataSubPage254AdvancedCapabilities2((byte) ~3, (byte) (enable8Hertz ? 1 : 2));
    }

    /**
     * Creates sub-page for setting power phase capabilities.
     * 
     * @param enablePowerPhase if true enable power phase capabilities, otherwise
     *                         disable power phase capabilities.
     * @return the sub-page for setting power phase capabilities.
     */
    public static PowerDataSubPage254AdvancedCapabilities2 createPowerPhaseSetter(boolean enablePowerPhase) {
        // mask ~8 = 11110111 (apply bit 3, ignore others)
        // true :0 = 00000000 (bit 3 = 0 -> transmit power phase, bit 3 = 1 -> do not
        // transmit power phase)
        // false:8 = 00001000 (bit 3 = 1 -> do not transmit power phase, bit 3 = 0 ->
        // transmit power phase)
        return new PowerDataSubPage254AdvancedCapabilities2((byte) ~8, (byte) (enablePowerPhase ? 0 : 8));
    }

    /**
     * Creates sub-page for setting PCO capabilities.
     * 
     * @param enablePCO if true enable PCO capabilities, otherwise disable PCO
     *                  capabilities.
     * @return the sub-page for setting PCO capabilities.
     */
    public static PowerDataSubPage254AdvancedCapabilities2 createPCOSetter(boolean enablePCO) {
        // mask ~16 = 11101111 (apply bit 4, ignore others)
        // true : 0 = 00000000 (bit 4 = 0 -> transmit PCO, bit 4 = 1 -> do not transmit
        // PCO)
        // false:16 = 00010000 (bit 4 = 1 -> do not transmit PCO, bit 4 = 0 -> transmit
        // PCO)
        return new PowerDataSubPage254AdvancedCapabilities2((byte) ~16, (byte) (enablePCO ? 0 : 16));
    }

    /**
     * Creates sub-page for setting rider position capabilities.
     * 
     * @param enableRiderPosition if true enable rider position capabilities,
     *                            otherwise disable rider position capabilities.
     * @return the sub-page for setting rider position capabilities.
     */
    public static PowerDataSubPage254AdvancedCapabilities2 createRiderPositionSetter(boolean enableRiderPosition) {
        // mask ~32 = 11011111 (apply bit 5, ignore others)
        // true : 0 = 00000000 (bit 5 = 0 -> transmit rider position, bit 5 = 1 -> do
        // not transmit rider position)
        // false:32 = 00100000 (bit 5 = 1 -> do not transmit rider position, bit 5 = 0
        // -> transmit rider position)
        return new PowerDataSubPage254AdvancedCapabilities2((byte) ~32, (byte) (enableRiderPosition ? 0 : 32));
    }

    /**
     * Creates sub-page for setting torque barycenter capabilities.
     * 
     * @param enableTorqueBarycenter if true enable torque barycenter capabilities,
     *                               otherwise disable torque barycenter
     *                               capabilities.
     * @return the sub-page for setting torque barycenter capabilities.
     */
    public static PowerDataSubPage254AdvancedCapabilities2 createTorqueBarycenterSetter(
            boolean enableTorqueBarycenter) {
        // mask ~64 = 10111111 (apply bit 6, ignore others)
        // true : 0 = 00000000 (bit 6 = 0 -> transmit torque barycenter, bit 6 = 1 -> do
        // not transmit torque barycenter)
        // false:64 = 01000000 (bit 6 = 1 -> do not transmit torque barycenter, bit 6 =
        // 0 -> transmit torque barycenter)
        return new PowerDataSubPage254AdvancedCapabilities2((byte) ~64,
                (byte) (enableTorqueBarycenter ? 0 : 64));
    }

    /**
     * Checks if 4 hertz is supported.
     *
     * @return {@code true} if 4 hertz is supported, {@code false} otherwise.
     */
    public boolean is4HertzSupported() {
        return ((getInteroperableCapabilitiesMask()) & 1) == 0;
    }

    /**
     * Checks if 4 hertz is enabled.
     *
     * @return {@code true} if 4 hertz is enabled, {@code false} otherwise.
     */
    public boolean is4HertzEnabled() {
        return (getInteroperableCapabilitiesValue() & 1) == 0;
    }

    /**
     * Checks if 8 hertz is supported.
     *
     * @return {@code true} if 8 hertz is supported, {@code false} otherwise.
     */
    public boolean is8HertzSupported() {
        return ((getInteroperableCapabilitiesMask() >> 1) & 1) == 0;
    }

    /**
     * checks if 8 hertz is enabled.
     *
     * @return {@code true} if 8 hertz is enabled, {@code false} otherwise.
     */
    public boolean is8HertzEnabled() {
        return ((getInteroperableCapabilitiesValue() >> 1) & 1) == 0;
    }

    /**
     * Checks if power phase supported.
     *
     * @return {@code true} if power phase supported, {@code false} otherwise.
     */
    public boolean isPowerPhaseSupported() {
        return ((getInteroperableCapabilitiesMask() >> 3) & 1) == 0;
    }

    /**
     * Checks if power phase enabled.
     *
     * @return {@code true} if power phase enabled, {@code false} otherwise.
     */
    public boolean isPowerPhaseEnabled() {
        return ((getInteroperableCapabilitiesValue() >> 3) & 1) == 0;
    }

    /**
     * Checks if pco supported.
     *
     * @return {@code true} if pco supported, {@code false} otherwise.
     */
    public boolean isPCOSupported() {
        return ((getInteroperableCapabilitiesMask() >> 4) & 1) == 0;
    }

    /**
     * Checks if pco enabled.
     *
     * @return {@code true} if pco enabled, {@code false} otherwise.
     */
    public boolean isPCOEnabled() {
        return ((getInteroperableCapabilitiesValue() >> 4) & 1) == 0;
    }

    /**
     * Checks if rider position supported.
     *
     * @return {@code true} if rider position supported, {@code false} otherwise.
     */
    public boolean isRiderPositionSupported() {
        return ((getInteroperableCapabilitiesMask() >> 5) & 1) == 0;
    }

    /**
     * Checks if rider position enabled.
     *
     * @return {@code true} if rider position enabled, {@code false} otherwise.
     */
    public boolean isRiderPositionEnabled() {
        return ((getInteroperableCapabilitiesValue() >> 5) & 1) == 0;
    }

    /**
     * Checks if torque barycenter supported.
     *
     * @return {@code true} if torque barycenter supported, {@code false} otherwise.
     */
    public boolean isTorqueBarycenterSupported() {
        return ((getInteroperableCapabilitiesMask() >> 6) & 1) == 0;
    }

    /**
     * Checks if torque barycenter enabled.
     *
     * @return {@code true} if torque barycenter enabled, {@code false} otherwise.
     */
    public boolean isTorqueBarycenterEnabled() {
        return ((getInteroperableCapabilitiesValue() >> 6) & 1) == 0;
    }

    @Override
    public String toString() {
        return format(
                "SubPage 0x%02X 4Hz (supported %s enabled %s) " +
                        "8Hz (supported %s enabled %s) " +
                        "PowerPhase (supported %s enabled %s) " +
                        "PCO (supported %s enabled %s) " +
                        "RiderPosition (supported %s enabled %s) " +
                        "TorqueBarycenter (supported %s enabled %s)",
                getSubPageNumber(),
                is4HertzSupported(),
                is4HertzEnabled(),
                is8HertzSupported(),
                is8HertzEnabled(),
                isPowerPhaseSupported(),
                isPowerPhaseEnabled(),
                isPCOSupported(),
                isPCOEnabled(),
                isRiderPositionSupported(),
                isRiderPositionEnabled(),
                isTorqueBarycenterSupported(),
                isTorqueBarycenterEnabled());
    }

    @Override
    public byte getSubPageNumber() {
        return SUB_PAGE_NR;
    }

    private byte getInteroperableCapabilitiesMask() {
        return getDataSubPageBytes()[3];
    }

    private byte getInteroperableCapabilitiesValue() {
        return getDataSubPageBytes()[5];
    }
}