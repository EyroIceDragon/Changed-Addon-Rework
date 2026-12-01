package net.foxyas.changedaddon.network.syncher;

import net.foxyas.changedaddon.ChangedAddonMod;
import net.foxyas.changedaddon.entity.advanced.AvaliEntity;
import net.foxyas.changedaddon.entity.ai.LatexAttackCondition;
import net.foxyas.changedaddon.entity.ai.LatexAttackType;
import net.foxyas.changedaddon.entity.ai.LatexFavor;
import net.foxyas.changedaddon.entity.ai.LatexTargetType;
import net.foxyas.changedaddon.entity.bosses.Experiment009BossEntity;
import net.foxyas.changedaddon.entity.bosses.AbstractLuminarcticLeopard;
import net.ltxprogrammer.changed.network.syncher.ChangedEntityDataSerializers;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ChangedAddonEntityDataSerializers {


    public static final DeferredRegister<EntityDataSerializer<?>> SERIALIZERS = DeferredRegister.create(ForgeRegistries.Keys.ENTITY_DATA_SERIALIZERS, ChangedAddonMod.MODID);

    public static final EntityDataSerializer<LatexTargetType> LATEX_TARGET_TYPE = EntityDataSerializer.simpleEnum(LatexTargetType.class);
    public static final EntityDataSerializer<LatexAttackType> LATEX_ATTACK_TYPE = EntityDataSerializer.simpleEnum(LatexAttackType.class);
    public static final EntityDataSerializer<LatexAttackCondition> LATEX_ATTACK_CONDITION = EntityDataSerializer.simpleEnum(LatexAttackCondition.class);
    public static final EntityDataSerializer<LatexFavor> LATEX_FAVOR = EntityDataSerializer.simpleEnum(LatexFavor.class);
    public static final EntityDataSerializer<AvaliEntity.StyleType> AVALI_STYLE_TYPE = EntityDataSerializer.simpleEnum(AvaliEntity.StyleType.class);
    public static final RegistryObject<EntityDataSerializer<Experiment009BossEntity.Exp9Phase>> EXP9_PHASES = SERIALIZERS.register("exp9_phase", () -> EntityDataSerializer.simpleEnum(Experiment009BossEntity.Exp9Phase.class));
    public static final RegistryObject<EntityDataSerializer<AbstractLuminarcticLeopard.GlowState>> LUMINARCTIC_LEOPARDS_GLOW_STATE = SERIALIZERS.register("luminarctic_leopard_glow_state", () -> EntityDataSerializer.simpleEnum(AbstractLuminarcticLeopard.GlowState.class));

    static {
        EntityDataSerializers.registerSerializer(LATEX_TARGET_TYPE);
        EntityDataSerializers.registerSerializer(LATEX_ATTACK_TYPE);
        EntityDataSerializers.registerSerializer(LATEX_ATTACK_CONDITION);
        EntityDataSerializers.registerSerializer(LATEX_FAVOR);
        EntityDataSerializers.registerSerializer(AVALI_STYLE_TYPE);
    }

    public static void checkSerializerIds() {
    try {
        int baseId = EntityDataSerializers.getSerializerId(LATEX_TARGET_TYPE);
        int changedId = EntityDataSerializers.getSerializerId(ChangedEntityDataSerializers.BASIC_PLAYER_INFO);

        boolean ok = changedId == baseId + 5;
        if (ok) {
            ChangedAddonMod.LOGGER.info(
                    "EntityDataSerializer id check: ok baseId={} changedId={}",
                    baseId, changedId);
        } else {
            ChangedAddonMod.LOGGER.warn(
                    "EntityDataSerializer id check: warn baseId={} changedId={}",
                    baseId, changedId);
        }
    } catch (Throwable t) {
        ChangedAddonMod.LOGGER.warn("EntityDataSerializer id check failed", t);
    }
}
}
