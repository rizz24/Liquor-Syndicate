package rizuu.liquor_syndicate.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
import net.minecraft.client.data.*;
import net.minecraft.client.render.model.json.ModelVariant;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.block.ModBlocks;
import rizuu.liquor_syndicate.block.custom.LampBlock;
import rizuu.liquor_syndicate.item.ModItems;
import net.minecraft.util.collection.WeightedPool;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        BlockStateModelGenerator.BlockTexturePool sampleBlockPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.sampleBlock);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.rawSampleBlock);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MAGIC_BLOCK);

        sampleBlockPool.stairs(ModBlocks.sampleBlock_Stair);
        sampleBlockPool.slab(ModBlocks.sampleBlock_Slab);

        sampleBlockPool.button(ModBlocks.sampleBlock_Button);
        sampleBlockPool.pressurePlate(ModBlocks.sampleBlock_PressurePlate);

        sampleBlockPool.fence(ModBlocks.sampleBlock_Fence);
        sampleBlockPool.fenceGate(ModBlocks.sampleBlock_FenceGate);
        sampleBlockPool.wall(ModBlocks.sampleBlock_Wall);

        blockStateModelGenerator.registerDoor(ModBlocks.sampleBlock_Door);
        blockStateModelGenerator.registerTrapdoor(ModBlocks.sampleBlock_Trapdoor);

        Identifier lampOffIdentifier = TexturedModel.CUBE_ALL.upload(ModBlocks.sampleLamp, blockStateModelGenerator.modelCollector);
        Identifier lampOnIdentifier = blockStateModelGenerator.createSubModel(ModBlocks.sampleLamp, "_on", Models.CUBE_ALL, TextureMap::all);
        blockStateModelGenerator.blockStateCollector.accept(VariantsBlockModelDefinitionCreator.of(ModBlocks.sampleLamp)
                .with(BlockStateModelGenerator.createBooleanModelMap(LampBlock.CLICKED,
                        new WeightedVariant(WeightedPool.<ModelVariant>builder().add(new ModelVariant(lampOnIdentifier)).build()),
                        new WeightedVariant(WeightedPool.<ModelVariant>builder().add(new ModelVariant(lampOffIdentifier)).build()))));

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
