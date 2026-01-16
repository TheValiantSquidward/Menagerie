package net.thevaliantsquidward.barlsmenagerie.reg;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Colugo;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Crow;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.DartFrog;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Elephant;

public class BMEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BarlsMenagerie.MOD_ID);

    public static final RegistryObject<EntityType<Elephant>> ELEPHANT = ENTITIES.register(
            "elephant", () ->
                    EntityType.Builder.of(Elephant::new, MobCategory.CREATURE)
                            .sized(3.5F, 3.5F)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(BarlsMenagerie.MOD_ID, "elephant").toString())
    );

    public static final RegistryObject<EntityType<DartFrog>> DART_FROG = ENTITIES.register(
            "dart_frog", () ->
                    EntityType.Builder.of(DartFrog::new, MobCategory.CREATURE)
                            .sized(0.6F, 0.5F)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(BarlsMenagerie.MOD_ID, "dart_frog").toString())
    );

    public static final RegistryObject<EntityType<Crow>> CROW = ENTITIES.register(
            "crow", () ->
                    EntityType.Builder.of(Crow::new, MobCategory.CREATURE)
                            .sized(0.8F, 1.0F)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(BarlsMenagerie.MOD_ID, "crow").toString())
    );

    public static final RegistryObject<EntityType<Colugo>> COLUGO = ENTITIES.register(
            "colugo", () ->
                    EntityType.Builder.of(Colugo::new, MobCategory.CREATURE)
                            .sized(1.0F, 0.5F)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(BarlsMenagerie.MOD_ID, "colugo").toString())
    );
}
