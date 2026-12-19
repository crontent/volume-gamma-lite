package mod.crontent;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.predicates.entity.EntityTypePredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public class GammaEventListeners {

    public static void initialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            HolderGetter<EntityType<?>> entityTypes = registries.lookupOrThrow(Registries.ENTITY_TYPE);

            if (source.isBuiltin()) {
                if (Identifier.withDefaultNamespace("entities/pillager").equals(key.identifier())) {
                    LootPool.Builder pool = LootPool.lootPool()
                            .add(TagEntry.expandTag(GammaItemTags.PILLAGER_DROP_MUSIC_DISCS).build())
                            .when(
                                    LootItemEntityPropertyCondition.hasProperties(
                                            LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().entityType(EntityTypePredicate.of(entityTypes, EntityTypes.WITCH))
                                    ).build()
                            );
                    tableBuilder.pool(pool.build());
                }
                if (Identifier.withDefaultNamespace( "entities/zombie_villager").equals(key.identifier())) {
                    System.out.println("Inserting to Zombei villager");
                    LootPool.Builder pool = LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(TagEntry.expandTag(GammaItemTags.ZOMBIE_VILLAGER_DROP_MUSIC_DISCS).build())
                            .when(LootItemRandomChanceCondition.randomChance(.33f).build())
                            .when(
                                    LootItemEntityPropertyCondition.hasProperties(
                                            LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().entityType(EntityTypePredicate.of(entityTypes, EntityTypes.IRON_GOLEM))
                                    ).build()
                            );
                    tableBuilder.pool(pool.build());
                }
                if (Identifier.withDefaultNamespace("chests/simple_dungeon").equals(key.identifier())) {
//                    tableBuilder.modifyPools(builder -> {
//                        LootPool pool = builder.build();
//                        for (LootPoolEntry entry : pool.entries) {
//                            System.out.println(((ItemEntryAccessor) entry).getItem().getIdAsString());
//                            System.out.println(((ItemEntryAccessor) entry).getItem().isIn(ConventionalItemTags.MUSIC_DISCS));
//                            if (entry instanceof ItemEntryAccessor itemEntry && itemEntry.getItem().isIn(ConventionalItemTags.MUSIC_DISCS)){
//                                System.out.println("We are inserting");
//                                builder.with(TagEntry.expandBuilder(GammaItemTags.ZOMBIE_VILLAGER_DROP_MUSIC_DISCS));
//                                break;
//                            }
//                        }
//                    });
                    LootPool.Builder pool = LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(TagEntry.expandTag(GammaItemTags.LOOT_CHEST_MUSIC_DISCS).build())
                            .when(LootItemRandomChanceCondition.randomChance(.02f).build());
                    tableBuilder.pool(pool.build());
                }
                
                if (key.identifier().getPath().contains("chests/village/village_")) {
                    //TODO: Does this actually work?
                    LootPool.Builder pool = LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(TagEntry.expandTag(GammaItemTags.VILLAGE_CHEST_MUSIC_DISCS).setWeight(10).build())
                            .add(TagEntry.expandTag(GammaItemTags.RARE_VILLAGE_CHEST_MUSIC_DISCS).setWeight(1).build())
                            .when(LootItemRandomChanceCondition.randomChance(.01f).build());
                    tableBuilder.pool(pool.build());
                }
            }

        });

    }
}
