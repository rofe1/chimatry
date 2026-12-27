package net.rofe.chimatry.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.rofe.chimatry.ChimaTry;

public class ModItemGroups {
    public static final ItemGroup CHIMA_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ChimaTry.MOD_ID,"chima_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.CHI_ORB))
                    .displayName(Text.translatable("itemgroup.chimatry.chima_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.CHI_ORB);
                    }).build());

    public static void registerITemGroups(){
        ChimaTry.LOGGER.info("Registering Item Groups for " + ChimaTry.MOD_ID);
    }
}
