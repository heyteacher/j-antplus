package be.glever.anttest;

import static java.lang.String.format;

import java.io.IOException;
import java.util.Scanner;

import be.glever.ant.message.AntMessage;
import be.glever.ant.message.data.AcknowledgeDataMessage;
import be.glever.ant.message.data.BroadcastDataMessage;
import be.glever.ant.usb.AbstractAntUsbDevice;
import be.glever.ant.usb.AntUsbDeviceFactory;
import be.glever.ant.util.ByteUtils;
import be.glever.antplus.common.datapage.AbstractAntPlusDataPage;
import be.glever.antplus.common.datapage.DataPage70Request;
import be.glever.antplus.common.datapage.DataPage80ManufacturersInformation;
import be.glever.antplus.common.datapage.DataPage81ProductInformation;
import be.glever.antplus.common.datapage.DataPage82BatteryStatus;
import be.glever.antplus.power.PowerChannel;
import be.glever.antplus.power.datapage.PowerDataPageRegistry;
import be.glever.antplus.power.datapage.main.PowerDataPage02GetSetParameters;
import be.glever.antplus.power.datapage.main.PowerDataPage10PowerOnly;
import be.glever.antplus.power.datapage.main.PowerDataPage11WheelTorque;
import be.glever.antplus.power.datapage.main.PowerDataPage12CrankTorque;
import be.glever.antplus.power.datapage.main.PowerDataPage13TorqueEffectivenessPedalSmoothness;
import be.glever.antplus.power.datapage.main.PowerDataPage20CrankTorqueFrequency;
import be.glever.antplus.power.datapage.main.PowerDataSubPage01CrankParameters;
import be.glever.util.logging.Log;

public class PowerTest_Main {
    private static final Log LOG = Log.getLogger(HrmTest_Main.class);

    private static final int EXIT = 0;
    private static final int REQUEST_ADVANCED_CAPABILITIES = 1;
    private static final int REQUEST_CRANK_LENGTH = 2;
    private static final int SET_CRANK_LENGTH = 3;

    final private PowerDataPageRegistry registry = new PowerDataPageRegistry();

    public static void main(String[] args) throws Exception {
        new PowerTest_Main();
    }

    private PowerTest_Main() throws IOException, InterruptedException {

        try (AbstractAntUsbDevice device = AntUsbDeviceFactory.getAvailableAntDevices().stream().findFirst()
                .orElseThrow(() -> new IllegalStateException("No devices found"))) {
            device.initialize();
            device.closeAllChannels(); // channels stay open on usb dongle even if program shuts down.
            PowerChannel channel = new PowerChannel(device);
            channel.getEvents().doOnNext(this::handle).subscribe();
            usage();
            Scanner sc = new Scanner(System.in);
            boolean scannerExit = false;
            while (!scannerExit && sc.hasNextInt()) {
                int command = sc.nextInt();
                switch (command) {
                    case REQUEST_ADVANCED_CAPABILITIES:
                        // request Advanced Capabilities 2
                        sendMessage(device, channel.getChannelNumber(),
                                new DataPage70Request(
                                        2,
                                        false,
                                        false,
                                        (byte) 0x02,
                                        (byte) 0xFE));
                        break;
                    case REQUEST_CRANK_LENGTH:
                        // request Crank Parameters
                        sendMessage(device, channel.getChannelNumber(),
                                new DataPage70Request(
                                        2,
                                        false,
                                        false,
                                        (byte) 0x02,
                                        (byte) 0x01));
                        break;
                    case SET_CRANK_LENGTH:
                        System.out.println("enter crank length in mm:");
                        System.out.print("> ");
                        double crankLength = sc.nextDouble();
                        if (crankLength < 125 || crankLength > 300) {
                            System.out.println("\nCrank length must be between 125 and 300 mm\n");
                            usage();
                            break;
                        }
                        // set crank length
                        sendMessage(device, channel.getChannelNumber(),
                                new PowerDataPage02GetSetParameters(
                                        new PowerDataSubPage01CrankParameters(crankLength)));
                        // request crank length
                        Thread.sleep(1000);
                        sendMessage(device, channel.getChannelNumber(),
                                new DataPage70Request(
                                        2,
                                        false,
                                        false,
                                        (byte) 0x02,
                                        (byte) 0x01));
                        break;
                    case EXIT:
                        scannerExit = true;
                        break;
                    default:
                        System.out.println(format("Unknown command '%d'\n", command));
                        usage();
                        break;
                }
            }
            sc.close();
        }
    }

    private void usage() {
        System.out.println("Use one of the following commands:\n");
        System.out
                .println(format("- %s : Request Advanced Capabilities", REQUEST_ADVANCED_CAPABILITIES));
        System.out.println(format("- %s : Request Crank Length", REQUEST_CRANK_LENGTH));
        System.out.println(format("- %s : Set Crank Length", SET_CRANK_LENGTH));
        System.out.println(format("- %s : exit", EXIT));
        System.out.print("\n> ");
    }

    private static void sendMessage(AbstractAntUsbDevice device, byte channelNumber, AbstractAntPlusDataPage dataPage) {
        LOG.debug(() -> format("Send page %s", dataPage));
        device.send(new AcknowledgeDataMessage(channelNumber, dataPage.getDataPageBytes()));
    }

    private void handle(AntMessage antMessage) {
        if (antMessage instanceof BroadcastDataMessage msg) {
            byte[] payLoad = msg.getPayLoad();
            removeToggleBit(payLoad);
            AbstractAntPlusDataPage dataPage = registry.constructDataPage(payLoad);
            if (dataPage == null) {
                LOG.warn(() -> format(
                        "Page Number: Unknow, Payload %s",
                        ByteUtils.hexString(msg.getPayLoad())));
                return;
            }
            switch (dataPage) {
                case DataPage81ProductInformation productInformationPage ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Product Information, DeviceNumber: %d, " +
                                    "DeviceNumberAsString: %s, MainSwRevision: %s, " +
                                    "SupplementalSwRevision: %s",
                            dataPage.getPageNumber(),
                            productInformationPage.getDeviceNumber(),
                            productInformationPage.getDeviceNumberAsString(),
                            productInformationPage.getMainSwRevision(),
                            productInformationPage.getSupplementalSwRevision()));
                case DataPage82BatteryStatus batteryStatusPage ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Battery Status, Identifier: %s, Number of Batteries: %s, Status %s ",
                            dataPage.getPageNumber(),
                            batteryStatusPage.getBatteryIdentifier(),
                            batteryStatusPage.getNumberOfBatteries(),
                            batteryStatusPage.getBatteryStatus()));
                case PowerDataPage10PowerOnly powerPage ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Power Only, InstantaneousPower: %s, " +
                                    "InstantaneousCadence: %s, PowerDistributionPercentage: %s ",
                            powerPage.getPageNumber(),
                            powerPage.getInstantaneousPower(),
                            powerPage.getInstantaneousCadence(),
                            powerPage.getPedalPowerDistribution().getPercentage()));
                case PowerDataPage13TorqueEffectivenessPedalSmoothness powerPage ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X TE PS, LeftTorqueEffectiveness %s, RightTorqueEffectiveness %s, " +
                                    "LeftTorqueEffectiveness %s, LeftPedalSmoothness %s",
                            powerPage.getPageNumber(),
                            powerPage.getLeftTorqueEffectiveness(),
                            powerPage.getRightTorqueEffectiveness(),
                            powerPage.getLeftTorqueEffectiveness(),
                            powerPage.getLeftPedalSmoothness()));
                case PowerDataPage02GetSetParameters getSetParametersPage ->
                    LOG.info(() -> format(
                            "PageNumber: 0x%02X GetSetParameters, %s, Payload %s",
                            getSetParametersPage.getPageNumber(),
                            getSetParametersPage.getSubPage(),
                            ByteUtils.hexString(payLoad)));
                case DataPage80ManufacturersInformation _ ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Manufacturers Information",
                            dataPage.getPageNumber()));
                case PowerDataPage11WheelTorque _ ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Wheel Torque",
                            dataPage.getPageNumber()));
                case PowerDataPage12CrankTorque _ ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Crank Torque",
                            dataPage.getPageNumber()));
                case PowerDataPage20CrankTorqueFrequency _ ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Crank Torque Frequency",
                            dataPage.getPageNumber()));
                default ->
                    LOG.debug(() -> format(
                            "PageNumber: 0x%02X Not Handled, payload: %s",
                            dataPage.getPageNumber(),
                            ByteUtils.hexString(msg.getMessageContent())));
            }
        } else if (antMessage instanceof AcknowledgeDataMessage msg) {
            byte[] payLoad = msg.getPayLoad();
            removeToggleBit(payLoad);
            AbstractAntPlusDataPage dataPage = registry.constructDataPage(payLoad);
            LOG.debug(() -> format("Page Number: 0x%02X ACK", dataPage.getPageNumber()));
        }
    }

    /**
     * For the moment not taking the legacy hrm devices into account.
     * Non-legacy devices swap the first bit of the pageNumber every 4 messages.
     *
     * @param payLoad the payload
     */
    private void removeToggleBit(byte[] payLoad) {
        payLoad[0] = (byte) (0b01111111 & payLoad[0]);
    }
}
