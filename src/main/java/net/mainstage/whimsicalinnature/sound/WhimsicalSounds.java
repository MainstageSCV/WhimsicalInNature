package net.mainstage.whimsicalinnature.sound;


import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

public class WhimsicalSounds {
    public static final SoundEvent PAXXAN_PLUSH_SPLAT = registerSound("paxxan_plush_splat");
    public static final SoundEvent PAXXAN_PLUSH_SCREAM = registerSound("paxxan_plush_scream");
    public static final SoundEvent MAIN_PLUSH_ERROR = registerSound("main_plush_error");
    public static final SoundEvent MAIN_PLUSH_SCREAM = registerSound("main_plush_scream");

    public static SoundEvent registerSound(String name) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT, WhimsicalInNature.id(name), SoundEvent.createVariableRangeEvent(WhimsicalInNature.id(name)));
    }

    public static void registerModSounds() {
        WhimsicalInNature.LOGGER.info("Registering Sounds for " + WhimsicalInNature.MOD_ID);
    }
}
