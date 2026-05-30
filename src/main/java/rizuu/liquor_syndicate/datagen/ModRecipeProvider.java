package rizuu.liquor_syndicate.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.ItemConvertible;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.LiquorSyndicate;
import rizuu.liquor_syndicate.block.ModBlocks;
import rizuu.liquor_syndicate.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                List<ItemConvertible> PINK_GARNET_SMELTABLES = List.of(
                        ModItems.rawSampleItem
//                        ModBlocks.sampleBlock
                );
//                        ModBlocks.PINK_GARNET_DEEPSLATE_ORE);

                offerSmelting(PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.sampleItem, 0.25f, 200, "sample_item");
                offerBlasting(PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.sampleItem, 0.25f, 100, "sample_item");

                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.sampleItem, RecipeCategory.DECORATIONS, ModBlocks.sampleBlock);

                createShaped(RecipeCategory.MISC, ModBlocks.rawSampleBlock)
                        .pattern("RRR")
                        .pattern("RRR")
                        .pattern("RRR")
                        .input('R', ModItems.rawSampleItem)
                        .criterion(hasItem(ModItems.rawSampleItem), conditionsFromItem(ModItems.rawSampleItem))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModItems.rawSampleItem, 9)
                        .input(ModBlocks.rawSampleBlock)
                        .criterion(hasItem(ModBlocks.rawSampleBlock), conditionsFromItem(ModBlocks.rawSampleBlock))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModItems.rawSampleItem, 32)
                        .input(ModBlocks.MAGIC_BLOCK)
                        .criterion(hasItem(ModBlocks.MAGIC_BLOCK), conditionsFromItem(ModBlocks.MAGIC_BLOCK))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(LiquorSyndicate.MOD_ID, "raw_pink_garnet_from_magic_block")));

//                offerSmithingTrimRecipe(ModItems.KAUPEN_SMITHING_TEMPLATE, ModTrimPatterns.KAUPEN,
//                        RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(TutorialMod.MOD_ID, "kaupen")));
            }
        };
    }

    @Override
    public String getName() {
        return "Liquor Syndicate Recipes";
    }
}
