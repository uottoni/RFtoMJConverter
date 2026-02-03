package buildcraft.api.mj;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;

public class MjAPI {
    @CapabilityInject(IMjConnector.class)
    public static Capability<IMjConnector> CAP_CONNECTOR;
    
    @CapabilityInject(IMjReceiver.class)
    public static Capability<IMjReceiver> CAP_RECEIVER;
    
    @CapabilityInject(IMjRedstoneReceiver.class)
    public static Capability<IMjRedstoneReceiver> CAP_REDSTONE_RECEIVER;
    
    @CapabilityInject(IMjPassiveProvider.class)
    public static Capability<IMjPassiveProvider> CAP_PASSIVE_PROVIDER;
    
    // Constantes para BuildCraft 8
    public static final long ONE_MINECRAFT_JOULE = 1000000L; // 1 MJ = 1,000,000 microjoules
}
