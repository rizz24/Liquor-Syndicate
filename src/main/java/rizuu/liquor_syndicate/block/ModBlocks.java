package rizuu.liquor_syndicate.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.LiquorSyndicate;
import rizuu.liquor_syndicate.block.custom.LampBlock;
import rizuu.liquor_syndicate.block.custom.MagicBlock;

import java.util.function.Function;

public class ModBlocks {

    public static final Block sampleBlock = registerBlock("sample_block",
            properties -> new Block(properties.strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.AMETHYST_BLOCK)));

    public static final Block rawSampleBlock = registerBlock("raw_sample_block",
            properties -> new Block(properties.strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.AMETHYST_BLOCK)));

    public static final Block MAGIC_BLOCK = registerBlock("magic_block",
            properties -> new MagicBlock(properties.strength(1f).requiresTool().sounds(BlockSoundGroup.STONE)));
//            properties -> new MagicBlock(properties.strength(1f).requiresTool().sounds(ModSounds.MAGIC_BLOCK_SOUNDS)));

    public static final Block sampleBlock_Stair = registerBlock("stair",
            properties -> new StairsBlock(ModBlocks.sampleBlock.getDefaultState(),
                    properties.strength(2f).requiresTool()));
    public static final Block sampleBlock_Slab = registerBlock("slab",
            properties -> new SlabBlock(properties.strength(2f).requiresTool()));

    public static final Block sampleBlock_Button = registerBlock("button",
            properties -> new ButtonBlock(BlockSetType.IRON, 2,
                    properties.strength(2f).requiresTool().noCollision()));
    public static final Block sampleBlock_PressurePlate = registerBlock("pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.IRON,
                    properties.strength(2f).requiresTool()));

    public static final Block sampleBlock_Fence = registerBlock("fence",
            properties -> new FenceBlock(properties.strength(2f).requiresTool()));
    public static final Block sampleBlock_FenceGate = registerBlock("fence_gate",
            properties -> new FenceGateBlock(WoodType.ACACIA,
                    properties.strength(2f).requiresTool()));
    public static final Block sampleBlock_Wall = registerBlock("wall",
            properties -> new WallBlock(properties.strength(2f).requiresTool()));

    public static final Block sampleBlock_Door = registerBlock("door",
            properties -> new DoorBlock(BlockSetType.IRON,
                    properties.strength(2f).requiresTool().nonOpaque()));
    public static final Block sampleBlock_Trapdoor = registerBlock("trapdoor",
            properties -> new TrapdoorBlock(BlockSetType.IRON,
                    properties.strength(2f).requiresTool().nonOpaque()));

    public static final Block sampleLamp = registerBlock("lamp",
            properties -> new LampBlock(properties
                    .strength(1f).requiresTool().luminance(state -> state.get(LampBlock.CLICKED) ? 15 : 0)));

//    public static final Block inviSign = registerBlock("invisible_sign",
//            properties -> new SignBlock(WoodType.OAK,properties.strength(2f).requiresTool()));


    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> function) {
        Block toRegister = function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(LiquorSyndicate.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(Registries.BLOCK, Identifier.of(LiquorSyndicate.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(LiquorSyndicate.MOD_ID, name),
                new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(LiquorSyndicate.MOD_ID, name)))));
    }

    public static void registerModBlocks() {

        LiquorSyndicate.LOGGER.info("Registering ModBlocks for " + LiquorSyndicate.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.sampleBlock);
            entries.add(ModBlocks.rawSampleBlock);
            entries.add(ModBlocks.MAGIC_BLOCK);
//            entries.add(ModBlocks.inviSign);
        });

    }
}
