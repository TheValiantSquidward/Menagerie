package net.thevaliantsquidward.barlsmenagerie.event;


import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.client.*;
import net.thevaliantsquidward.barlsmenagerie.reg.BMEntities;
import net.thevaliantsquidward.barlsmenagerie.reg.BMModelLayers;

@Mod.EventBusSubscriber(modid = BarlsMenagerie.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class BMClientEvents {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(BMEntities.ELEPHANT.get(), ElephantRenderer::new);
        event.registerEntityRenderer(BMEntities.DART_FROG.get(), DartFrogRenderer::new);
        event.registerEntityRenderer(BMEntities.COLUGO.get(), ColugoRenderer::new);
        event.registerEntityRenderer(BMEntities.CROW.get(), CrowRenderer::new);
    }

    @SubscribeEvent
    public static void registerEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BMModelLayers.ELEPHANT_LAYER, ElephantModel::createBodyLayer);
        event.registerLayerDefinition(BMModelLayers.DART_FROG_LAYER, DartFrogModel::createBodyLayer);
        event.registerLayerDefinition(BMModelLayers.COLUGO_LAYER, ColugoModel::createBodyLayer);
        event.registerLayerDefinition(BMModelLayers.CROW_LAYER, CrowModel::createBodyLayer);
    }
}