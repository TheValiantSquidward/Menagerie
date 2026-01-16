package net.thevaliantsquidward.barlsmenagerie.entity.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

public class DartFrog extends Animal {
    public DartFrog(EntityType<? extends Animal> p_27557_, Level p_27558_) {
        super(p_27557_, p_27558_);
    }

    private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(DartFrog.class, EntityDataSerializers.INT);


    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 5.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3F)
                .add(Attributes.FOLLOW_RANGE, 20.0D);
    }

    public static String getVariantName(int variant) {
        return switch (variant) {
            case 1 -> "gold";
            case 2 -> "azure";
            case 3 -> "toxic";
            default -> "strawberry";
        };
    }

    public void playerTouch(Player pEntity) {

            if(this.getVariant() == 1) {
                pEntity.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 1), this);
                pEntity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 60, 0), this);

            }
            if(this.getVariant() == 2) {
            pEntity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), this);
            pEntity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 60, 0), this);
            }
        if(this.getVariant() == 0 || this.getVariant() == 3) {
                pEntity.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), this);
                pEntity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 60, 0), this);
            }
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor worldIn, DifficultyInstance difficultyIn, MobSpawnType reason, @Nullable SpawnGroupData spawnDataIn, @Nullable CompoundTag dataTag) {
        int variantChange = this.random.nextInt(0, 100);

         if (variantChange <= 33) {
            this.setVariant(1);
        }
        else if (variantChange <= 66) {
            this.setVariant(2);
        } else {
            this.setVariant(0);
        }
        return super.finalizeSpawn(worldIn, difficultyIn, reason, spawnDataIn, dataTag);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(VARIANT, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Variant", this.getVariant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setVariant(compound.getInt("Variant"));
    }


    public int getVariant() {
        return this.entityData.get(VARIANT);
    }

    public void setVariant(int variant) {
        this.entityData.set(VARIANT, variant);
    }


    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }
}
