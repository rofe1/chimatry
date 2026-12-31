package net.rofe.chimatry.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.rofe.chimatry.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider{
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        valueLookupBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.CHIMA_GOLD_HELMET)
                .add(ModItems.CHIMA_GOLD_CHESTPLATE)
                .add(ModItems.CHIMA_GOLD_LEGGINGS)
                .add(ModItems.CHIMA_GOLD_BOOTS)
                .add(ModItems.CHIMA_CHI_HELMET)
                .add(ModItems.CHIMA_CHI_CHESTPLATE)
                .add(ModItems.CHIMA_CHI_LEGGINGS)
                .add(ModItems.CHIMA_CHI_BOOTS);
    }
}
