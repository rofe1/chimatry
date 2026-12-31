package net.rofe.chimatry.item;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.rofe.chimatry.ChimaTry;
import net.rofe.chimatry.util.ModTags;

import java.util.EnumMap;
import java.util.function.Supplier;

public class ModArmorMaterials {

    public static final RegistryEntry<ArmorMaterial> CHIMA_GOLD_ARMOR_MATERIAL = registerArmorMaterial("gold_ingot",
            () -> new ArmorMaterial(
                    500,
                    Util.make(new EnumMap<>(EquipmentType.class), map ->{
                        map.put(EquipmentType.BOOTS, 3);
                        map.put(EquipmentType.LEGGINGS, 6);
                        map.put(EquipmentType.CHESTPLATE, 8);
                        map.put(EquipmentType.HELMET, 3);
                        map.put(EquipmentType.BODY, 4);
                    }),

                    20,
                            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
                    2,0,
                    ItemTags.REPAIRS_GOLD_ARMOR,
                    RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "gold_ingot"))
            ));

    public static final RegistryEntry<ArmorMaterial> CHIMA_CHI_ARMOR_MATERIAL = registerArmorMaterial("chi_orb",
            () -> new ArmorMaterial(
                    500,
                    Util.make(new EnumMap<>(EquipmentType.class), map ->{
                        map.put(EquipmentType.BOOTS, 3);
                        map.put(EquipmentType.LEGGINGS, 6);
                        map.put(EquipmentType.CHESTPLATE, 8);
                        map.put(EquipmentType.HELMET, 3);
                        map.put(EquipmentType.BODY, 4);
                    }),

                    20,
                    SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
                    3,0.1F,
                    ModTags.Items.CHI_ORB_REPAIR,
                    RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "chi_orb"))
            ));


    public static RegistryEntry<ArmorMaterial> registerArmorMaterial(String name, Supplier<ArmorMaterial> material) {
        return RegistryEntry.of(material.get());
    }
}
