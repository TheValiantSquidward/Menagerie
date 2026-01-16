package net.thevaliantsquidward.barlsmenagerie.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Elephant;
import net.thevaliantsquidward.barlsmenagerie.reg.BMModelLayers;

public class ElephantRenderer extends MobRenderer<Elephant, ElephantModel<Elephant>> {

    public ElephantRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ElephantModel<>(pContext.bakeLayer(BMModelLayers.ELEPHANT_LAYER)), 0.2f);
    }

    private static final ResourceLocation ELEPHANT = ResourceLocation.fromNamespaceAndPath(BarlsMenagerie.MOD_ID, "textures/entity/elephant/elephant_base.png");
    private static final ResourceLocation CURIOUS = ResourceLocation.fromNamespaceAndPath(BarlsMenagerie.MOD_ID, "textures/entity/elephant/elephant_curious.png");
    private static final ResourceLocation GREEDY = ResourceLocation.fromNamespaceAndPath(BarlsMenagerie.MOD_ID, "textures/entity/elephant/elephant_greedy.png");
    private static final ResourceLocation JOLLY = ResourceLocation.fromNamespaceAndPath(BarlsMenagerie.MOD_ID, "textures/entity/elephant/elephant_jolly.png");
    private static final ResourceLocation RASH = ResourceLocation.fromNamespaceAndPath(BarlsMenagerie.MOD_ID, "textures/entity/elephant/elephant_rash.png");
    private static final ResourceLocation TIMID = ResourceLocation.fromNamespaceAndPath(BarlsMenagerie.MOD_ID, "textures/entity/elephant/elephant_timid.png");

    @Override
    public ResourceLocation getTextureLocation(Elephant elephant) {
        return switch (elephant.getPersonality()) {
            case RASH -> RASH;
            case TIMID -> TIMID;
            case GREEDY -> GREEDY;
            case CURIOUS -> CURIOUS;
            case JOLLY -> JOLLY;

            default -> ELEPHANT;
        };
    }

    @Override
    public void render(Elephant pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}