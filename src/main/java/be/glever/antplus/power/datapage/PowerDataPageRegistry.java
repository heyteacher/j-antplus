package be.glever.antplus.power.datapage;

import be.glever.antplus.common.datapage.registry.AbstractDataPageRegistry;
import be.glever.antplus.common.datapage.registry.CommonDataPageRegistry;
import be.glever.antplus.power.datapage.cycling_dynamics.PowerDataPage14TorqueBarycenter;
import be.glever.antplus.power.datapage.cycling_dynamics.PowerDataPageE0RightForceAngle;
import be.glever.antplus.power.datapage.cycling_dynamics.PowerDataPageE1LeftForceAngle;
import be.glever.antplus.power.datapage.cycling_dynamics.PowerDataPageE2PedalPosition;
import be.glever.antplus.power.datapage.main.*;

/**
 * Registry for Power Data Page.
 */
public class PowerDataPageRegistry extends AbstractDataPageRegistry {
    /**
     * Constructs a new {@link PowerDataPageRegistry}.
     */
    public PowerDataPageRegistry() {
        super(new CommonDataPageRegistry());

        add(PowerDataPage10PowerOnly.PAGE_NR, PowerDataPage10PowerOnly::new);
        add(PowerDataPage11WheelTorque.PAGE_NR, PowerDataPage11WheelTorque::new);
        add(PowerDataPage12CrankTorque.PAGE_NR, PowerDataPage12CrankTorque::new);
        add(PowerDataPage13TorqueEffectivenessPedalSmoothness.PAGE_NR,
                PowerDataPage13TorqueEffectivenessPedalSmoothness::new);
        add(PowerDataPage20CrankTorqueFrequency.PAGE_NR, PowerDataPage20CrankTorqueFrequency::new);
        add(PowerDataPage02GetSetParameters.PAGE_NR, PowerDataPage02GetSetParameters::new);
        // Cycling Dynamics
        add(PowerDataPageE0RightForceAngle.PAGE_NR, PowerDataPageE0RightForceAngle::new);
        add(PowerDataPageE1LeftForceAngle.PAGE_NR, PowerDataPageE1LeftForceAngle::new);
        add(PowerDataPageE2PedalPosition.PAGE_NR, PowerDataPageE2PedalPosition::new);
        add(PowerDataPage14TorqueBarycenter.PAGE_NR, PowerDataPage14TorqueBarycenter::new);
    }
}
