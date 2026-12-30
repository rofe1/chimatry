package net.rofe.chimatry.item.custom;

import net.minecraft.component.Component;
import net.minecraft.component.ComponentType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.equipment.ArmorMaterials;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.rofe.chimatry.item.ModItems;

public class ChiOrbItem extends Item {
    public ChiOrbItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if(!world.isClient()) {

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

                if (!user.getAbilities().creativeMode) {
                    user.getStackInHand(hand).decrement(1);
                }
                user.equipStack(EquipmentSlot.CHEST, new ItemStack(ModItems.CHI_ORB));
            }

            else {
                user.sendMessage(Text.translatable("§cNeeds Diamond Chestplate§r"), true);
                return ActionResult.FAIL;
            }
        }


        return ActionResult.SUCCESS;
    }
}
