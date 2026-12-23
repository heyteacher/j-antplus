package be.glever.anttest;

import be.glever.ant.message.AntMessage;
import be.glever.ant.message.data.BroadcastDataMessage;
import be.glever.ant.usb.AbstractAntUsbDevice;
import be.glever.ant.usb.AntUsbDeviceFactory;
import be.glever.antplus.common.datapage.AbstractAntPlusDataPage;
import be.glever.antplus.speedcadence.SpeedChannel;
import be.glever.antplus.speedcadence.datapage.SpeedCadenceDataPageRegistry;
import be.glever.antplus.speedcadence.datapage.main.SpeedCadenceDataPage05Motion;
import be.glever.util.logging.Log;

import java.io.IOException;

public class SpeedTest_Main {
    private static final Log LOG = Log.getLogger(SpeedTest_Main.class);
    private final SpeedCadenceDataPageRegistry registry = new SpeedCadenceDataPageRegistry();

    private int prevSpeedRevCount = 0;
    private int firstSpeedRevCount = 0;
    private long prevSpeedEventTime = 0;

    private SpeedTest_Main() throws IOException {
        try (AbstractAntUsbDevice device = AntUsbDeviceFactory.getAvailableAntDevices().stream().findFirst()
                .orElseThrow(() -> new IllegalStateException("No devices found"))) {
            device.initialize();
            device.closeAllChannels(); // channels stay open on usb dongle even if program shuts down.
            SpeedChannel channel = new SpeedChannel(device);
            channel.getEvents().doOnNext(this::handle).subscribe();
            System.in.read();
        }
    }

    public static void main(String[] args) throws Exception {
        new SpeedTest_Main();
    }

    private void handle(AntMessage antMessage) {
        if (antMessage instanceof BroadcastDataMessage msg) {
            byte[] payLoad = msg.getPayLoad();
            removeToggleBit(payLoad);
            AbstractAntPlusDataPage dataPage = registry.constructDataPage(payLoad);

            LOG.debug(() -> "Received data page " + dataPage.toString());
            if (dataPage instanceof SpeedCadenceDataPage05Motion) {
                calcSpeedDistance((SpeedCadenceDataPage05Motion) dataPage);
            }
        }
        // else {
        // LOG.warn(()->format("Ignoring message %s", antMessage));
        // }
    }

    private void calcSpeedDistance(SpeedCadenceDataPage05Motion dataPage) {
        int curRevCount = dataPage.getCumulativeRevolutions();

        if (firstSpeedRevCount == 0)
            firstSpeedRevCount = curRevCount;

        // Skip this, if we get the same measurement as last time
        if (firstSpeedRevCount == curRevCount)
            return;

        double circumference = Math.PI * (double) 69;
        long speedEventTime = dataPage.getEventTime();
        boolean isMoving = dataPage.isMoving();

        // Can only calculate speed, if we've actually moved yet
        double speed = (prevSpeedEventTime == 0) ? 0
                : calculateSpeed(circumference, prevSpeedRevCount, curRevCount, prevSpeedEventTime, speedEventTime);
        double kmhSpeed = speed * 3.6;
        double travelledDistance = calculateDistance(circumference, curRevCount, firstSpeedRevCount);

        LOG.info(() -> (String.format(
                "The bike is currently moving %s, speed %s km/h and travelled %s m.  ",
                isMoving,
                kmhSpeed,
                travelledDistance)));

        prevSpeedRevCount = curRevCount;
        prevSpeedEventTime = speedEventTime;
    }

    /**
     * Calculate the speed in m/s from a current and a previous measurement
     *
     * @param circumference of the wheel
     * @param prevRevCount  the previous revolution count
     * @param curRevCount   the current revolution count
     * @param prevTime      the previous time
     * @param curTime       the current time
     * @return the speed in m/s
     */
    private double calculateSpeed(double circumference, int prevRevCount, int curRevCount, long prevTime,
            long curTime) {
        double timeDiff = curTime - prevTime;
        double revDiff = curRevCount - prevRevCount;
        return 1000 * circumference * (revDiff / timeDiff);
    }

    private double calculateDistance(double circumference, int curRevCount, int firstRevCount) {
        return circumference * (curRevCount - firstRevCount);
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
