package dev.thestaticvoid.stcm.item;

import dev.thestaticvoid.stcm.STCM;
import net.minecraft.world.effect.*;
import net.minecraft.world.food.*;
import net.minecraft.world.item.*;

@SuppressWarnings("unused")
public class STCMFoodRegistry {

        // EAT TIMES
        // FoodProperties.DEFAULT_EAT_SECONDS is 1.6F seconds, snack is 0.8F
        private static final float TIME_BITE = 1.2F;
        private static final float TIME_HEARTY = 3.2F;
        private static final float TIME_FEAST = 4.8F;

        // SATURATION
        private static final float SAT_POOR = 0.2F;
        private static final float SAT_LOW = 0.6F;
        private static final float SAT_NORMAL = 1.2F;
        private static final float SAT_GOOD = 1.6F;
        private static final float SAT_SUPERNATURAL = 2.4F;
    
        public static final FoodProperties LE_FISHE_AU_PENTABORANE = new FoodProperties.Builder()
                .nutrition(16).saturationModifier(SAT_GOOD)
                .build();
}
