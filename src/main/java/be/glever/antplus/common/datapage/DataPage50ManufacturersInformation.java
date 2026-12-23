package be.glever.antplus.common.datapage;

/**
 * ANT+ Data Page 0x50: Manufacturers Information.
 */
public class DataPage50ManufacturersInformation extends AbstractAntPlusDataPage {
    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x50;

    /**
     * Constructs a new {@link DataPage50ManufacturersInformation}.
     *
     * @param dataPageBytes the data page bytes
     */
    public DataPage50ManufacturersInformation(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    /**
     * Returns the hw revision.
     *
     * @return the hw revision.
     */
    public byte getHwRevision() {
        return getDataPageBytes()[3];
    }

    /**
     * Returns the manufacturer id.
     *
     * @return the manufacturer id.
     */
    public byte[] getManufacturerId() {
        return super.dataPageSubArray(4, 6);
    }

    /**
     * Returns the model number.
     *
     * @return the model number.
     */
    public byte[] getModelNumber() {
        return super.dataPageSubArray(6, 8);
    }

    @Override
    public String toString() {
        return String.format(
                "page 0x%02X ManufacturersInformation hwRevision %d manufacturerId %s modelNumber %s",
                PAGE_NR, getHwRevision(), getManufacturerId(), getModelNumber());
    }
}
