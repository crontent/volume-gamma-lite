package mod.crontent.datagen.providers;

import mod.crontent.GammaRecordItems;
import mod.crontent.VolumeGammaLite;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class GammaVillagerTrades extends FabricDynamicRegistryProvider {
    public GammaVillagerTrades(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(Registries.VILLAGER_TRADE));
    }

    @Override
    public String getName() {
        return "VillagerTrades";
    }

    public static ResourceKey<VillagerTrade> create(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(VolumeGammaLite.MOD_ID, name));
    }

    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        context.register(CLERIC_MUSIC_DISC_KENA, simpleTrade(
                12, new ItemStackTemplate(GammaRecordItems.MUSIC_DISC_KENA, 1), 1, 25, 0.2f
        ));
        context.register(CARTOGRAPHER_MUSIC_DISC_MELANC, simpleTrade(
                8, new ItemStackTemplate(GammaRecordItems.MUSIC_DISC_MELANC, 1), 1, 25, 0.2f
        ));
        context.register(WANDERING_TRADER_MUSIC_DISC_KENA, simpleTrade(
                18, new ItemStackTemplate(GammaRecordItems.MUSIC_DISC_KENA, 1), 1, 1, 0.2f
        ));
        context.register(WANDERING_TRADER_MUSIC_DISC_MELANC, simpleTrade(
                12, new ItemStackTemplate(GammaRecordItems.MUSIC_DISC_MELANC, 1), 1, 1, 0.2f
        ));
    }

    public static final ResourceKey<VillagerTrade> CLERIC_MUSIC_DISC_KENA =
            create("cleric/2/music_disc_kena");
    public static final ResourceKey<VillagerTrade> CARTOGRAPHER_MUSIC_DISC_MELANC =
            create("cartographer/2/music_disc_melanc");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_MUSIC_DISC_KENA =
            create("wandering_trader/2/music_disc_kena");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_MUSIC_DISC_MELANC =
            create("wandering_trader/2/music_disc_melanc");

    private static VillagerTrade simpleTrade(
            int emeraldCost,
            ItemStackTemplate gives,
            int maxUses,
            int xp,
            float reputationDiscount
    ) {
        return new VillagerTrade(
                new TradeCost(Items.EMERALD, emeraldCost),
                Optional.empty(), // additional_wants
                gives,
                maxUses,
                xp,
                reputationDiscount,
                Optional.empty(), // merchant_predicate
                List.of()         // given_item_modifiers
        );
    }


}