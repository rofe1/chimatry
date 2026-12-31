package net.rofe.chimatry.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.rofe.chimatry.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) {
        return new RecipeGenerator(registries, exporter) {
            @Override
            public void generate() {
                createShaped(RecipeCategory.MISC, ModItems.CHIMA_GOLD_HELMET)
                        .pattern("   ")
                        .pattern("CGC")
                        .pattern("G G")
                        .input('G', Items.GOLD_INGOT)
                        .input('C', Items.COPPER_INGOT)
                        .criterion(hasItem(Items.GOLD_INGOT) , conditionsFromItem(Items.GOLD_INGOT))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModItems.CHIMA_GOLD_CHESTPLATE)
                        .pattern("G G")
                        .pattern("COC")
                        .pattern("GCG")
                        .input('G', Items.GOLD_INGOT)
                        .input('C', Items.COPPER_INGOT)
                        .input('O', ModItems.CHI_ORB)
                        .criterion(hasItem(ModItems.CHI_ORB) , conditionsFromItem(ModItems.CHI_ORB))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModItems.CHIMA_GOLD_LEGGINGS)
                        .pattern("GCG")
                        .pattern("C C")
                        .pattern("G G")
                        .input('G', Items.GOLD_INGOT)
                        .input('C', Items.COPPER_INGOT)
                        .criterion(hasItem(Items.GOLD_INGOT) , conditionsFromItem(Items.GOLD_INGOT))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModItems.CHIMA_GOLD_BOOTS)
                        .pattern("   ")
                        .pattern("C C")
                        .pattern("G G")
                        .input('G', Items.GOLD_INGOT)
                        .input('C', Items.COPPER_INGOT)
                        .criterion(hasItem(Items.GOLD_INGOT) , conditionsFromItem(Items.GOLD_INGOT))
                        .offerTo(exporter);
            }
        };
    }

    @Override
    public String getName() {
        return "ChimaTry Recipes";
    }
}
