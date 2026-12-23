package be.glever.antplus.fec.datapage;

import be.glever.antplus.common.datapage.registry.AbstractDataPageRegistry;
import be.glever.antplus.common.datapage.registry.CommonDataPageRegistry;
import be.glever.antplus.fec.datapage.main.FecDataPage10GeneralFeData;
import be.glever.antplus.fec.datapage.main.FecDataPage19Bike;

/**
 * Registry for Fec Data Page.
 */
public class FecDataPageRegistry extends AbstractDataPageRegistry {
    /**
     * Constructs a new {@link FecDataPageRegistry}.
     */
    public FecDataPageRegistry() {
        super(new CommonDataPageRegistry());

        add(FecDataPage10GeneralFeData.PAGE_NR, FecDataPage10GeneralFeData::new);
        add(FecDataPage19Bike.PAGE_NR, FecDataPage19Bike::new);
    }
}
