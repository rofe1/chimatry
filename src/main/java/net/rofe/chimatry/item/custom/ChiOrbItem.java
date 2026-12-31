package net.rofe.chimatry.item.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.rofe.chimatry.item.ModItems;
import org.jetbrains.annotations.Nullable;

public class ChiOrbItem extends Item {
    public ChiOrbItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient()) {

            if (user.getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.CHIMA_GOLD_CHESTPLATE)) {

                user.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.SPEED,
                        20 * 180,
                        1
                ));
                user.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.STRENGTH,
                        20 * 180,
                        1
                ));
                user.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.GLOWING,
                        20 * 180,
                        0
                ));

                if (!user.getAbilities().creativeMode) {
                    user.getStackInHand(hand).decrement(1);
                }
                if (user.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.CHIMA_GOLD_HELMET))
                    user.equipStack(EquipmentSlot.HEAD, new ItemStack(ModItems.CHIMA_CHI_HELMET));


                user.equipStack(EquipmentSlot.CHEST, new ItemStack(ModItems.CHIMA_CHI_CHESTPLATE));

                if (user.getEquippedStack(EquipmentSlot.LEGS).isOf(ModItems.CHIMA_GOLD_LEGGINGS))
                    user.equipStack(EquipmentSlot.LEGS, new ItemStack(ModItems.CHIMA_CHI_LEGGINGS));

                if (user.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.CHIMA_GOLD_BOOTS))
                    user.equipStack(EquipmentSlot.FEET, new ItemStack(ModItems.CHIMA_CHI_BOOTS));

            } else {
                user.sendMessage(Text.translatable("§cNeeds Chima Gold Chestplate§r"), true);
                return ActionResult.FAIL;
            }
        }


        return ActionResult.SUCCESS;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
        if (entity instanceof PlayerEntity player) {
            if (!(player.hasStatusEffect(StatusEffects.SPEED) && player.hasStatusEffect(StatusEffects.STRENGTH))) {

                if (player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.CHIMA_CHI_HELMET))
                    player.equipStack(EquipmentSlot.HEAD, new ItemStack(ModItems.CHIMA_GOLD_HELMET));

                if (player.getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.CHIMA_CHI_CHESTPLATE))
                    player.equipStack(EquipmentSlot.CHEST, new ItemStack(ModItems.CHIMA_GOLD_CHESTPLATE));

                if (player.getEquippedStack(EquipmentSlot.LEGS).isOf(ModItems.CHIMA_CHI_LEGGINGS))
                    player.equipStack(EquipmentSlot.LEGS, new ItemStack(ModItems.CHIMA_GOLD_LEGGINGS));

                if (player.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.CHIMA_CHI_BOOTS))
                    player.equipStack(EquipmentSlot.FEET, new ItemStack(ModItems.CHIMA_GOLD_BOOTS));

            }
        }
    }
}
