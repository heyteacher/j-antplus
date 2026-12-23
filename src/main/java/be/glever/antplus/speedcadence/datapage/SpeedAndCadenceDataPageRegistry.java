package be.glever.antplus.speedcadence.datapage;

import be.glever.antplus.common.datapage.registry.AbstractDataPageRegistry;
import be.glever.antplus.common.datapage.registry.CommonDataPageRegistry;
import be.glever.antplus.speedcadence.datapage.background.SpeedCadenceDataPage01CumulativeOperatingTime;
import be.glever.antplus.speedcadence.datapage.background.SpeedCadenceDataPage02ManufacturerInformation;
import be.glever.antplus.speedcadence.datapage.background.SpeedCadenceDataPage03ProductInformation;
import be.glever.antplus.speedcadence.datapage.background.SpeedCadenceDataPage04BatteryStatus;
import be.glever.antplus.speedcadence.datapage.main.SpeedAndCadenceDataPage00Default;
import be.glever.antplus.speedcadence.datapage.main.SpeedCadenceDataPage05Motion;

/**
 * Registry for Speed And Cadence Data Page.
 */
public class SpeedAndCadenceDataPageRegistry extends AbstractDataPageRegistry {
    /**
     * Constructs a new {@link SpeedAndCadenceDataPageRegistry}.
     */
    public SpeedAndCadenceDataPageRegistry() {
        super(new CommonDataPageRegistry());

        add(SpeedAndCadenceDataPage00Default.PAGE_NR, SpeedAndCadenceDataPage00Default::new);
        add(SpeedCadenceDataPage01CumulativeOperatingTime.PAGE_NR, SpeedCadenceDataPage01CumulativeOperatingTime::new);
        add(SpeedCadenceDataPage02ManufacturerInformation.PAGE_NR, SpeedCadenceDataPage02ManufacturerInformation::new);
        add(SpeedCadenceDataPage03ProductInformation.PAGE_NR, SpeedCadenceDataPage03ProductInformation::new);
        add(SpeedCadenceDataPage04BatteryStatus.PAGE_NR, SpeedCadenceDataPage04BatteryStatus::new);
        add(SpeedCadenceDataPage05Motion.PAGE_NR, SpeedCadenceDataPage05Motion::new);
    }
}
