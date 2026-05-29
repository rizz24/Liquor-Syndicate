package rizuu.liquor_syndicate.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.LiquorSyndicate;

public class ModItems {

    public static final Item sampleItem = registerItem("sample_item", new Item.Settings());
    public static final Item rawSampleItem = registerItem("raw_sample_item", new Item.Settings());
    public static final Item copperCoin = registerItem("copper_coin", new Item.Settings());
//    public static final Item ironCoin = registerItem("iron_coin", new Item(new Item.Settings()));
//    public static final Item goldCoin = registerItem("gold_coin", new Item(new Item.Settings()));
//    public static final Item diamondCoin = registerItem("diamond_coin", new Item(new Item.Settings()));
//    public static final Item lsmcCoin = registerItem("lsmc_coin", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item.Settings settings) {
        Identifier id = Identifier.of("liquor_syndicate", name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, key, new Item(settings.registryKey(key)));
    }

    public static void registerModItems() {

        LiquorSyndicate.LOGGER.info("Registering ModItems for " + LiquorSyndicate.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ModItems.copperCoin);
            entries.add(ModItems.sampleItem);
            entries.add(ModItems.rawSampleItem);
        });

    }

}
