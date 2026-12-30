# Lootr 1.7.10

Per-player loot chests for Minecraft 1.7.10. Every player gets their own loot from world-generated chests, so the first
person to find a dungeon doesn't take everything. An unofficial backport of [Lootr](https://github.com/LootrMinecraft/Lootr)
by noobanidus, based on its 1.12.2 branch.

## Features

- World-generated chests become loot chests. Each player who opens one gets their own inventory, saved per world in
`data/lootr/`.
- Chests filled through a Forge loot category (vanilla structures and most mods) are rolled again for every player, so
everyone gets different loot from the same category.
- Mods that roll their own private loot pool (like Runic Dungeons) get that pool copied onto the chest, and each player
rolls the copy.
- Chests filled by hand (like Roguelike Dungeons) give every player a copy of the original contents. Chests that a big
structure places in neighbouring, already generated chunks are found too.
- Every converted chest keeps a copy of its original contents as a fallback, used if its loot category can no longer be
rolled.
- Et Futurum Requiem's wooden barrels from world generation become loot barrels the same way. They look and sound
like Et Futurum's barrel (only when Et Futurum is installed).
- Loot chest and trapped loot chest. The "opened" texture is shown only to players who already looted that chest, and
sneak + right-click shows it as unopened again.
- Lootr chests expose no inventory, so hoppers, pipes and storage networks can't take from or add to them.
- Breaking needs sneaking, or can be disabled. Fake players can't break them by default.
- `/lootr chest [category]`, `/lootr trapped [category]`, `/lootr barrel [category]`, `/lootr clear <player|uuid>`, `/lootr categories`,
`/lootr info`

## Supported Structures

Anything that fills vanilla chests during world generation, including vanilla structures and:

- Runic Dungeons
- Roguelike Dungeons (GTNH Version)

Modded chest blocks (Iron Chests and others) and Et Futurum's metal barrels are left alone.

##  Planned

- Mineshaft chest minecarts
- Decay and refresh timers

## Configuration

The config file is `config/lootr.cfg`.

- **worldgen**: which chests are converted, a loot category blacklist (bonus chest by default), and dimension filters.
- **breaking**: break protection, fake players and explosion resistance.
- **misc**: comparator output.

## Optional Dependencies

- [Et Futurum Requiem](https://github.com/Roadhog360/Et-Futurum-Requiem) (loot barrels)

## Hard Dependencies

- [GTNHLib](https://github.com/GTNewHorizons/GTNHLib)
- [UniMixins](https://github.com/LegacyModdingMC/UniMixins)

## Credits

- Original Lootr by [noobanidus](https://github.com/noobanidus) and contributors (MIT)
- Build system by [GTNewHorizons](https://github.com/GTNewHorizons)

### AI Disclosure
The code is written with the help of Claude, an AI by Anthropic, and is reviewed and tested by a human. The mod
contains no AI-generated art.
