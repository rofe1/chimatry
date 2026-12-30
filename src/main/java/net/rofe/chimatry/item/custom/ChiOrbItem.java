package net.rofe.chimatry.item.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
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
import org.jetbrains.annotations.Nullable;

public class ChiOrbItem extends Item {
    public ChiOrbItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient()) {

            if (user.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.DIAMOND_CHESTPLATE)) {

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
                if (user.getEquippedStack(EquipmentSlot.HEAD).isOf(Items.DIAMOND_HELMET))
                    user.equipStack(EquipmentSlot.HEAD, new ItemStack(Items.NETHERITE_HELMET));

                user.equipStack(EquipmentSlot.CHEST, new ItemStack(Items.NETHERITE_CHESTPLATE));

                if (user.getEquippedStack(EquipmentSlot.LEGS).isOf(Items.DIAMOND_LEGGINGS))
                    user.equipStack(EquipmentSlot.LEGS, new ItemStack(Items.NETHERITE_LEGGINGS));

                if (user.getEquippedStack(EquipmentSlot.FEET).isOf(Items.DIAMOND_BOOTS))
                    user.equipStack(EquipmentSlot.FEET, new ItemStack(Items.NETHERITE_BOOTS));

            } else {
                user.sendMessage(Text.translatable("§cNeeds Diamond Chestplate§r"), true);
                return ActionResult.FAIL;
            }
        }


        return ActionResult.SUCCESS;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
        if (entity instanceof PlayerEntity player) {
            if (!(player.hasStatusEffect(StatusEffects.SPEED) && player.hasStatusEffect(StatusEffects.STRENGTH))) {
                if (player.getEquippedStack(EquipmentSlot.HEAD).isOf(Items.NETHERITE_HELMET))
                    player.equipStack(EquipmentSlot.HEAD, new ItemStack(Items.DIAMOND_HELMET));

                if (player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.NETHERITE_CHESTPLATE))
                    player.equipStack(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));

                if (player.getEquippedStack(EquipmentSlot.LEGS).isOf(Items.NETHERITE_LEGGINGS))
                    player.equipStack(EquipmentSlot.LEGS, new ItemStack(Items.DIAMOND_LEGGINGS));

                if (player.getEquippedStack(EquipmentSlot.FEET).isOf(Items.NETHERITE_BOOTS))
                    player.equipStack(EquipmentSlot.FEET, new ItemStack(Items.DIAMOND_BOOTS));

            }
        }
    }
}
