package gg.archipelago.aprandomizer.items.compass;

import com.mojang.serialization.MapCodec;
import gg.archipelago.aprandomizer.APRandomizer;
import gg.archipelago.aprandomizer.APRegistries;
import net.minecraft.core.Registry;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

@EventBusSubscriber
public class CompassTargetTypes {

    public static final DeferredRegister<MapCodec<? extends CompassTarget>> REGISTER = DeferredRegister.create(APRegistries.COMPASS_TARGET_TYPE, APRandomizer.MODID);
    public static final Registry<MapCodec<? extends CompassTarget>> REGISTRY = new RegistryBuilder<>(APRegistries.COMPASS_TARGET_TYPE).create();
    public static final DeferredHolder<MapCodec<? extends CompassTarget>, MapCodec<StructureTarget>> STRUCTURE = REGISTER.register("structure", () -> StructureTarget.CODEC);
    public static final DeferredHolder<MapCodec<? extends CompassTarget>, MapCodec<ConstantBiomeTarget>> BIOME = REGISTER.register("biome", () -> ConstantBiomeTarget.CODEC);
    public static final DeferredHolder<MapCodec<? extends CompassTarget>, MapCodec<UnvisitedBiomeTarget>> UNVISITED_BIOME = REGISTER.register("unvisited_biome", () -> UnvisitedBiomeTarget.CODEC);

    @SubscribeEvent
    public static void onNewRegistry(NewRegistryEvent event) {
        event.register(REGISTRY);
    }
}