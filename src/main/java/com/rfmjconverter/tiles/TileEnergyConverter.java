package com.rfmjconverter.tiles;

import buildcraft.api.mj.IMjConnector;
import buildcraft.api.mj.IMjReceiver;
import buildcraft.api.mj.IMjPassiveProvider;
import buildcraft.api.mj.MjAPI;
import buildcraft.api.mj.IMjRedstoneReceiver;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraftforge.common.capabilities.Capability;

public class TileEnergyConverter extends TileEntity implements ITickable, IEnergyReceiver {
    
    private static final int MAX_RF_STORAGE = 100000;
    private static final int RF_TO_MJ_RATIO = 10; // 10 RF = 1 MJ
    private static final int MAX_RF_INPUT = 10000;
    private static final long MJ_MICRO_PER_MJ = 1000000L; // 1 MJ = 1,000,000 microjoules
    private static final int CACHE_REFRESH_INTERVAL = 20; // Atualizar cache a cada 20 ticks (1 segundo)
    
    private int energyStored = 0;
    private int ticksSinceLastTransfer = 0;
    private long totalMjSent = 0;
    private final MjBatteryWrapper mjPassiveProvider = new MjBatteryWrapper();
    
    // Cache de eficiência
    private boolean hasConsumers = false;
    private int cacheTickCounter = 0;

    @Override
    public void update() {
        if (world.isRemote) {
            return;
        }
        
        // Atualizar cache de consumidores periodicamente
        cacheTickCounter++;
        if (cacheTickCounter >= CACHE_REFRESH_INTERVAL) {
            cacheTickCounter = 0;
            updateConsumerCache();
        }
        
        // Só tentar enviar se tiver energia E consumidores disponíveis
        if (energyStored > 0 && hasConsumers) {
            ticksSinceLastTransfer++;
            
            // Tentar enviar para receptores ativos (push model)
            for (EnumFacing facing : EnumFacing.VALUES) {
                if (energyStored <= 0) break;
                
                TileEntity te = world.getTileEntity(pos.offset(facing));
                if (te != null) {
                    boolean sent = false;
                    
                    // Tentar IMjReceiver
                    if (te.hasCapability(MjAPI.CAP_RECEIVER, facing.getOpposite())) {
                        IMjReceiver receiver = te.getCapability(MjAPI.CAP_RECEIVER, facing.getOpposite());
                        if (receiver != null && receiver.canReceive()) {
                            long rfAvailable = energyStored;
                            long microJoulesToSend = (rfAvailable * MJ_MICRO_PER_MJ) / RF_TO_MJ_RATIO;
                            microJoulesToSend = Math.min(microJoulesToSend, 100 * MJ_MICRO_PER_MJ); // Max 100 MJ/tick
                            
                            if (microJoulesToSend > 0) {
                                long leftOver = receiver.receivePower(microJoulesToSend, false);
                                long sentMj = microJoulesToSend - leftOver;
                                
                                if (sentMj > 0) {
                                    long rfUsed = (sentMj * RF_TO_MJ_RATIO) / MJ_MICRO_PER_MJ;
                                    energyStored -= (int) Math.min(rfUsed, energyStored);
                                    totalMjSent += sentMj;
                                    ticksSinceLastTransfer = 0;
                                    markDirty();
                                    sent = true;
                                }
                            }
                        }
                    }
                    
                    // Tentar IMjRedstoneReceiver
                    if (!sent && te.hasCapability(MjAPI.CAP_REDSTONE_RECEIVER, facing.getOpposite())) {
                        IMjRedstoneReceiver redstoneReceiver = te.getCapability(MjAPI.CAP_REDSTONE_RECEIVER, facing.getOpposite());
                        if (redstoneReceiver != null && redstoneReceiver.canReceive()) {
                            long rfAvailable = energyStored;
                            long microJoulesToSend = (rfAvailable * MJ_MICRO_PER_MJ) / RF_TO_MJ_RATIO;
                            microJoulesToSend = Math.min(microJoulesToSend, 100 * MJ_MICRO_PER_MJ);
                            
                            if (microJoulesToSend > 0) {
                                long leftOver = redstoneReceiver.receivePower(microJoulesToSend, false);
                                long sentMj = microJoulesToSend - leftOver;
                                
                                if (sentMj > 0) {
                                    long rfUsed = (sentMj * RF_TO_MJ_RATIO) / MJ_MICRO_PER_MJ;
                                    energyStored -= (int) Math.min(rfUsed, energyStored);
                                    totalMjSent += sentMj;
                                    ticksSinceLastTransfer = 0;
                                    markDirty();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // RF Reception (IEnergyReceiver)
    @Override
    public int receiveEnergy(EnumFacing from, int maxReceive, boolean simulate) {
        // Bloquear entrada se estiver cheio
        if (energyStored >= MAX_RF_STORAGE) {
            return 0;
        }
        
        int energyReceived = Math.min(MAX_RF_STORAGE - energyStored, Math.min(maxReceive, MAX_RF_INPUT));
        if (!simulate && energyReceived > 0) {
            energyStored += energyReceived;
            markDirty();
        }
        return energyReceived;
    }

    @Override
    public int getEnergyStored(EnumFacing from) {
        return energyStored;
    }

    @Override
    public int getMaxEnergyStored(EnumFacing from) {
        return MAX_RF_STORAGE;
    }

    @Override
    public boolean canConnectEnergy(EnumFacing from) {
        return true;
    }

    // Public getters
    public int getEnergyStored() {
        return energyStored;
    }

    public int getMaxEnergyStored() {
        return MAX_RF_STORAGE;
    }
    
    public long getTotalMjSent() {
        return totalMjSent;
    }
    
    // Atualizar cache de consumidores adjacentes
    private void updateConsumerCache() {
        hasConsumers = false;
        
        for (EnumFacing facing : EnumFacing.VALUES) {
            TileEntity te = world.getTileEntity(pos.offset(facing));
            if (te != null) {
                // Verificar se há um receptor MJ ativo
                if (te.hasCapability(MjAPI.CAP_RECEIVER, facing.getOpposite())) {
                    IMjReceiver receiver = te.getCapability(MjAPI.CAP_RECEIVER, facing.getOpposite());
                    if (receiver != null && receiver.canConnect(mjPassiveProvider)) {
                        hasConsumers = true;
                        return;
                    }
                }
                
                // Verificar se há um receptor redstone MJ
                if (te.hasCapability(MjAPI.CAP_REDSTONE_RECEIVER, facing.getOpposite())) {
                    IMjRedstoneReceiver receiver = te.getCapability(MjAPI.CAP_REDSTONE_RECEIVER, facing.getOpposite());
                    if (receiver != null && receiver.canConnect(mjPassiveProvider)) {
                        hasConsumers = true;
                        return;
                    }
                }
                
                // Verificar se há um connector (para pipes)
                if (te.hasCapability(MjAPI.CAP_CONNECTOR, facing.getOpposite())) {
                    IMjConnector connector = te.getCapability(MjAPI.CAP_CONNECTOR, facing.getOpposite());
                    if (connector != null && connector.canConnect(mjPassiveProvider)) {
                        hasConsumers = true;
                        return;
                    }
                }
            }
        }
    }

    // NBT Persistence
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setInteger("Energy", energyStored);
        compound.setLong("TotalMjSent", totalMjSent);
        compound.setBoolean("HasConsumers", hasConsumers);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        energyStored = compound.getInteger("Energy");
        totalMjSent = compound.getLong("TotalMjSent");
        hasConsumers = compound.getBoolean("HasConsumers");
        // Forçar atualização do cache no próximo tick
        cacheTickCounter = CACHE_REFRESH_INTERVAL;
    }

    // Forge Capabilities
    @Override
    public boolean hasCapability(Capability<?> capability, EnumFacing facing) {
        if (capability == MjAPI.CAP_CONNECTOR || capability == MjAPI.CAP_PASSIVE_PROVIDER) {
            return true;
        }
        return super.hasCapability(capability, facing);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getCapability(Capability<T> capability, EnumFacing facing) {
        if (capability == MjAPI.CAP_CONNECTOR || capability == MjAPI.CAP_PASSIVE_PROVIDER) {
            return (T) mjPassiveProvider;
        }
        return super.getCapability(capability, facing);
    }
    
    // MJ Passive Provider - Permite que pipes extraiam energia (pull model)
    private class MjBatteryWrapper implements IMjConnector, IMjPassiveProvider {
        
        @Override
        public boolean canConnect(IMjConnector other) {
            return true;
        }
        
        @Override
        public long extractPower(long microJoules, boolean simulate) {
            // Bloquear extração se não houver energia
            if (energyStored <= 0 || microJoules <= 0) {
                return 0;
            }
            
            // Converter de microjoules para RF
            long mjRequested = microJoules / MJ_MICRO_PER_MJ; // Converter µMJ para MJ
            long rfNeeded = mjRequested * RF_TO_MJ_RATIO; // MJ para RF
            long rfAvailable = energyStored;
            long rfToExtract = Math.min(rfNeeded, rfAvailable);
            
            if (rfToExtract > 0) {
                if (!simulate) {
                    energyStored -= (int) rfToExtract;
                    long mjExtracted = rfToExtract / RF_TO_MJ_RATIO; // RF para MJ
                    totalMjSent += mjExtracted * MJ_MICRO_PER_MJ; // MJ para µMJ
                    ticksSinceLastTransfer = 0;
                    markDirty();
                }
                
                // Retornar microjoules extraídos
                return (rfToExtract / RF_TO_MJ_RATIO) * MJ_MICRO_PER_MJ; // RF -> MJ -> µMJ
            }
            
            return 0;
        }
        
        @Override
        public boolean canExtract() {
            return energyStored > 0;
        }
    }
}
