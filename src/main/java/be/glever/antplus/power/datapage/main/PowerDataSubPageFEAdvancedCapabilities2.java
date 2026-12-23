package be.glever.antplus.power.datapage.main;

import static java.lang.String.format;

import com.google.common.annotations.VisibleForTesting;

import be.glever.antplus.power.datapage.AbstractPowerDataSubPage;

/**
 * ANT+ Power Data Sub-Page 254: Advanced Capabilities2.
 */
public class PowerDataSubPageFEAdvancedCapabilities2 extends AbstractPowerDataSubPage {

    /**
     * byte with 1 bit at position 0.
     */
    @VisibleForTesting
    public static final byte BIT_0_SET = 0b00000001;
    /**
     * byte with 1 at position 0 and position 1
     */
    @VisibleForTesting
    public static final byte BIT_01_SET = 0b00000011;
    /**
     * byte with 1 at position 1.
     */
    @VisibleForTesting
    public static final byte BIT_1_SET = 0b00000010;
    /**
     * byte with 1 at position 3.
     */
    @VisibleForTesting
    public static final byte BIT_3_SET = 0b00001000;
    /**
     * byte with 1 at position 4.
     */
    @VisibleForTesting
    public static final byte BIT_4_SET = 0b00010000;
    /**
     * byte with 1 at position 5.
     */
    @VisibleForTesting
    public static final byte BIT_5_SET = 0b00100000;
    /**
     * byte with 1 at position 6.
     */
    @VisibleForTesting
    public static final byte BIT_6_SET = 0b01000000;

    /**
     * Sub-page number.
     */
    public static final byte SUB_PAGE_NR = (byte) 0xFE;

    /**
     * Constructs a new {@link PowerDataSubPageFEAdvancedCapabilities2}.
     *
     * @param dataSubPageBytes the data sub page bytes
     */
    public PowerDataSubPageFEAdvancedCapabilities2(byte[] dataSubPageBytes) {
        super(dataSubPageBytes);
    }

    /**
     * Creates sub-page for setting advanced capabilities 2.
     * 
     * @param enable8Hertz           if true enable 8Hz capabilities,
     *                               if false disable 8Hz capabilities,
     *                               if null ignore 8Hz settings.
     * @param enablePowerPhase       if true enable power phase capabilities,
     *                               if false disable power phase capabilities,
     *                               if null ignore power phase settings.
     * @param enablePCO              if true enable PCO capabilities,
     *                               if false disable PCO capabilities,
     *                               if null ignore PCO settings.
     * @param enableRiderPosition    if true enable rider position capabilities,
     *                               if false disable rider position capabilities,
     *                               if null ignore rider position settings.
     * @param enableTorqueBarycenter if true enable torque barycenter capabilities,
     *                               if false disable torque barycenter
     *                               capabilities,
     *                               if null ignore torque barycenter settings.
     */
    public PowerDataSubPageFEAdvancedCapabilities2(Boolean enable8Hertz,
            Boolean enablePowerPhase,
            Boolean enablePCO, Boolean enableRiderPosition,
            Boolean enableTorqueBarycenter) {
        this(createBytes(
                // mask 11111100 (apply bit 0 and bit 1, ignore others)
                (byte) (mask(BIT_01_SET, enable8Hertz != null ? !enable8Hertz : null) &
                        mask(BIT_01_SET, enable8Hertz) &
                        // mask 11110111 (aply bit 3, ignore others)
                        mask(BIT_3_SET, enablePowerPhase) &
                        // mask 11101111 (apply bit 4, ignore others)
                        mask(BIT_4_SET, enablePCO) &
                        // mask 11011111 (apply bit 5, ignore others)
                        mask(BIT_5_SET, enableRiderPosition) &
                        // mask 10111111 (apply bit 6, ignore others)
                        mask(BIT_6_SET, enableTorqueBarycenter)),
                // 4Hz : 00000010 (bit 0 = 0 -> enable 4Hz, bit 1 = 1 -> disable 8Hz)
                // 8Hz : 00000001 (bit 0 = 1 -> enable 8Hz, bit 1 = 0 -> disable 4Hz)
                (byte) (value(BIT_0_SET, enable8Hertz != null ? !enable8Hertz : null) |
                        value(BIT_1_SET, enable8Hertz) |
                        // true: 00000000 (bit 3 = 0 -> transmit power phase, bit 3 = 1 -> do not
                        // transmit power phase)
                        // false: 00001000 (bit 3 = 1 -> do not transmit power phase, bit 3 = 0 ->
                        // transmit power phase)
                        value(BIT_3_SET, enablePowerPhase) |
                        // true : 00000000 (bit 4 = 0 -> transmit PCO, bit 4 = 1 -> do not transmit
                        // PCO)
                        // false: 00010000 (bit 4 = 1 -> do not transmit PCO, bit 4 = 0 -> transmit
                        // PCO)
                        value(BIT_4_SET, enablePCO) |
                        // true : 00000000 (bit 5 = 0 -> transmit rider position, bit 5 = 1 -> do
                        // not transmit rider position)
                        // false: 00100000 (bit 5 = 1 -> do not transmit rider position, bit 5 = 0
                        // -> transmit rider position)
                        value(BIT_5_SET, enableRiderPosition) |
                        // true : 00000000 (bit 6 = 0 -> transmit torque barycenter, bit 6 = 1 -> do
                        // not transmit torque barycenter)
                        // false: 01000000 (bit 6 = 1 -> do not transmit torque barycenter, bit 6 =
                        // 0 -> transmit torque barycenter)
                        value(BIT_6_SET, enableTorqueBarycenter))));
    }

    /**
     * Checks if 4 hertz is supported.
     *
     * @return {@code true} if 4 hertz is supported, {@code false} otherwise.
     */
    public boolean is4HertzSupported() {
        return isInteroperableCapabilitySupported(BIT_0_SET);
    }

    /**
     * Checks if 4 hertz is enabled.
     *
     * @return {@code true} if 4 hertz is enabled, {@code false} otherwise.
     */
    public boolean is4HertzEnabled() {
        return isInteroperableCapabilityEnabled(BIT_0_SET);
    }

    /**
     * Checks if 8 hertz is supported.
     *
     * @return {@code true} if 8 hertz is supported, {@code false} otherwise.
     */
    public boolean is8HertzSupported() {
        return isInteroperableCapabilitySupported(BIT_1_SET);
    }

    /**
     * checks if 8 hertz is enabled.
     *
     * @return {@code true} if 8 hertz is enabled, {@code false} otherwise.
     */
    public boolean is8HertzEnabled() {
        return isInteroperableCapabilityEnabled(BIT_1_SET);
    }

    /**
     * Checks if power phase supported.
     *
     * @return {@code true} if power phase supported, {@code false} otherwise.
     */
    public boolean isPowerPhaseSupported() {
        return isInteroperableCapabilitySupported(BIT_3_SET);
    }

    /**
     * Checks if power phase enabled.
     *
     * @return {@code true} if power phase enabled, {@code false} otherwise.
     */
    public boolean isPowerPhaseEnabled() {
        return isInteroperableCapabilityEnabled(BIT_3_SET);
    }

    /**
     * Checks if pco supported.
     *
     * @return {@code true} if pco supported, {@code false} otherwise.
     */
    public boolean isPCOSupported() {
        return isInteroperableCapabilitySupported(BIT_4_SET);
    }

    /**
     * Checks if pco enabled.
     *
     * @return {@code true} if pco enabled, {@code false} otherwise.
     */
    public boolean isPCOEnabled() {
        return isInteroperableCapabilityEnabled(BIT_4_SET);
    }

    /**
     * Checks if rider position supported.
     *
     * @return {@code true} if rider position supported, {@code false} otherwise.
     */
    public boolean isRiderPositionSupported() {
        return isInteroperableCapabilitySupported(BIT_5_SET);
    }

    /**
     * Checks if rider position enabled.
     *
     * @return {@code true} if rider position enabled, {@code false} otherwise.
     */
    public boolean isRiderPositionEnabled() {
        return isInteroperableCapabilityEnabled(BIT_5_SET);
    }

    /**
     * Checks if torque barycenter supported.
     *
     * @return {@code true} if torque barycenter supported, {@code false} otherwise.
     */
    public boolean isTorqueBarycenterSupported() {
        return isInteroperableCapabilitySupported(BIT_6_SET);
    }

    /**
     * Checks if torque barycenter enabled.
     *
     * @return {@code true} if torque barycenter enabled, {@code false} otherwise.
     */
    public boolean isTorqueBarycenterEnabled() {
        return isInteroperableCapabilityEnabled(BIT_6_SET);
    }

    @Override
    public String toString() {
        return format(
                "subPage 0x%02X 4Hz (supported %s enabled %s) " +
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

    /**
     * Create a byte array for setting the supported and enabled capabilities.
     * 
     * @param supportedMask the mask for supported capabilities
     * @param enabledMask   the mask for enabled capabilities
     * @return the byte array
     */
    @VisibleForTesting
    public static byte[] createBytes(byte supportedMask, byte enabledMask) {
        return new byte[] {
                SUB_PAGE_NR,
                (byte) 0xFF,
                (byte) 0xFF,
                supportedMask,
                (byte) 0xFF,
                enabledMask,
                (byte) 0xFF
        };
    }

    /**
     * Get the mask to apply to the interoperable capabilities mask.
     * 
     * @param bitMask the bitmask to apply
     * @param enable  if enable, disable or ignore capability settings
     * @return the mask to apply to the interoperable capabilities mask
     */
    private static byte mask(byte bitMask, Boolean enable) {
        return (byte) (enable == null ? 0b11111111 : ~bitMask);
    }

    /**
     * Get the value to enable/disable capability.
     * 
     * @param bitMask the bitmask to apply
     * @param enable  if enable/disable capability.
     * @return the value to enable or disable capability.
     */
    private static byte value(byte bitMask, Boolean enable) {
        return (byte) (enable != null && enable == true ? 0b00000000 : bitMask);
    }

    private boolean isInteroperableCapabilitySupported(byte bitMask) {
        return (getDataSubPageBytes()[3] & bitMask) == 0;
    }

    private boolean isInteroperableCapabilityEnabled(byte bitMask) {
        return isInteroperableCapabilitySupported(bitMask) && (getDataSubPageBytes()[5] & bitMask) == 0;
    }
}