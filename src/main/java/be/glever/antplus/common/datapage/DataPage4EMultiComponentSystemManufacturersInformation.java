package be.glever.antplus.common.datapage;

/**
 * ANT+ Data Page 0x4E: Multi Component System Manufacturers Information.
 */
public class DataPage4EMultiComponentSystemManufacturersInformation extends AbstractAntPlusDataPage {
    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x4E;

    /**
     * Constructs a new
     * {@link DataPage4EMultiComponentSystemManufacturersInformation}.
     *
     * @param dataPageBytes the data page bytes
     */
    public DataPage4EMultiComponentSystemManufacturersInformation(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    /**
     * Returns the component identifier.
     *
     * @return the component identifier.
     */
    public byte getComponentIdentifier() {
        return getDataPageBytes()[2];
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
        return dataPageSubArray(6, 8);
    }
}
