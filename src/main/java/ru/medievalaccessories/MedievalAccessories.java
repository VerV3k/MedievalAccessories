
package ru.medievalaccessories;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.ModLoadingContext;
import ru.medievalaccessories.client.AccessoryClientConfig;

@Mod(MedievalAccessories.MOD_ID)
public class MedievalAccessories {

    public static final String MOD_ID = "medievalaccessories";

    public MedievalAccessories() {
        ModLoadingContext.get().registerConfig(
            ModConfig.Type.CLIENT,
            AccessoryClientConfig.SPEC
        );

        AccessoryNetwork.register();
    }
}