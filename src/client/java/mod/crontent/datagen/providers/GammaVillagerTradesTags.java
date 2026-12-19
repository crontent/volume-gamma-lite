package mod.crontent.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.concurrent.CompletableFuture;

public class GammaVillagerTradesTags extends FabricTagsProvider<VillagerTrade> {
    public GammaVillagerTradesTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(VillagerTradeTags.CARTOGRAPHER_LEVEL_2)
                .add(GammaVillagerTrades.CARTOGRAPHER_MUSIC_DISC_MELANC);

        builder(VillagerTradeTags.CLERIC_LEVEL_2)
                .add(GammaVillagerTrades.CLERIC_MUSIC_DISC_KENA);

        builder(VillagerTradeTags.WANDERING_TRADER_UNCOMMON)
                .add(GammaVillagerTrades.WANDERING_TRADER_MUSIC_DISC_KENA);

        builder(VillagerTradeTags.WANDERING_TRADER_UNCOMMON)
                .add(GammaVillagerTrades.WANDERING_TRADER_MUSIC_DISC_MELANC);

    }
}