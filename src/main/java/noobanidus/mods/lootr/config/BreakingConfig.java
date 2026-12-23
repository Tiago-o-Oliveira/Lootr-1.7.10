package noobanidus.mods.lootr.config;

import com.gtnewhorizon.gtnhlib.config.Config;

import noobanidus.mods.lootr.Lootr;

@Config(modid = Lootr.MODID, category = "breaking")
@Config.LangKey("lootr.config.breaking")
public class BreakingConfig {

    @Config.Comment("Prevent Lootr chests from being broken (creative players can still break them while sneaking).")
    @Config.DefaultBoolean(false)
    public static boolean disableBreak;

    @Config.Comment("Allow fake players (machines, turtles, quarries) to break Lootr chests.")
    @Config.DefaultBoolean(false)
    public static boolean enableFakePlayerBreak;

    @Config.Comment("Lootr chests resist explosions like obsidian.")
    @Config.DefaultBoolean(false)
    public static boolean blastResistant;

    @Config.Comment("Lootr chests are completely immune to explosions.")
    @Config.DefaultBoolean(false)
    public static boolean blastImmune;
}
