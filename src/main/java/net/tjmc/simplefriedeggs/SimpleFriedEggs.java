package net.tjmc.simplefriedeggs;

import net.fabricmc.api.ModInitializer;

import net.tjmc.simplefriedeggs.item.ModItemGroups;
import net.tjmc.simplefriedeggs.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimpleFriedEggs implements ModInitializer {
	public static final String MOD_ID = "simple-fried-eggs";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
	}
}