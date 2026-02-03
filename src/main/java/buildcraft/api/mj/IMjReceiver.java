package buildcraft.api.mj;

public interface IMjReceiver extends IMjConnector {
    boolean canReceive();
    long receivePower(long microJoules, boolean simulate);
}
