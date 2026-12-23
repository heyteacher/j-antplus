package be.glever.antplus.power.datapage.main;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PowerDataSubPageFEAdvancedCapabilities2Test {

        @Test
        public void getSubPageNumberReturnsFE() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes((byte) 0xFF, (byte) 0xFF));
                assertEquals((byte) 0xFE, subPage.getSubPageNumber());
        }

        @Test
        public void allCapabilitiesSupportedAndEnabledWhenBitsAreZero() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes((byte) 0x00, (byte) 0x00));
                assertTrue(subPage.is4HertzSupported());
                assertTrue(subPage.is4HertzEnabled());
                assertTrue(subPage.is8HertzSupported());
                assertTrue(subPage.is8HertzEnabled());
                assertTrue(subPage.isPowerPhaseSupported());
                assertTrue(subPage.isPowerPhaseEnabled());
                assertTrue(subPage.isPCOSupported());
                assertTrue(subPage.isPCOEnabled());
                assertTrue(subPage.isRiderPositionSupported());
                assertTrue(subPage.isRiderPositionEnabled());
                assertTrue(subPage.isTorqueBarycenterSupported());
                assertTrue(subPage.isTorqueBarycenterEnabled());
        }

        @Test
        public void noCapabilitiesSupportedOrEnabledWhenBitsAreOne() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes((byte) 0xFF, (byte) 0xFF));
                assertFalse(subPage.is4HertzSupported());
                assertFalse(subPage.is4HertzEnabled());
                assertFalse(subPage.is8HertzSupported());
                assertFalse(subPage.is8HertzEnabled());
                assertFalse(subPage.isPowerPhaseSupported());
                assertFalse(subPage.isPowerPhaseEnabled());
                assertFalse(subPage.isPCOSupported());
                assertFalse(subPage.isPCOEnabled());
                assertFalse(subPage.isRiderPositionSupported());
                assertFalse(subPage.isRiderPositionEnabled());
                assertFalse(subPage.isTorqueBarycenterSupported());
                assertFalse(subPage.isTorqueBarycenterEnabled());
        }

        @Test
        public void individualCapabilityBitsAreParsedCorrectly() {
                byte maskBit0 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_0_SET;
                byte maskBit1 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_1_SET;
                byte maskBit01 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_01_SET;
                byte maskBit3 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_3_SET;
                byte maskBit4 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_4_SET;
                byte maskBit5 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_5_SET;
                byte maskBit6 = (byte) ~PowerDataSubPageFEAdvancedCapabilities2.BIT_6_SET;

                PowerDataSubPageFEAdvancedCapabilities2 p4Hz = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes(maskBit0, (byte) 0xFF));
                assertTrue(p4Hz.is4HertzSupported());
                assertFalse(p4Hz.is8HertzSupported());
                assertFalse(p4Hz.isPowerPhaseSupported());
                assertFalse(p4Hz.isPCOSupported());
                assertFalse(p4Hz.isRiderPositionSupported());
                assertFalse(p4Hz.isTorqueBarycenterSupported());

                PowerDataSubPageFEAdvancedCapabilities2 p8Hz = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes(maskBit01, maskBit1));
                assertFalse(p8Hz.is4HertzEnabled());
                assertTrue(p8Hz.is8HertzEnabled());

                PowerDataSubPageFEAdvancedCapabilities2 powerPhase = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes(maskBit3, maskBit3));
                assertTrue(powerPhase.isPowerPhaseSupported());
                assertTrue(powerPhase.isPowerPhaseEnabled());
                assertFalse(powerPhase.is4HertzSupported());

                PowerDataSubPageFEAdvancedCapabilities2 pco = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes(maskBit4, maskBit4));
                assertTrue(pco.isPCOSupported());
                assertTrue(pco.isPCOEnabled());
                assertFalse(pco.isPowerPhaseSupported());

                PowerDataSubPageFEAdvancedCapabilities2 riderPos = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes(maskBit5, maskBit5));
                assertTrue(riderPos.isRiderPositionSupported());
                assertTrue(riderPos.isRiderPositionEnabled());
                assertFalse(riderPos.isPCOSupported());

                PowerDataSubPageFEAdvancedCapabilities2 torqueBary = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes(maskBit6, maskBit6));
                assertTrue(torqueBary.isTorqueBarycenterSupported());
                assertTrue(torqueBary.isTorqueBarycenterEnabled());
                assertFalse(torqueBary.isRiderPositionSupported());
        }

        @Test
        public void set8Hertz() {
                PowerDataSubPageFEAdvancedCapabilities2 enable8Hz = new PowerDataSubPageFEAdvancedCapabilities2(true,
                                null, null, null, null);
                assertTrue(enable8Hz.is8HertzEnabled());
                assertFalse(enable8Hz.is4HertzEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_01_SET, enable8Hz.getDataSubPageBytes()[3]);

                PowerDataSubPageFEAdvancedCapabilities2 enable4Hz = new PowerDataSubPageFEAdvancedCapabilities2(false,
                                null, null, null, null);
                assertTrue(enable4Hz.is4HertzEnabled());
                assertFalse(enable4Hz.is8HertzEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_01_SET, enable4Hz.getDataSubPageBytes()[3]);
        }

        @Test
        public void setPowerPhase() {

                PowerDataSubPageFEAdvancedCapabilities2 enable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                true, null, null, null);
                assertTrue(enable.isPowerPhaseEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_3_SET, enable.getDataSubPageBytes()[3]);

                PowerDataSubPageFEAdvancedCapabilities2 disable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                false, null, null, null);
                assertFalse(disable.isPowerPhaseEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_3_SET, disable.getDataSubPageBytes()[3]);
        }

        @Test
        public void setPCO() {
                PowerDataSubPageFEAdvancedCapabilities2 enable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                null, true, null, null);
                assertTrue(enable.isPCOEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_4_SET, enable.getDataSubPageBytes()[3]);

                PowerDataSubPageFEAdvancedCapabilities2 disable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                null, false, null, null);
                assertFalse(disable.isPCOEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_4_SET, disable.getDataSubPageBytes()[3]);

        }

        @Test
        public void setRiderPosition() {
                PowerDataSubPageFEAdvancedCapabilities2 enable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                null, null, true, null);
                assertTrue(enable.isRiderPositionEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_5_SET, enable.getDataSubPageBytes()[3]);

                PowerDataSubPageFEAdvancedCapabilities2 disable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                null, null, false, null);
                assertNotNull(disable);
                assertFalse(disable.isRiderPositionEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_5_SET, disable.getDataSubPageBytes()[3]);
        }

        @Test
        public void setTorqueBarycenter() {
                PowerDataSubPageFEAdvancedCapabilities2 enable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                null, null, null, true);
                assertTrue(enable.isTorqueBarycenterEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_6_SET, enable.getDataSubPageBytes()[3]);

                PowerDataSubPageFEAdvancedCapabilities2 disable = new PowerDataSubPageFEAdvancedCapabilities2(null,
                                null, null, null, false);
                assertFalse(disable.isTorqueBarycenterEnabled());
                assertEquals(~PowerDataSubPageFEAdvancedCapabilities2.BIT_6_SET, disable.getDataSubPageBytes()[3]);
        }

        @Test
        public void booleanConstructorAllEnabled() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                true, true, true, true, true);
                assertEquals(0b00000001, subPage.getDataSubPageBytes()[5]);
                assertFalse(subPage.is4HertzEnabled());
                assertTrue(subPage.is8HertzEnabled());
                assertTrue(subPage.isPowerPhaseEnabled());
                assertTrue(subPage.isPCOEnabled());
                assertTrue(subPage.isRiderPositionEnabled());
                assertTrue(subPage.isTorqueBarycenterEnabled());
        }

        @Test
        public void booleanConstructorAllDisabled() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                false, false, false, false, false);
                assertEquals(0b01111010, subPage.getDataSubPageBytes()[5]);
                assertTrue(subPage.is4HertzEnabled());
                assertFalse(subPage.is8HertzEnabled());
                assertFalse(subPage.isPowerPhaseEnabled());
                assertFalse(subPage.isPCOEnabled());
                assertFalse(subPage.isRiderPositionEnabled());
                assertFalse(subPage.isTorqueBarycenterEnabled());
        }

        @Test
        public void booleanConstructorPowerPhaseIndependentOf4Hz() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                true /* 8 Hz */, false /* Power Phase */, true /* PCO */,
                                true /* Rider Position */, true /* Torque Barycenter */);

                assertEquals(0b001001, subPage.getDataSubPageBytes()[5] & 0xFF);
                assertFalse(subPage.is4HertzEnabled());
                assertTrue(subPage.is8HertzEnabled());
                assertFalse(subPage.isPowerPhaseEnabled());
                assertTrue(subPage.isPCOEnabled());
                assertTrue(subPage.isRiderPositionEnabled());
                assertTrue(subPage.isTorqueBarycenterEnabled());
        }

        @Test
        public void toStringContainsSubPageAndCapabilityStates() {
                PowerDataSubPageFEAdvancedCapabilities2 subPage = new PowerDataSubPageFEAdvancedCapabilities2(
                                PowerDataSubPageFEAdvancedCapabilities2.createBytes((byte) 0b11111110,
                                                (byte) 0b11111110));

                String result = subPage.toString();
                assertTrue(result.contains("subPage 0xFE"));
                assertTrue(result.contains("4Hz (supported true enabled true)"));
                assertTrue(result.contains("8Hz (supported false enabled false)"));
                assertTrue(result.contains("PowerPhase (supported false enabled false)"));
                assertTrue(result.contains("PCO (supported false enabled false)"));
                assertTrue(result.contains("RiderPosition (supported false enabled false)"));
                assertTrue(result.contains("TorqueBarycenter (supported false enabled false)"));
        }
}
