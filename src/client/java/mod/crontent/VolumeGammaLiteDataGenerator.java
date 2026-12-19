package mod.crontent;

import mod.crontent.datagen.providers.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class VolumeGammaLiteDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.VILLAGER_TRADE, GammaVillagerTrades::bootstrap);
	}

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(GammaJukeboxSongProvider::new);
		pack.addProvider(GammaModelProvider::new);
		pack.addProvider(GammaTagProvider::new);
		pack.addProvider(GammaVillagerTrades::new);
		pack.addProvider(GammaVillagerTradesTags::new);
	}
}
