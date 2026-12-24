package com.syang.symagic;

import com.syang.symagic.registry.ModCreativeTabs;
import com.syang.symagic.registry.ModDataComponents;
import com.syang.symagic.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SY Magic — main mod entrypoint.
 *
 * <p>One staff, three spellbooks. The staff is single-tier, like a bow or a mace; a spellbook is a
 * book plus one vanilla material whose theme <i>is</i> the spell (a blaze rod throws fire, an ender
 * pearl blinks). Slot up to three into the staff the way you fill a bundle, sneak-use to switch,
 * right-click to cast. The mod adds no machine, no currency and no recipe type — every material is
 * vanilla, and the three staff enchantments are ordinary enchantments you find at an enchanting
 * table, in a librarian's trades or in chest loot.
 *
 * <p>Minecraft 26.2 / NeoForge 26.2 (Java 25).
 *
 * <p>A module of SY World Core, not a mod of its own: {@link com.syang.syworldcore.SyWorldCore}
 * calls {@link #init}. {@code MOD_ID} is the <b>namespace</b> of everything this module registers,
 * kept from when it was a separate mod so that worlds made with it still load.
 */
public final class SyMagic {

    public static final String MOD_ID = "symagic";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private SyMagic() {
    }

    public static void init(IEventBus modBus, ModContainer container) {
        ModDataComponents.register(modBus);
        ModItems.register(modBus);
        ModCreativeTabs.register(modBus);
    }
}
