package net.xiaoyu233.superfirework.client;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraftforge.fml.ModList;
import net.xiaoyu233.superfirework.network.SFPackets;
import net.xiaoyu233.superfirework.particle.SuperFireworkParticle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.HashSet;

public class SuperFireworkClient {
    public static final Logger LOGGER = LoggerFactory.getLogger("SuperFirework Client");

    public static void clientInit() {
        SFPackets.registerPacket();
        setupMadParticleSupport();
    }

    @SuppressWarnings("unchecked")
    private static void setupMadParticleSupport() {
        if (ModList.get().isLoaded("madparticle")) {
            try {
                Class<?> takeOver = Class.forName("cn.ussshenzhou.madparticle.particle.enums.TakeOver");
                ((HashSet<Class<? extends Particle>>) takeOver.getField("ASYNC_TICK_VANILLA_AND_MADPARTICLE").get(null)).add(SuperFireworkParticle.Explosion.class);
                Field renderVanillaTransOpaque = takeOver.getDeclaredField("RENDER_VANILLA_TRANS_OPAQUE");
                renderVanillaTransOpaque.setAccessible(true);
                ((HashSet<Class<? extends TextureSheetParticle>>) renderVanillaTransOpaque.get(null)).add(SuperFireworkParticle.Explosion.class);
                LOGGER.info("Successfully registered super firework particle as async rendered particle to MadParticle");
            } catch (ClassNotFoundException | NoSuchFieldException | IllegalAccessException e) {
                LOGGER.error("Failed to add super firework particle tick type to MadParticle, this will impact performance", e);
            }
        }
    }
}
