package net.rofe.chimatry.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.rofe.chimatry.ChimaTry;
import net.rofe.chimatry.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.register(ModItems.CHI_ORB, Models.GENERATED);

        itemModelGenerator.registerArmor(
                ModItems.CHIMA_GOLD_HELMET,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "gold_ingot")),
                Identifier.ofVanilla("trims/items/helmet_trim"),
                false
        );
        itemModelGenerator.registerArmor(
                ModItems.CHIMA_GOLD_CHESTPLATE,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "gold_ingot")),
                Identifier.ofVanilla("trims/items/chestplate_trim"),
                false
        );
        itemModelGenerator.registerArmor(
                ModItems.CHIMA_GOLD_LEGGINGS,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "gold_ingot")),
                Identifier.ofVanilla("trims/items/leggings_trim"),
                false
        );
        itemModelGenerator.registerArmor(
                ModItems.CHIMA_GOLD_BOOTS,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "gold_ingot")),
                Identifier.ofVanilla("trims/items/boots_trim"),
                false
        );

        itemModelGenerator.registerArmor(
                ModItems.CHIMA_CHI_HELMET,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "chi_orb")),
                Identifier.ofVanilla("trims/items/helmet_trim"),
                false
        );
        itemModelGenerator.registerArmor(
                ModItems.CHIMA_CHI_CHESTPLATE,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "chi_orb")),
                Identifier.ofVanilla("trims/items/chestplate_trim"),
                false
        );
        itemModelGenerator.registerArmor(
                ModItems.CHIMA_CHI_LEGGINGS,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "chi_orb")),
                Identifier.ofVanilla("trims/items/leggings_trim"),
                false
        );
        itemModelGenerator.registerArmor(
                ModItems.CHIMA_CHI_BOOTS,
                RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ChimaTry.MOD_ID, "chi_orb")),
                Identifier.ofVanilla("trims/items/boots_trim"),
                false
        );
    }
}
