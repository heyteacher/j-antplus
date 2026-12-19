package be.glever.antplus.power;

import be.glever.ant.channel.AntChannel;
import be.glever.ant.channel.AntChannelId;
import be.glever.ant.channel.AntChannelNetwork;
import be.glever.ant.channel.AntChannelTransmissionType;
import be.glever.ant.constants.AntChannelType;
import be.glever.ant.constants.AntNetworkKeys;
import be.glever.ant.constants.AntPlusDeviceType;
import be.glever.ant.message.AntMessage;
import be.glever.ant.message.channel.ChannelEventOrResponseMessage;
import be.glever.ant.message.data.BroadcastDataMessage;
import be.glever.ant.usb.AbstractAntUsbDevice;
import be.glever.antplus.common.datapage.DataPage81ProductInformation;
import be.glever.antplus.power.constants.PowerChannelPeriod;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.Arrays;

/**
 * ANT channel for Power.
 */
public class PowerChannel extends AntChannel {
	/**
	 * Channel frequency.
	 */
	public static final byte CHANNEL_FREQUENCY = 0x39; // RF Channel 57 (2457MHz)
	/**
	 * Default public network.
	 */
	public static final byte DEFAULT_PUBLIC_NETWORK = 0x00;

	private Flux<AntMessage> eventFlux;

	/**
	 * Pair with any (the first found) Power at 4Hz.
	 *
	 * @param device the device to pair with
	 */
	public PowerChannel(AbstractAntUsbDevice device) {
		this(device, PowerChannelPeriod.PERIOD_4_HERTZ);
	}

	/**
	 * Pair with a known device at 4Hz.
	 *
	 * @param device        the device to pair with
	 * @param channelPeriod the channel period (4hz or 8hz)
	 */
	public PowerChannel(AbstractAntUsbDevice device, PowerChannelPeriod channelPeriod) {
		this(device, DEVICE_NUMBER_WILDCARD, channelPeriod);
	}

	/**
	 * Pair with a known device at 4Hz.
	 *
	 * @param device       the device to pair with
	 * @param deviceNumber the device number
	 */
	public PowerChannel(AbstractAntUsbDevice device, Long deviceNumber) {
		this(device, deviceNumber, PowerChannelPeriod.PERIOD_4_HERTZ);
	}

	/**
	 * Pair with a known device.
	 * <p>
	 * > The device number needs to be as unique as possible across production
	 * units. An example of achieving this specification is
	 * to use the lowest two bytes of the serial number of the device for the device
	 * number of the ANT channel parameter; ensure
	 * that the device has a set serial number.
	 *
	 * @param device        the device to pair with
	 * @param deviceNumber  the device number
	 * @param channelPeriod the channel period (4hz or 8hz)
	 */
	public PowerChannel(AbstractAntUsbDevice device, Long deviceNumber, PowerChannelPeriod channelPeriod) {
		setDeviceNumber(deviceNumber);
		setChannelType(AntChannelType.BIDIRECTIONAL_SLAVE);
		setNetwork(new AntChannelNetwork(DEFAULT_PUBLIC_NETWORK, AntNetworkKeys.ANT_PLUS_NETWORK_KEY));
		setRfFrequency(CHANNEL_FREQUENCY);
		setChannelId(
				new AntChannelId(
						AntChannelTransmissionType.PAIRING_TRANSMISSION_TYPE,
						AntPlusDeviceType.Power,
						DataPage81ProductInformation.getDeviceNumberAsBytes(getDeviceNumber())));
		setChannelPeriod(channelPeriod.getValue());

		device.openChannel(this).block(Duration.ofSeconds(10));
	}

	@Override
	public void subscribeTo(Flux<AntMessage> messageFlux) {
		eventFlux = messageFlux
				.filter(this::isMatchingAntMessage)
				.distinctUntilChanged(page -> page != null ? page.toByteArray() : new byte[] {}, Arrays::equals);
	}

	@Override
	public Flux<AntMessage> getEvents() {
		return eventFlux;
	}

	private boolean isMatchingAntMessage(AntMessage message) {
		if (message.getMessageId() == BroadcastDataMessage.MSG_ID) {
			return ((BroadcastDataMessage) message).getChannelNumber() == super.getChannelNumber();
		} else if (message.getMessageId() == ChannelEventOrResponseMessage.MSG_ID) {
			return ((ChannelEventOrResponseMessage) message).getChannelNumber() == super.getChannelNumber();
		}
		return false;
	}
}
