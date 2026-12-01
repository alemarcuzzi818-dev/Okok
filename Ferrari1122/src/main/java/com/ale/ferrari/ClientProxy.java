package com.ale.ferrari;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy {
    @Override public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityFerrari.class, RenderFerrari::new);
        ModelLoader.setCustomModelResourceLocation(FerrariMod.FERRARI_ITEM, 0,
            new ModelResourceLocation("ferrari1122:ferrari_spawn_egg", "inventory"));
    }
}