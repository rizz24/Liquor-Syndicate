package rizuu.liquor_syndicate.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import rizuu.liquor_syndicate.LiquorSyndicate;
import rizuu.liquor_syndicate.item.custom.ChiselItem;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {

    public static final Item sampleItem = registerItem("sample_item", Item::new);
    public static final Item rawSampleItem = registerItem("raw_sample_item", Item::new);
    public static final Item copperCoin = registerItem("copper_coin", Item::new);
//    public static final Item ironCoin = registerItem("iron_coin", new Item.Settings());
//    public static final Item goldCoin = registerItem("gold_coin", new Item.Settings());
//    public static final Item diamondCoin = registerItem("diamond_coin", new Item.Settings());
//    public static final Item lsmcCoin = registerItem("lsmc_coin", new Item.Settings());

    public static final Item CHISEL = registerItem("chisel", setting -> new ChiselItem(setting.maxDamage(32)));

    public static final Item CAULIFLOWER = registerItem("cauliflower", setting -> new Item(setting
            .food(ModFoodComponents.CAULIFLOWER, ModFoodComponents.CAULIFLOWER_EFFECT)) {

        @Override
        public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
            textConsumer.accept(Text.translatable("tooltip.liquor_syndicate.cauliflower.tooltip"));
            super.appendTooltip(stack, context, displayComponent, textConsumer, type);
        }

    });

    public static final Item StarlightAshes = registerItem("starlight_ashes", Item::new);

    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(LiquorSyndicate.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM,
                                Identifier.of(LiquorSyndicate.MOD_ID, name)))));
        }


    public static void registerModItems() {

        LiquorSyndicate.LOGGER.info("Registering ModItems for " + LiquorSyndicate.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ModItems.copperCoin);

            entries.add(ModItems.sampleItem);
            entries.add(ModItems.rawSampleItem);

            entries.add(ModItems.CHISEL);

            entries.add(ModItems.CAULIFLOWER);

            entries.add(ModItems.StarlightAshes);
        });

    }

}
