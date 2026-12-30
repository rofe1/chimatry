package net.rofe.chimatry.item;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.rofe.chimatry.ChimaTry;
import net.rofe.chimatry.util.ModTags;

import java.util.EnumMap;
import java.util.function.Supplier;

public class ModArmorMaterials {

    public static final RegistryEntry<ArmorMaterial> CHI_ORB_ARMOR_MATERIAL = registerArmorMaterial("chi_orb",
            () -> new ArmorMaterial(
                    500,
                    Util.make(new EnumMap<>(EquipmentType.class), map ->{
                        map.put(EquipmentType.BOOTS, 2);
                        map.put(EquipmentType.LEGGINGS, 4);
                        map.put(EquipmentType.CHESTPLATE, 6);
                        map.put(EquipmentType.HELMET, 2);
                        map.put(EquipmentType.BODY, 4);
                    }),
                    20,
                            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
                    0,0,
                    ModTags.Items.CHI_ORB_REPAIR,
                    RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "chi_orb"))
            ));


    public static RegistryEntry<ArmorMaterial> registerArmorMaterial(String name, Supplier<ArmorMaterial> material) {
        return RegistryEntry.of(material.get());
    }
}
