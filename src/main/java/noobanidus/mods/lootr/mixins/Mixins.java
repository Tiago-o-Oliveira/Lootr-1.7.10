package noobanidus.mods.lootr.mixins;

import org.jetbrains.annotations.NotNull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {
    // spotless:off

    // make sure to leave a trailing comma
    WORLDGEN_TRACKING(new MixinBuilder("Finds chests filled or placed during world generation")
        .addCommonMixins(
            "forge.MixinChestGenHooks",
            "minecraft.MixinChunkProviderServer",
            "minecraft.MixinWeightedRandomChestContent",
            "minecraft.MixinWorld")
        .setPhase(Phase.EARLY)),
    ; // leave trailing semicolon
    // spotless:on

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @NotNull
    @Override
    public MixinBuilder getBuilder() {
        return this.builder;
    }
}
