package rizuu.liquor_syndicate.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import rizuu.liquor_syndicate.block.ModBlocks;
import rizuu.liquor_syndicate.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.sampleBlock);
        addDrop(ModBlocks.rawSampleBlock);

        addDrop(ModBlocks.sampleBlock_Stair);
        addDrop(ModBlocks.sampleBlock_Slab, slabDrops(ModBlocks.sampleBlock_Slab));

        addDrop(ModBlocks.sampleBlock_Button);
        addDrop(ModBlocks.sampleBlock_PressurePlate);

        addDrop(ModBlocks.sampleBlock_Fence);
        addDrop(ModBlocks.sampleBlock_FenceGate);
        addDrop(ModBlocks.sampleBlock_Wall);

        addDrop(ModBlocks.sampleBlock_Door, doorDrops(ModBlocks.sampleBlock_Door));
        addDrop(ModBlocks.sampleBlock_Trapdoor);



//        addDrop(ModBlocks.inviSign);
//
////        for deepslate ores vvvv
////        addDrop(ModBlocks.PINK_GARNET_DEEPSLATE_ORE, multipleOreDrops(ModBlocks.PINK_GARNET_DEEPSLATE_ORE, ModItems.RAW_PINK_GARNET, 3, 7));
//    }
//
//    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
//        RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
//        return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
//                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
//                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }
}
