package net.tjmc.simplefriedeggs.item;

import net.minecraft.item.FoodComponent;

public class ModFoodComponents {

    public static final FoodComponent FRIED_EGG = new FoodComponent.Builder()
            .hunger(5)
            .saturationModifier(0.5f)
            .build();
}
