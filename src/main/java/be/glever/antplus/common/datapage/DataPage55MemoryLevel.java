package be.glever.antplus.common.datapage;

/**
 * ANT+ Data Page 0x55: Memory Level.
 */
public class DataPage55MemoryLevel extends AbstractAntPlusDataPage {
    /**
     * Data page number.
     */
    public static final byte PAGE_NR = 0x55;

    /**
     * Constructs a new {@link DataPage55MemoryLevel}.
     *
     * @param dataPageBytes the data page bytes
     */
    public DataPage55MemoryLevel(byte[] dataPageBytes) {
        super(dataPageBytes);
    }

    @Override
    public byte getPageNumber() {
        return PAGE_NR;
    }

    /**
     * Returns the percent used.
     *
     * @return the percent used.
     */
    public byte getPercentUsed() {
        return getDataPageBytes()[4];
    }

    /**
     * Returns the total size.
     *
     * @return the total size.
     */
    public byte[] getTotalSize() {
        return super.dataPageSubArray(5, 7);
    }

    /**
     * Returns the total size unit.
     *
     * @return the total size unit.
     */
    public byte getTotalSizeUnit() {
        return getDataPageBytes()[7];
    }
}
