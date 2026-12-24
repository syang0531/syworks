package com.syang.syworldcore;

import com.syang.sydungeon.SyDungeon;
import com.syang.symagic.SyMagic;
import com.syang.syvillage.SyVillage;
import com.syang.syworks.SyWorks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SY World Core - the one mod the SY family ships as.
 *
 * <p>Four modules that used to be four mods: SY Works (machines), SY Magic (the staff),
 * SY Village (blueprints) and SY Dungeon (structures). This class is the only {@code @Mod} in
 * the jar and does nothing but start them.
 *
 * <p><b>The mod id is {@code syworldcore}; the content ids are not.</b> Every block, item,
 * structure and recipe still lives under the namespace of the mod it came from
 * ({@code syworks:}, {@code symagic:}, {@code syvillage:}, {@code sydungeon:}). A world saved with
 * the separate mods stores those ids, so renaming them would empty its machines and erase its
 * dungeons. Two things do follow the mod id and are handled where they occur:
 * {@code @EventBusSubscriber(modid = ...)} must name this mod or the class is silently skipped,
 * and config files are named after the mod unless a name is given
 * ({@link SyVillage#init}).
 *
 * <p>The old jars must not be installed next to this one - both would register the same ids.
 * {@code neoforge.mods.toml} declares them incompatible so the loader says so instead of crashing.
 */
@Mod(SyWorldCore.MOD_ID)
public final class SyWorldCore {

    public static final String MOD_ID = "syworldcore";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public SyWorldCore(IEventBus modBus, ModContainer container) {
        SyWorks.init(modBus, container);
        SyMagic.init(modBus, container);
        SyVillage.init(modBus, container);
        SyDungeon.init(modBus, container);

        LOGGER.info("SY World Core loaded: works, magic, village, dungeon.");
    }
}
