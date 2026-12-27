package net.rofe.chimatry;

import net.fabricmc.api.ModInitializer;
import net.rofe.chimatry.item.ModItemGroups;
import net.rofe.chimatry.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChimaTry implements ModInitializer {
	public static final String MOD_ID = "chimatry";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerITemGroups();
		ModItems.registerModItems();
	}

}
