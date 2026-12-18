package dev.thestaticvoid.stcm.misc_registries;

import dev.thestaticvoid.stcm.STCM;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@SuppressWarnings("unused")
public class STCMSoundEventRegistry {
        public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
                DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, STCM.ID);

        public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_LE_FISHE_AU_PENTABORANE =
                SOUND_EVENTS.register("music.le_fishe_au_pentaborane",
                        () -> SoundEvent.createVariableRangeEvent(
                                ResourceLocation.fromNamespaceAndPath(STCM.ID, "music.le_fishe_au_pentaborane"))
                );

        public static final ResourceKey<JukeboxSong> LE_FISHE_AU_PENTABORANE = ResourceKey.create(
                Registries.JUKEBOX_SONG,
                ResourceLocation.fromNamespaceAndPath(STCM.ID, "le_fishe_au_pentaborane")
        );

        public static void init(IEventBus eventBus) {
                SOUND_EVENTS.register(eventBus);
        }
}
