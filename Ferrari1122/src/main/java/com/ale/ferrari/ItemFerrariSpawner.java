package com.ale.ferrari;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemFerrariSpawner extends Item {
    public ItemFerrariSpawner() { setMaxStackSize(1); }
    @Override public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, net.minecraft.util.EnumFacing side, float hitX, float hitY, float hitZ) {
        if (!world.isRemote) {
            EntityFerrari car = new EntityFerrari(world);
            car.setPosition(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5);
            car.rotationYaw = player.rotationYaw;
            world.spawnEntity(car);
            if (!player.capabilities.isCreativeMode) player.getHeldItem(hand).shrink(1);
        }
        return EnumActionResult.SUCCESS;
    }
}