package com.ale.ferrari;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelFerrari extends ModelBase {
    private final ModelRenderer body, hood, cabin, roof, wheel1, wheel2, wheel3, wheel4, spoiler;
    public ModelFerrari() {
        textureWidth = 128; textureHeight = 64;
        body = new ModelRenderer(this, 0, 0); body.addBox(-14F, -4F, -28F, 28, 5, 56); body.setRotationPoint(0F, 18F, 0F);
        hood = new ModelRenderer(this, 0, 0); hood.addBox(-12F, -6F, -26F, 24, 3, 18); hood.setRotationPoint(0F, 18F, 0F);
        cabin = new ModelRenderer(this, 0, 32); cabin.addBox(-10F, -13F, -8F, 20, 8, 19); cabin.setRotationPoint(0F, 18F, 0F);
        roof = new ModelRenderer(this, 0, 32); roof.addBox(-8F, -15F, -5F, 16, 2, 13); roof.setRotationPoint(0F, 18F, 0F);
        wheel1 = wheel(-14F, 20F, -18F); wheel2 = wheel(14F, 20F, -18F); wheel3 = wheel(-14F, 20F, 18F); wheel4 = wheel(14F, 20F, 18F);
        spoiler = new ModelRenderer(this, 80, 0); spoiler.addBox(-13F, -8F, 22F, 26, 2, 4); spoiler.setRotationPoint(0F, 18F, 0F);
    }
    private ModelRenderer wheel(float x, float y, float z) { ModelRenderer w = new ModelRenderer(this, 80, 10); w.addBox(-3F,-5F,-2F,6,10,4); w.setRotationPoint(x,y,z); return w; }
    @Override public void render(Entity e, float a,float b,float c,float d,float f,float s) {
        body.render(s); hood.render(s); cabin.render(s); roof.render(s); wheel1.render(s); wheel2.render(s); wheel3.render(s); wheel4.render(s); spoiler.render(s);
    }
}