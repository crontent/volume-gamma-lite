package mod.crontent.datagen.providers;

import mod.crontent.registries.GammaRecordItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.Optional;

public class GammaVillagerTrades {

    public static final ResourceKey<VillagerTrade> CLERIC_MUSIC_DISC_KENA =
            key("cleric/emerald_music_disc_kena");
    public static final ResourceKey<VillagerTrade> CARTOGRAPHER_MUSIC_DISC_MELANC =
            key("cartographer/emerald_music_disc_melanc");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_MUSIC_DISC_KENA =
            key("wandering_trader/emerald_music_disc_kena");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_MUSIC_DISC_MELANC =
            key("wandering_trader/emerald_music_disc_melanc");

    private static ResourceKey<VillagerTrade> key(String path) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath("crontent", path));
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