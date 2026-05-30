package rizuu.liquor_syndicate.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;
import rizuu.liquor_syndicate.block.ModBlocks;
import rizuu.liquor_syndicate.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        BlockStateModelGenerator.BlockTexturePool sampleBlockPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.sampleBlock);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.rawSampleBlock);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MAGIC_BLOCK);

//        blockStateModelGenerator.register
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.copperCoin, Models.GENERATED);
        itemModelGenerator.register(ModItems.sampleItem, Models.GENERATED);
        itemModelGenerator.register(ModItems.rawSampleItem, Models.GENERATED);

        itemModelGenerator.register(ModItems.CHISEL, Models.GENERATED);
        itemModelGenerator.register(ModItems.CAULIFLOWER, Models.GENERATED);
        itemModelGenerator.register(ModItems.StarlightAshes, Models.GENERATED);
    }
}
