package rizuu.liquor_syndicate;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;
import rizuu.liquor_syndicate.block.ModBlocks;

public class LiquorSyndicateClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.putBlock(ModBlocks.sampleBlock_Door, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.sampleBlock_Trapdoor, BlockRenderLayer.CUTOUT);
    }
}
