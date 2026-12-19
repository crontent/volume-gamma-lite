package mod.crontent.datagen.providers;

import mod.crontent.GammaItemTags;
import mod.crontent.GammaRecordItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class GammaTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public GammaTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }


    private static ResourceKey<Item> keyOf(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
    }
    @Override
    protected void addTags(HolderLookup.Provider provider) {

        builder(ItemTags.CREEPER_DROP_MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_FLY))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_BLUUPY));

        builder(GammaItemTags.PILLAGER_DROP_MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_HARVEST));

        builder(GammaItemTags.ZOMBIE_VILLAGER_DROP_MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_LOOFAH));

        builder(GammaItemTags.LOOT_CHEST_MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_WUOP))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_FLY))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_BLUUPY));

        builder(GammaItemTags.VILLAGE_CHEST_MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_MELANC))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_LOOFAH))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_KENA));


        builder(GammaItemTags.RARE_VILLAGE_CHEST_MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_HARVEST));



        builder(ConventionalItemTags.MUSIC_DISCS)
                .add(keyOf(GammaRecordItems.MUSIC_DISC_WUOP))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_FLY))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_HARVEST))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_MELANC))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_LOOFAH))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_KENA))
                .add(keyOf(GammaRecordItems.MUSIC_DISC_BLUUPY));
    }

}