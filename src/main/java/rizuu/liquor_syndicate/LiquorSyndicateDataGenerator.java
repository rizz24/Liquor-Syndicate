package rizuu.liquor_syndicate;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import rizuu.liquor_syndicate.datagen.ModBlockTagProvider;
import rizuu.liquor_syndicate.datagen.ModItemTagProvider;
import rizuu.liquor_syndicate.datagen.ModLootTableProvider;
import rizuu.liquor_syndicate.datagen.ModModelProvider;
import rizuu.liquor_syndicate.datagen.ModRecipeProvider;

public class LiquorSyndicateDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ModBlockTagProvider::new);
		pack.addProvider(ModItemTagProvider::new);
		pack.addProvider(ModLootTableProvider::new);
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
 