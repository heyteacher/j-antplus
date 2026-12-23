package be.glever.antplus.speedcadence.datapage;

import be.glever.antplus.common.datapage.registry.AbstractDataPageRegistry;
import be.glever.antplus.common.datapage.registry.CommonDataPageRegistry;
import be.glever.antplus.speedcadence.datapage.background.*;
import be.glever.antplus.speedcadence.datapage.main.SpeedCadenceDataPage00Default;
import be.glever.antplus.speedcadence.datapage.main.SpeedCadenceDataPage05Motion;

/**
 * Registry for Speed Cadence Data Page.
 */
public class SpeedCadenceDataPageRegistry extends AbstractDataPageRegistry {
    /**
     * Constructs a new {@link SpeedCadenceDataPageRegistry}.
     */
    public SpeedCadenceDataPageRegistry() {
        super(new CommonDataPageRegistry());

        add(SpeedCadenceDataPage00Default.PAGE_NR, SpeedCadenceDataPage00Default::new);
        add(SpeedCadenceDataPage01CumulativeOperatingTime.PAGE_NR, SpeedCadenceDataPage01CumulativeOperatingTime::new);
        add(SpeedCadenceDataPage02ManufacturerInformation.PAGE_NR, SpeedCadenceDataPage02ManufacturerInformation::new);
        add(SpeedCadenceDataPage03ProductInformation.PAGE_NR, SpeedCadenceDataPage03ProductInformation::new);
        add(SpeedCadenceDataPage04BatteryStatus.PAGE_NR, SpeedCadenceDataPage04BatteryStatus::new);
        add(SpeedCadenceDataPage05Motion.PAGE_NR, SpeedCadenceDataPage05Motion::new);
    }
}
