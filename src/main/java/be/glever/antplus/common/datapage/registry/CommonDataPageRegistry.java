package be.glever.antplus.common.datapage.registry;

import be.glever.antplus.common.datapage.*;

/**
 * Registry for Common Data Page.
 */
public class CommonDataPageRegistry extends AbstractDataPageRegistry {

    /**
     * Constructs a new {@link CommonDataPageRegistry}.
     */
    public CommonDataPageRegistry() {
        add(DataPage43AntFsClientBeacon.PAGE_NR, DataPage43AntFsClientBeacon::new);
        add(DataPage44AntFsHostCommandResponse.PAGE_NR, DataPage44AntFsHostCommandResponse::new);
        add(DataPage46Request.PAGE_NR, DataPage46Request::new);
        add(DataPage47CommandStatus.PAGE_NR, DataPage47CommandStatus::new);
        add(DataPage49GenericCommand.PAGE_NR, DataPage49GenericCommand::new);
        add(DataPage4AOpenChannelCommand.PAGE_NR, DataPage4AOpenChannelCommand::new);
        add(DataPage4CModeSettingsCommand.PAGE_NR, DataPage4CModeSettingsCommand::new);
        add(DataPage4EMultiComponentSystemManufacturersInformation.PAGE_NR,
                DataPage4EMultiComponentSystemManufacturersInformation::new);
        add(DataPage4FMultiComponentSystemProductInformation.PAGE_NR,
                DataPage4FMultiComponentSystemProductInformation::new);
        add(DataPage50ManufacturersInformation.PAGE_NR, DataPage50ManufacturersInformation::new);
        add(DataPage51ProductInformation.PAGE_NR, DataPage51ProductInformation::new);
        add(DataPage52BatteryStatus.PAGE_NR, DataPage52BatteryStatus::new);
        add(DataPage53TimeAndDate.PAGE_NR, DataPage53TimeAndDate::new);
        add(DataPage54SubfieldData.PAGE_NR, DataPage54SubfieldData::new);
        add(DataPage55MemoryLevel.PAGE_NR, DataPage55MemoryLevel::new);
        add(DataPage56GetPairedDevices.PAGE_NR, DataPage56GetPairedDevices::new);
        add(DataPage57ErrorDescription.PAGE_NR, DataPage57ErrorDescription::new);
    }
}
