package com.ale.ferrari;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class EntityFerrari extends Entity {
    public EntityFerrari(World world) {
        super(world);
        setSize(1.9F, 1.0F);
        stepHeight = 0.6F;
    }
    @Override protected void entityInit() { }
    @Override protected void readEntityFromNBT(NBTTagCompound nbt) { }
    @Override protected void writeEntityToNBT(NBTTagCompound nbt) { }
    @Override public boolean processInitialInteract(EntityPlayer player, EnumHand hand) {
        if (!world.isRemote && getPassengers().isEmpty()) player.startRiding(this);
        return true;
    }
    @Override public double getMountedYOffset() { return 0.55D; }
    @Override public boolean canBeCollidedWith() { return !isDead; }
    @Override public AxisAlignedBB getCollisionBoundingBox() { return getEntityBoundingBox(); }
    @Override public void onUpdate() {
        super.onUpdate();
        if (isBeingRidden() && getControllingPassenger() instanceof EntityLivingBase) {
            EntityLivingBase driver = (EntityLivingBase)getControllingPassenger();
            rotationYaw = driver.rotationYaw;
            float forward = driver.moveForward;
            float strafe = driver.moveStrafing;
            double speed = 0.34D;
            double rad = Math.toRadians(rotationYaw);
            motionX = (-MathHelper.sin((float)rad) * forward + MathHelper.cos((float)rad) * strafe) * speed;
            motionZ = ( MathHelper.cos((float)rad) * forward + MathHelper.sin((float)rad) * strafe) * speed;
        } else {
            motionX *= 0.88D;
            motionZ *= 0.88D;
        }
        if (!onGround) motionY -= 0.08D; else if (motionY < 0) motionY = 0;
        move(MoverType.SELF, motionX, motionY, motionZ);
        if (onGround) { motionX *= 0.82D; motionZ *= 0.82D; }
    }
    @Override public Entity getControllingPassenger() { return getPassengers().isEmpty() ? null : getPassengers().get(0); }
}