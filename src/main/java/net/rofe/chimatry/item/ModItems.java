package net.rofe.chimatry.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.rofe.chimatry.item.custom.ChiOrbItem;
import net.rofe.chimatry.ChimaTry;

import java.util.function.Function;

public class ModItems {

    public static final Item CHI_ORB = registerItem("chi_orb",
            settings -> new ChiOrbItem(settings.maxCount(2).useCooldown(180))
    );

    public static final Item CHIMA_GOLD_HELMET = registerItem("chima_gold_helmet",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_GOLD_ARMOR_MATERIAL.value(), EquipmentType.HELMET)
                    .maxDamage(EquipmentType.HELMET.getMaxDamage(15))));
    public static final Item CHIMA_GOLD_CHESTPLATE = registerItem("chima_gold_chestplate",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_GOLD_ARMOR_MATERIAL.value(), EquipmentType.CHESTPLATE)
                    .maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(15))));
    public static final Item CHIMA_GOLD_LEGGINGS = registerItem("chima_gold_leggings",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_GOLD_ARMOR_MATERIAL.value(), EquipmentType.LEGGINGS)
                    .maxDamage(EquipmentType.LEGGINGS.getMaxDamage(15))));
    public static final Item CHIMA_GOLD_BOOTS = registerItem("chima_gold_boots",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_GOLD_ARMOR_MATERIAL.value(), EquipmentType.BOOTS)
                    .maxDamage(EquipmentType.BOOTS.getMaxDamage(15))));

    public static final Item CHIMA_CHI_HELMET = registerItem("chima_chi_helmet",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_CHI_ARMOR_MATERIAL.value(), EquipmentType.HELMET)
                    .maxDamage(EquipmentType.HELMET.getMaxDamage(15))));
    public static final Item CHIMA_CHI_CHESTPLATE = registerItem("chima_chi_chestplate",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_CHI_ARMOR_MATERIAL.value(), EquipmentType.CHESTPLATE)
                    .maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(15))));
    public static final Item CHIMA_CHI_LEGGINGS = registerItem("chima_chi_leggings",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_CHI_ARMOR_MATERIAL.value(), EquipmentType.LEGGINGS)
                    .maxDamage(EquipmentType.LEGGINGS.getMaxDamage(15))));
    public static final Item CHIMA_CHI_BOOTS = registerItem("chima_chi_boots",
            settings -> new Item(settings.armor(ModArmorMaterials.CHIMA_CHI_ARMOR_MATERIAL.value(), EquipmentType.BOOTS)
                    .maxDamage(EquipmentType.BOOTS.getMaxDamage(15))));
    private static Item registerItem(String name, Function<Item.Settings, Item> factory) {
        Identifier id = Identifier.of(ChimaTry.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item item = factory.apply(new Item.Settings().registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }


    public static void registerModItems(){
        ChimaTry.LOGGER.info("Registering Mod Items for " + ChimaTry.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {

        });
    }
}
