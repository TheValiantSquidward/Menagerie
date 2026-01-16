package net.thevaliantsquidward.barlsmenagerie.entity.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntFunction;

public class Elephant extends Animal {



    public Elephant(EntityType<? extends Animal> p_27557_, Level p_27558_) {
        super(p_27557_, p_27558_);
    }



    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 35.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.2F)
                .add(Attributes.FOLLOW_RANGE, 20.0D);
    }

    private static final EntityDataAccessor<Integer> PERSONALITY = SynchedEntityData.defineId(Elephant.class, EntityDataSerializers.INT);

    public enum ElephantPersonality {
        BASE(50),
        RASH(10),
        TIMID(10),
        GREEDY(10),
        CURIOUS(9),
        JOLLY(10),
        CUBE(1);

        public final int weight;

        ElephantPersonality(int weight) {
            this.weight = weight;
        }

        private static int totalWeight = -1;

        private static int getTotalWeight() {
            if (totalWeight == -1) {
                int sum = 0;
                for (ElephantPersonality p : values()) {
                    sum += p.weight;
                }
                totalWeight = sum;
            }
            return totalWeight;
        }

        public static ElephantPersonality weightedRandom(RandomSource random) {
            int r = random.nextInt(getTotalWeight());
            int cumulative = 0;

            for (ElephantPersonality p : values()) {
                cumulative += p.weight;
                if (r < cumulative) {
                    return p;
                }
            }

            return BASE; // fallback
        }
    }


    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PERSONALITY, 0);
    }

    public ElephantPersonality getPersonality() {
        int id = this.entityData.get(PERSONALITY);
        return ElephantPersonality.values()[id];
    }

    public void setPersonality(ElephantPersonality personality) {
        this.entityData.set(PERSONALITY, personality.ordinal());
    }

    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor world,
            DifficultyInstance difficulty,
            MobSpawnType reason,
            @Nullable SpawnGroupData spawnData,
            @Nullable CompoundTag dataTag) {

        SpawnGroupData data = super.finalizeSpawn(world, difficulty, reason, spawnData, dataTag);

        if (this.getPersonality() == ElephantPersonality.BASE) {
            this.setPersonality(ElephantPersonality.weightedRandom(this.getRandom()));
        }

        return data;
    }


    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Personality", this.getPersonality().ordinal());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Personality")) {
            int id = tag.getInt("Personality");
            if (id >= 0 && id < ElephantPersonality.values().length) {
                this.setPersonality(ElephantPersonality.values()[id]);
            }
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return switch (this.getPersonality()) {
            case BASE -> SoundEvents.POLAR_BEAR_DEATH;
            case RASH -> SoundEvents.GUARDIAN_ATTACK;
            case TIMID -> SoundEvents.RESPAWN_ANCHOR_CHARGE;
            case CURIOUS -> SoundEvents.DRAGON_FIREBALL_EXPLODE;
            case JOLLY -> SoundEvents.ALLAY_HURT;
            case GREEDY -> SoundEvents.CHICKEN_DEATH;
            case CUBE -> SoundEvents.ENDER_DRAGON_DEATH;
        };
    }


    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }
}
