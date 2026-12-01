package com.ale.ferrari;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraft.util.ResourceLocation;

@Mod(modid = FerrariMod.MODID, name = "Ferrari 3D Car", version = "1.0.0", acceptedMinecraftVersions = "[1.12.2]")
@EventBusSubscriber
public class FerrariMod {
    public static final String MODID = "ferrari1122";
    public static Item FERRARI_ITEM;
    @net.minecraftforge.fml.common.SidedProxy(clientSide = "com.ale.ferrari.ClientProxy", serverSide = "com.ale.ferrari.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
        EntityRegistry.registerModEntity(new ResourceLocation(MODID, "ferrari"), EntityFerrari.class, "ferrari", 1, this, 64, 1, true);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        FERRARI_ITEM = new ItemFerrariSpawner().setRegistryName(MODID, "ferrari_spawn_egg").setUnlocalizedName(MODID + ".ferrari_spawn_egg").setCreativeTab(CreativeTabs.TRANSPORTATION);
        event.getRegistry().register(FERRARI_ITEM);
    }
}