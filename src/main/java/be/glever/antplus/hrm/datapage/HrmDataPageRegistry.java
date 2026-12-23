package be.glever.antplus.hrm.datapage;

import be.glever.antplus.common.datapage.registry.AbstractDataPageRegistry;
import be.glever.antplus.common.datapage.registry.CommonDataPageRegistry;
import be.glever.antplus.hrm.datapage.background.*;
import be.glever.antplus.hrm.datapage.main.HrmDataPage00Default;
import be.glever.antplus.hrm.datapage.main.HrmDataPage04PreviousHeartBeatEvent;
import be.glever.antplus.hrm.datapage.main.HrmDataPage05SwimIntervalSummary;

/**
 * Registry for Hrm Data Page.
 */
public class HrmDataPageRegistry extends AbstractDataPageRegistry {
    /**
     * Constructs a new {@link HrmDataPageRegistry}.
     */
    public HrmDataPageRegistry() {
        super(new CommonDataPageRegistry());

        // add hrm specific datapages here
        add(HrmDataPage00Default.PAGE_NR, HrmDataPage00Default::new);
        add(HrmDataPage04PreviousHeartBeatEvent.PAGE_NR, HrmDataPage04PreviousHeartBeatEvent::new);
        add(HrmDataPage05SwimIntervalSummary.PAGE_NR, HrmDataPage05SwimIntervalSummary::new);

        add(HrmDataPage01CumulativeOperatingTime.PAGE_NR, HrmDataPage01CumulativeOperatingTime::new);
        add(HrmDataPage02ManufacturerInformation.PAGE_NR, HrmDataPage02ManufacturerInformation::new);
        add(HrmDataPage03ProductInformation.PAGE_NR, HrmDataPage03ProductInformation::new);
        add(HrmDataPage06Capabilities.PAGE_NR, HrmDataPage06Capabilities::new);
        add(HrmDataPage07BatteryStatus.PAGE_NR, HrmDataPage07BatteryStatus::new);
    }
}
