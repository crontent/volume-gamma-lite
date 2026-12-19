package mod.crontent.datagen.providers;

import mod.crontent.GammaItemTags;
import mod.crontent.GammaRecordItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class GammaTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public GammaTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {


        valueLookupBuilder(ItemTags.CREEPER_DROP_MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_FLY)
                .add(GammaRecordItems.MUSIC_DISC_BLUUPY);

        valueLookupBuilder(GammaItemTags.PILLAGER_DROP_MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_HARVEST);

        valueLookupBuilder(GammaItemTags.ZOMBIE_VILLAGER_DROP_MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_LOOFAH);

        valueLookupBuilder(GammaItemTags.LOOT_CHEST_MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_WUOP)
                .add(GammaRecordItems.MUSIC_DISC_FLY)
                .add(GammaRecordItems.MUSIC_DISC_BLUUPY);

        valueLookupBuilder(GammaItemTags.VILLAGE_CHEST_MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_MELANC)
                .add(GammaRecordItems.MUSIC_DISC_LOOFAH)
                .add(GammaRecordItems.MUSIC_DISC_KENA);


        valueLookupBuilder(GammaItemTags.RARE_VILLAGE_CHEST_MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_HARVEST);



        valueLookupBuilder(ConventionalItemTags.MUSIC_DISCS)
                .add(GammaRecordItems.MUSIC_DISC_WUOP)
                .add(GammaRecordItems.MUSIC_DISC_FLY)
                .add(GammaRecordItems.MUSIC_DISC_HARVEST)
                .add(GammaRecordItems.MUSIC_DISC_MELANC)
                .add(GammaRecordItems.MUSIC_DISC_LOOFAH)
                .add(GammaRecordItems.MUSIC_DISC_KENA)
                .add(GammaRecordItems.MUSIC_DISC_BLUUPY);
    }

}