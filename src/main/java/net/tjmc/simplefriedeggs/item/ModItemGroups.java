package net.tjmc.simplefriedeggs.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.tjmc.simplefriedeggs.SimpleFriedEggs;

public class ModItemGroups {

    public static final ItemGroup SIMPLE_FRIED_EGGS = Registry.register(Registries.ITEM_GROUP, new Identifier(SimpleFriedEggs.MOD_ID, "simple_fried_eggs"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.simple_fried_eggs"))
                    .icon(() -> new ItemStack(ModItems.FRIED_EGG)).entries((displayContext, entries) -> {
                        entries.add(ModItems.FRIED_EGG);
                    }).build());

    public static void registerItemGroups() {
        SimpleFriedEggs.LOGGER.info("Regietering Item Groups for" + SimpleFriedEggs.MOD_ID);
    }
}
