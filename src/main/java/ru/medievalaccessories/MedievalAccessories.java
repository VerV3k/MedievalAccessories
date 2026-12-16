package ru.medievalaccessories;
import net.minecraftforge.fml.common.Mod;

@Mod(MedievalAccessories.MOD_ID)
public class MedievalAccessories {
    public static final String MOD_ID = "medievalaccessories";
    public MedievalAccessories() {
        AccessoryNetwork.register();
    }
}
