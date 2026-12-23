## Contribution

Lootr 1.7.10 is made for the whole 1.7.10 community. Bugfixes, support for more structure mods and new configs are
welcome.

If you want to add a new feature, please open an issue first. A good fit for this mod:
- Is about per-player loot from generated structures
- Can be turned off or changed in the config
- Does not require any mod other than the hard dependencies

Mixins go in `mixins/early/<target>` (or `mixins/late/<mod>` for a mod integration) and need an entry in `Mixins`.
Mod integrations also need a mod id in `TargetedMod` and a toggle in the config. Modded chest blocks are out of scope.

AI tools are allowed, but a human must have read and understood the code before it is merged.
