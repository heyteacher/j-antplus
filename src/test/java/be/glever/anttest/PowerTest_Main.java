package be.glever.anttest;

import static java.lang.String.format;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import be.glever.ant.AntException;
import be.glever.ant.message.AntMessage;
import be.glever.ant.message.data.AcknowledgeDataMessage;
import be.glever.ant.message.data.BroadcastDataMessage;
import be.glever.ant.usb.AbstractAntUsbDevice;
import be.glever.ant.usb.AntUsbDeviceFactory;
import be.glever.ant.util.ByteUtils;
import be.glever.antplus.common.datapage.AbstractAntPlusDataPage;
import be.glever.antplus.common.datapage.DataPage70Request;
import be.glever.antplus.power.PowerChannel;
import be.glever.antplus.power.constants.PowerChannelPeriod;
import be.glever.antplus.power.datapage.AbstractPowerDataSubPage;
import be.glever.antplus.power.datapage.PowerDataPageRegistry;
import be.glever.antplus.power.datapage.main.PowerDataPage02GetSetParameters;
import be.glever.antplus.power.datapage.main.PowerDataSubPage01CrankParameters;
import be.glever.antplus.power.datapage.main.PowerDataSubPageFEAdvancedCapabilities2;
import be.glever.util.logging.Log;
import reactor.core.Disposable;

public class PowerTest_Main {
    private static final Log LOG = Log.getLogger(HrmTest_Main.class);

    private static final int REQUEST_ADVANCED_CAPABILITIES = 1;
    private static final int SET_ADVANCED_CAPABILITIES = 2;
    private static final int REQUEST_CRANK_LENGTH = 3;
    private static final int SET_CRANK_LENGTH = 4;
    private static final int EXIT = -1;

    private static final int ENABLE_8_HERTZ = 1;
    private static final int ENABLE_POWER_PHASE = 3;
    private static final int ENABLE_PCO = 4;
    private static final int ENABLE_RIDER_POSITION = 5;
    private static final int ENABLE_TORQUE_BARYCENTER = 6;
    private static final int ENABLE_ALL = 7;

    final private PowerDataPageRegistry registry = new PowerDataPageRegistry();
    private Scanner scanner = new Scanner(System.in);

    private AbstractAntUsbDevice device = null;
    private PowerChannel channel = null;
    private Disposable channelStremSubscription = null;

    public static void main(String[] args) throws Exception {
        new PowerTest_Main();
    }

    private PowerTest_Main() throws IOException {
        listenAdapter();
    }

    /**
     * Listens for ANT USB devices and starts listening on the first one found.
     */
    private void listenAdapter() {
        try {
            LOG.debug(() -> "<listenAdapter>: ");
            if (device == null) {
                device = AntUsbDeviceFactory.getAvailableAntDevices().stream().findFirst().get();
                device.initialize();
            }
            listenChannel(device, PowerChannelPeriod.PERIOD4HERTZ);
        } catch (NoSuchElementException nsee) {
            LOG.error(() -> "(listenAdapter): no ANTUSB device found");
        } catch (InterruptedException ie) {
            LOG.error(() -> "(listenAdapter): Thread Interrupted");
        }
    }

    /**
     * create a channel and start listening on it.
     * 
     * @param device        the ANT USB device
     * @param channelPeriod the channel period
     * @return the channel
     * @throws InterruptedException
     */
    private void listenChannel(AbstractAntUsbDevice device, PowerChannelPeriod channelPeriod)
            throws InterruptedException {
        LOG.info(() -> (format("<listenChannel>: power channel period %s", channelPeriod)));
        try {
            if (channel != null) {
                device.closeChannel(channel.getChannelNumber());
                if (channelStremSubscription != null && !channelStremSubscription.isDisposed()) {
                    channelStremSubscription.dispose();
                }
            }
        } catch (AntException e) {
        } // channels stay open on usb dongle even if program shuts down.
        channel = new PowerChannel(device, channelPeriod);
        channelStremSubscription = channel.getEvents().doOnNext(this::handle).subscribe();
        mainScanCommand(device, channel);
    }

    /**
     * Handles the main scan command.
     * 
     * @param device  the ANT USB device
     * @param channel the channel
     * @throws InterruptedException
     * @throws IOException
     */
    private void mainScanCommand(AbstractAntUsbDevice device, PowerChannel channel)
            throws InterruptedException {
        printMainUsage();
        while (true) {
            switch (scanner.hasNextInt() ? scanner.nextInt() : -1) {
                case REQUEST_ADVANCED_CAPABILITIES:
                    requestAdvancedCapabilities(device, channel);
                    break;
                case SET_ADVANCED_CAPABILITIES:
                    setAdvancedCapabilities(device, channel);
                    break;
                case REQUEST_CRANK_LENGTH:
                    requestCrankLength(device, channel);
                    break;
                case SET_CRANK_LENGTH:
                    setCrankLength(device, channel);
                    break;
                case EXIT:
                    try {
                        device.closeAllChannels();
                        device.close();
                    } catch (Throwable t) {
                    } finally {
                        System.exit(0);
                    }
                    break;
                default:
                    LOG.error(() -> ("(mainScanCommand): unknown command"));
                    break;
            }
            printMainUsage();
        }
    }

    /**
     * Requests advanced capabilities from the device.
     * 
     * @param device  the ANT USB device
     * @param channel the channel
     * @throws InterruptedException
     */
    private static void requestAdvancedCapabilities(AbstractAntUsbDevice device, PowerChannel channel)
            throws InterruptedException {
        sendMessage(device, channel.getChannelNumber(),
                new DataPage70Request(
                        2,
                        false,
                        false,
                        (byte) 0x02,
                        (byte) 0xFE));
    }

    /**
     * Handles the set advanced capabilities scan command.
     * 
     * @param device  the ANT USB device
     * @param channel the channel
     * @throws InterruptedException
     */
    private void setAdvancedCapabilities(AbstractAntUsbDevice device, PowerChannel channel)
            throws InterruptedException {
        printSetAdvancedCapabilitiesUsage();
        AbstractPowerDataSubPage subPage;
        PowerChannelPeriod powerChannelPeriod = null;
        int capability = scanner.hasNextInt() ? scanner.nextInt() : -1;
        switch (capability) {
            case ENABLE_8_HERTZ:
                Boolean enable8Hz = enabledScanCommand("8 Hz");
                if (enable8Hz != null) {
                    powerChannelPeriod = enable8Hz ? PowerChannelPeriod.PERIOD8HERTZ
                            : PowerChannelPeriod.PERIOD4HERTZ;
                }
                subPage = new PowerDataSubPageFEAdvancedCapabilities2(enable8Hz, null, null, null, null);
                break;
            case ENABLE_POWER_PHASE:
                subPage = new PowerDataSubPageFEAdvancedCapabilities2(null, enabledScanCommand("Power Phase"), null,
                        null, null);
                break;
            case ENABLE_PCO:
                subPage = new PowerDataSubPageFEAdvancedCapabilities2(null, null, enabledScanCommand("PCO"), null,
                        null);
                break;
            case ENABLE_RIDER_POSITION:
                subPage = new PowerDataSubPageFEAdvancedCapabilities2(null, null, null,
                        enabledScanCommand("Rider Position"), null);
                break;
            case ENABLE_TORQUE_BARYCENTER:
                subPage = new PowerDataSubPageFEAdvancedCapabilities2(null, null, null, null,
                        enabledScanCommand("Torque Barycenter"));
                break;
            case ENABLE_ALL:
                boolean enable = enabledScanCommand("All");
                powerChannelPeriod = enable ? PowerChannelPeriod.PERIOD8HERTZ : PowerChannelPeriod.PERIOD4HERTZ;
                subPage = new PowerDataSubPageFEAdvancedCapabilities2(enable, enable, enable, enable, enable);
                break;
            default:
                LOG.error(() -> format("(setAdvancedCapabilitiesScanCommand): unknown command %d", capability));
                return;
        }
        LOG.info(() -> format("(setAdvancedCapabilitiesScanCommand): set advanced capability subpage: %s",
                ByteUtils.hexString(subPage.getDataSubPageBytes())));
        sendMessage(device, channel.getChannelNumber(), new PowerDataPage02GetSetParameters(subPage));
        if (powerChannelPeriod != null) {
            if (powerChannelPeriod == PowerChannelPeriod.PERIOD8HERTZ) {
                listenChannel(device, PowerChannelPeriod.PERIOD8HERTZ);
            } else {
                listenChannel(device, PowerChannelPeriod.PERIOD4HERTZ);
            }
        }
        requestAdvancedCapabilities(device, channel);
    }

    /**
     * Requests crank length from the device.
     * 
     * @param device  the ANT USB device
     * @param channel the channel
     * @throws InterruptedException
     */
    private static void requestCrankLength(AbstractAntUsbDevice device, PowerChannel channel)
            throws InterruptedException {
        sendMessage(device, channel.getChannelNumber(),
                new DataPage70Request(
                        2,
                        false,
                        false,
                        (byte) 0x02,
                        (byte) 0x01));
    }

    /**
     * Sets the crank length.
     * 
     * @param device  the ANT USB device
     * @param channel the channel
     * @throws InterruptedException
     */
    private void setCrankLength(AbstractAntUsbDevice device, PowerChannel channel) throws InterruptedException {
        System.out.println("Enter crank length in millimeters (e.g. 172.5):\n");
        System.out.print("> ");
        double crankLength = scanner.hasNextDouble() ? scanner.nextDouble() : -1;
        if (crankLength < 125 || crankLength > 300) {
            LOG.error(() -> ("(mainScanCommand): crank length must be between 125.0 and 300.0 mm"));
            printMainUsage();
            return;
        }
        // set crank length
        sendMessage(device, channel.getChannelNumber(),
                new PowerDataPage02GetSetParameters(
                        new PowerDataSubPage01CrankParameters(crankLength)));
        // request crank length with 2 seconds delay
        requestCrankLength(device, channel);
    }

    /**
     * handles the scan command for enabling/disabling a capability
     * 
     * @param capabilityName the name of the capability
     * @return true if the capability is enabled, false if disabled, null if no
     *         valid input
     */
    private Boolean enabledScanCommand(String capabilityName) {
        System.out.println("\n Enable " + capabilityName + "?:\n");
        System.out.println("- e: enable");
        System.out.println("- d: disable");
        System.out.print("\n> ");
        String enabled = scanner.hasNext() ? scanner.next() : "";
        if (enabled.equals("e")) {
            System.out.println(format("(enabledScanCommand): enable %s\n", capabilityName));
            return true;
        } else if (enabled.equals("d")) {
            System.out.println(format("(enabledScanCommand): disabled %s\n", capabilityName));
            return false;
        }
        return null;
    }

    /**
     * Prints the main usage.
     */
    private static void printMainUsage() {
        System.out.println("Commands available:\n");
        System.out.println(format("-  %s : Request Advanced Capabilities", REQUEST_ADVANCED_CAPABILITIES));
        System.out.println(format("-  %s : Set Advanced Capabilities", SET_ADVANCED_CAPABILITIES));
        System.out.println(format("-  %s : Request Crank Length", REQUEST_CRANK_LENGTH));
        System.out.println(format("-  %s : Set Crank Length", SET_CRANK_LENGTH));
        System.out.println(format("- %s : exit", EXIT));
        System.out.print("\n> ");
    }

    /**
     * Prints the set advanced capabilities usage.
     */
    private static void printSetAdvancedCapabilitiesUsage() {
        System.out.println("Set Advanced Capabilities Commands available:\n");
        System.out.println(format("- %s : 8 Hz", ENABLE_8_HERTZ));
        System.out.println(format("- %s : Power Phase", ENABLE_POWER_PHASE));
        System.out.println(format("- %s : PCO", ENABLE_PCO));
        System.out.println(format("- %s : Rider Position", ENABLE_RIDER_POSITION));
        System.out.println(format("- %s : Torque Barycenter", ENABLE_TORQUE_BARYCENTER));
        System.out.println(format("- %s : All", ENABLE_ALL));
        System.out.print("\n> ");
    }

    /**
     * Sends a message to the device.
     * 
     * @param device        the ANT USB device
     * @param channelNumber the channel number
     * @param dataPage      the data page
     * @throws InterruptedException
     */
    private static void sendMessage(AbstractAntUsbDevice device, byte channelNumber, AbstractAntPlusDataPage dataPage)
            throws InterruptedException {
        LOG.debug(() -> format("<sendMessage>: page %s channel number %d", dataPage, channelNumber));
        device.send(new AcknowledgeDataMessage(channelNumber, dataPage.getDataPageBytes()));
        Thread.sleep(2000);
    }

    /**
     * Handles an ANT message.
     * 
     * @param antMessage the ANT message
     */
    private void handle(AntMessage antMessage) {
        if (antMessage instanceof BroadcastDataMessage msg) {
            byte[] payLoad = msg.getPayLoad();
            AbstractAntPlusDataPage dataPage = registry.constructDataPage(payLoad);
            if (dataPage == null) {
                // page not in registry
                System.out.println(format("page not registered payload %s", ByteUtils.hexString(payLoad)));
                return;
            }
            if (dataPage instanceof PowerDataPage02GetSetParameters) {
                System.out.println(format("\n\n%s", dataPage));
            } else {
                // print page in same line
                System.out.print(format("%s\r", dataPage));
            }
            System.out.flush();
        } else if (antMessage instanceof AcknowledgeDataMessage msg) {
            byte[] payLoad = msg.getPayLoad();
            AbstractAntPlusDataPage dataPage = registry.constructDataPage(payLoad);
            System.out.println(format("page 0x%02X ACK", dataPage.getPageNumber()));
        }
    }
}
