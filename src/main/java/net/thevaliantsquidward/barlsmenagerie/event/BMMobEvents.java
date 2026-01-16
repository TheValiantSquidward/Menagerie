package net.thevaliantsquidward.barlsmenagerie.event;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Colugo;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Crow;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.DartFrog;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Elephant;

import static net.thevaliantsquidward.barlsmenagerie.reg.BMEntities.*;

@Mod.EventBusSubscriber(modid = BarlsMenagerie.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class BMMobEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ELEPHANT.get(), Elephant.createAttributes().build());
        event.put(DART_FROG.get(), DartFrog.createAttributes().build());
        event.put(COLUGO.get(), Colugo.createAttributes().build());
        event.put(CROW.get(), Crow.createAttributes().build());
    }
}
