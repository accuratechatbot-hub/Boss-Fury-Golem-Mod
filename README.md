# Fury Golem (Forge 1.20.1)

A Darkseid-tier boss mob. Standalone: it does **not** need Hand of God, GodhoodForge or Legendary Bosses installed. Its power set is modelled on Hand of God's abilities and implemented with vanilla mechanics.

## Build with GitHub Actions (no local setup)

1. Create an empty repo on GitHub, then push these files (or upload them in the web UI).
2. Open the **Actions** tab. The `Build` workflow runs on every push (or press *Run workflow*).
3. When it finishes, open the run and download the **furygolem-jar** artifact. Unzip it and put the jar in your `mods/` folder.
4. For a permanent download, tag a release: `git tag v1.0.0 && git push --tags`. The jar is attached to the release automatically.

If the build fails with a compile error, open the log and send it to Claude to fix.

## Build locally

Requires JDK 17. Run `gradle wrapper --gradle-version 8.8` once, then `./gradlew build`.
The jar appears in `build/libs/`. Test in dev with `./gradlew runClient`.

## Spawning

* Creative tab → Spawn Eggs → Fury Golem Spawn Egg
* `/summon furygolem:fury_golem`

## The fight

1024 HP (vanilla attribute cap), 30 armor, 20 toughness, full knockback immunity, immune to every harmful potion effect, fire, fall, drowning and lightning. A single hit can never deal more than `maxDamagePerHit` (default 60) so one-shot weapons do not trivialise him. He regenerates and rewinds time.

| Phase | HP | New |
|---|---|---|
| 1 | 100–66% | Omega Beams, Telekinetic Slam, Omega Stomp, Fury Leap |
| 2 | 66–33% | Sunfall/Moonfall, Storm, Time Stop, Reality Warp, Parademon horde |
| 3 | below 33% | Blitz dashes, Time Rewind, faster, hits for 85 |

Hand of God mapping: heat vision → Omega Beams · telekinesis → Slam · Sun/Moon → Sunfall/Moonfall · time → Time Stop / Rewind · reality → Reality Warp · super speed → Blitz · lightning → Storm.

Counterplay: beams track slowly, Sunfall and Storm are telegraphed on the ground, the Stomp ring can be jumped, Time Stop only holds for ~3s.

## Config (`config/furygolem-common.toml`)

`blockDamage`, `realityWarp`, `summonMinions`, `maxDamagePerHit`, `damageMultiplier`. Block damage also requires the `mobGriefing` gamerule.

## Drops

Fury Core, 2–4 nether stars, 4–9 netherite ingots, 2–5 enchanted golden apples, 4–12 diamond blocks, a totem of undying, 12000 XP.
