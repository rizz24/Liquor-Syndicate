package rizuu.liquor_syndicate.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import rizuu.liquor_syndicate.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.sampleBlock)
                .add(ModBlocks.rawSampleBlock);

//        valueLookupBuilder(BlockTags.SIGNS).add(ModBlocks.inviSign);

        valueLookupBuilder(BlockTags.FENCES).add(ModBlocks.sampleBlock_Fence);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.sampleBlock_FenceGate);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.sampleBlock_Wall);
    }
}
