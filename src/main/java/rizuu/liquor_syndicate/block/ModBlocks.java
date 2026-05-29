package rizuu.liquor_syndicate.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.LiquorSyndicate;

public class ModBlocks {

    public static final Block sampleBlock = registerBlock("sample_block", new Block(AbstractBlock.Settings
            .create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(LiquorSyndicate.MOD_ID, "sample_block")))
            .strength(4f).requiresTool().sounds(BlockSoundGroup.AMETHYST_BLOCK)));

    public static final Block rawSampleBlock = registerBlock("raw_sample_block", new Block(AbstractBlock.Settings
            .create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(LiquorSyndicate.MOD_ID, "raw_sample_block")))
            .strength(4f).requiresTool()));

    private static Block registerBlock(String name, Block block) {
        registerBlocksItem(name, block);
            return Registry.register(Registries.BLOCK, Identifier.of(LiquorSyndicate.MOD_ID, name), block);
    }

    private static void registerBlocksItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(LiquorSyndicate.MOD_ID, name),
            new BlockItem(block, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM,
                    Identifier.of(LiquorSyndicate.MOD_ID, name))).useBlockPrefixedTranslationKey()));
    }

    public static void registerModBlocks() {

        LiquorSyndicate.LOGGER.info("Registering ModBlocks for " + LiquorSyndicate.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.sampleBlock);
            entries.add(ModBlocks.rawSampleBlock);
        });

    }
}
