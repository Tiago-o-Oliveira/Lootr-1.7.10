package noobanidus.mods.lootr.config;

import com.gtnewhorizon.gtnhlib.config.Config;

import noobanidus.mods.lootr.Lootr;

@Config(modid = Lootr.MODID, category = "misc")
@Config.LangKey("lootr.config.misc")
public class MiscConfig {

    @Config.Comment("Comparators read 0 from Lootr chests instead of 1.")
    @Config.DefaultBoolean(false)
    public static boolean zeroComparator;
}
