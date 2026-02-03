package buildcraft.api.mj;

/**
 * Interface legada para bateria MJ - BuildCraft 8 pode usar isso
 */
public interface IMjPassiveProvider {
    /**
     * Extrai energia MJ desta bateria
     * @param microJoules quantidade em microjoules
     * @param simulate se true, não extrai realmente
     * @return quantidade extraída
     */
    long extractPower(long microJoules, boolean simulate);
    
    /**
     * Verifica se pode extrair energia
     */
    boolean canExtract();
}
