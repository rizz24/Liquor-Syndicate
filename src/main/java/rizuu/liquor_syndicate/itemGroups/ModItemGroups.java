package rizuu.liquor_syndicate.itemGroups;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.LiquorSyndicate;
import rizuu.liquor_syndicate.block.ModBlocks;
import rizuu.liquor_syndicate.item.ModItems;

public class ModItemGroups {

    public static final ItemGroup LSMC = Registry.register(Registries.ITEM_GROUP, Identifier.of(LiquorSyndicate.MOD_ID, "lsmc"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.copperCoin))
                    .displayName(Text.translatable("itemgroup.lsmc.moditemgroups"))
                    .entries(((displayContext, entries) -> {

                        entries.add((ModItems.copperCoin));

                        entries.add((ModBlocks.sampleBlock));
                        entries.add((ModBlocks.rawSampleBlock));
                        entries.add((ModItems.sampleItem));
                        entries.add((ModItems.rawSampleItem));

                        entries.add((ModItems.CHISEL));

                        entries.add((ModBlocks.MAGIC_BLOCK));

                        entries.add((ModItems.CAULIFLOWER));

                        entries.add((ModItems.StarlightAshes));

                        entries.add((ModBlocks.sampleBlock_Stair));
                        entries.add((ModBlocks.sampleBlock_Slab));

                        entries.add((ModBlocks.sampleBlock_Button));
                        entries.add((ModBlocks.sampleBlock_PressurePlate));

                        entries.add((ModBlocks.sampleBlock_Fence));
                        entries.add((ModBlocks.sampleBlock_FenceGate));
                        entries.add((ModBlocks.sampleBlock_Wall));

                        entries.add((ModBlocks.sampleBlock_Door));
                        entries.add((ModBlocks.sampleBlock_Trapdoor));

                        entries.add((ModBlocks.sampleLamp));

//                        entries.add((ModBlocks.inviSign));

                    })).build());

    public static void registerItemGroups() {

        LiquorSyndicate.LOGGER.info("Registering ModItemGroups for " + LiquorSyndicate.MOD_ID);

    }

}
