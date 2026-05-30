package rizuu.liquor_syndicate;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rizuu.liquor_syndicate.block.ModBlocks;
import rizuu.liquor_syndicate.item.ModItems;
import rizuu.liquor_syndicate.itemGroups.ModItemGroups;

public class LiquorSyndicate implements ModInitializer {
	public static final String MOD_ID = "liquor_syndicate";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	//sample

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModItemGroups.registerItemGroups();

		FuelRegistryEvents.BUILD.register((builder, context) -> {
			builder.add(ModItems.StarlightAshes, 600);
		});

		LOGGER.info("Liquor Syndicate has been initialized");
	}
}