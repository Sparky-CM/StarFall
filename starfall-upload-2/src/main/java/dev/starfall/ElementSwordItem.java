package dev.starfall;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

/** Sword with an element on hit and a right-click burst. Fire + Tide makes a Steam reaction. */
public class ElementSwordItem extends Item {
    public enum Element { EMBER, TIDE, GALE, STAR }

    private final Element element;

    public ElementSwordItem(Element element, Item.Properties properties) {
        super(properties);
        this.element = element;
    }

    private void apply(LivingEntity target, LivingEntity source) {
        switch (element) {
            case EMBER -> target.igniteForSeconds(4);
            case TIDE -> {
                if (target.isOnFire()) {
                    target.clearFire();
                    target.invulnerableTime = 0;
                    if (target.level() instanceof ServerLevel world) target.hurtServer(world, source.damageSources().magic(), 8);
                }
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 80, 1));
            }
            case GALE -> target.knockback(1.4, source.getX() - target.getX(), source.getZ() - target.getZ());
            case STAR -> target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
        }
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        apply(target, attacker);
        super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            ParticleOptions particle = switch (element) {
                case EMBER -> ParticleTypes.FLAME;
                case TIDE -> ParticleTypes.SPLASH;
                case GALE -> ParticleTypes.CLOUD;
                case STAR -> ParticleTypes.END_ROD;
            };
            server.sendParticles(particle, player.getX(), player.getY() + 1, player.getZ(), 120, 2.5, 0.5, 2.5, 0.05);
            float damage = element == Element.STAR ? 14 : 7;
            for (Monster m : level.getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(5))) {
                m.hurtServer(server, player.damageSources().playerAttack(player), damage);
                apply(m, player);
            }
            player.getCooldowns().addCooldown(stack, 200);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> lines, TooltipFlag flag) {
        lines.accept(Component.translatable("tooltip.starfall." + element.name().toLowerCase(java.util.Locale.ROOT)));
    }
}
