package com.ale.ferrari;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;

public class RenderFerrari extends Render<EntityFerrari> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("ferrari1122:textures/entity/ferrari.png");
    private final ModelFerrari model = new ModelFerrari();
    public RenderFerrari(RenderManager manager) { super(manager); shadowSize = 0.7F; }
    @Override public void doRender(EntityFerrari entity, double x,double y,double z,float yaw,float partialTicks) {
        GlStateManager.pushMatrix(); GlStateManager.translate(x,y,z); GlStateManager.rotate(180F-yaw,0F,1F,0F);
        GlStateManager.scale(1F,1F,1F); bindEntityTexture(entity); model.render(entity,0,0,0,0,0,0.0625F); GlStateManager.popMatrix();
        super.doRender(entity,x,y,z,yaw,partialTicks);
    }
    @Override protected ResourceLocation getEntityTexture(EntityFerrari entity) { return TEXTURE; }
}