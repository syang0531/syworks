package com.syang.syworks.event;

import com.syang.syworldcore.SyWorldCore;
import com.syang.syworks.registry.ModBlockEntities;
import com.syang.syworks.world.level.block.ModMachine;
import com.syang.syworks.world.level.block.entity.MachineFaceHandler;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

/**
 * Exposes each machine's inventory as the item {@code ResourceHandler} capability so hoppers and
 * other automation can insert fuel and input and pull the result — one face at a time, by the
 * furnace's rules (top = input, sides = fuel, bottom = output). See {@link MachineFaceHandler}.
 *
 * <p>The incinerator exposes a handler that accepts everything and keeps nothing, so a hopper or a
 * pipe can feed it like a void.
 *
 * <p>Note that a hopper draining the output does <b>not</b> collect the machine's experience —
 * that is paid out only when a player takes from the output slot, as with a furnace.
 */
@EventBusSubscriber(modid = SyWorldCore.MOD_ID)
public final class ModCapabilities {

    private ModCapabilities() {
    }

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        for (ModMachine machine : ModMachine.values()) {
            event.registerBlockEntity(
                    Capabilities.Item.BLOCK,
                    ModBlockEntities.MACHINES.get(machine).get(),
                    (blockEntity, side) -> MachineFaceHandler.of(blockEntity.getInventory(), side));
        }
        event.registerBlockEntity(
                Capabilities.Item.BLOCK,
                ModBlockEntities.INCINERATOR.get(),
                (blockEntity, side) -> blockEntity.getHandler());
    }
}
