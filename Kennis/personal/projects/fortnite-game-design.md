# Grow Above the Flood — Fortnite island design

**Status:** Working concept, adapted for Fortnite on 14 November 2026. Design and research only: no island has been built, played or published. The name is provisional and has not been cleared.

## The pitch

Water is rising through an abandoned botanical observatory. Rescue unusual seeds, then choose: grow one into an escape route now, or carry it out to add it to your garden. Escape alone or with friends; everyone can use a route someone grows.

The possible hook is that the same find is both a collectible and an escape tool. It must feel better than activating an ordinary platform, and the choice must feel fair to the person helping the group. Neither is proven. Fortnite already has flood-escape islands, so the growing action has to earn its place.

## Fortnite direction

Assume the island will be authored in **Unreal Editor for Fortnite (UEFN)** on PC. This is a working assumption; the editor and account have not been checked for readiness. Players use Fortnite characters and supported devices. Test controller and keyboard/mouse, and touch where available. Coordination must work without voice or text chat.

Start with an escape-and-platforming experience without combat. Try disabling ordinary player-built structures and weapons for the prototype and verify the settings in a real session. Design the level around Fortnite's sprint, jump and mantle behavior rather than assuming Roblox movement transfers. Prevent player-to-player body blocking if the available settings support it; otherwise design around the limitation. These are intended behaviors to test, not confirmed UEFN capabilities.

## Core loop

1. Enter a flooded location with a visible exit and one basic run seed.
2. Grow a plant at a marked location and use it to climb or cross. The water rises as the group moves toward safety.
3. At a checkpoint, replenish the basic seed and find an optional lily seed. Grow it into a broad shared shortcut, or carry it out for a garden plant. A player who carries their seed may use a shortcut another player has already grown.
4. Escape or retry. A failed attempt does not remove previously saved progress. Solo retry should be immediate; a player who finishes or fails during a group run can wait or leave without resetting teammates.
5. If repeated escapes are fun, add a specimen book, a small greenhouse for saved finds and another map that changes the route decision.

Everyone has their own seeds; a shared plant does not spend another player's resources. Solo play must be possible. Test one and two players first; up to four is a later target, not a validated limit.

## The first map

The setting is a warm glass observatory with broken walkways, giant leaves and water rising through the rooms. It is adventurous rather than graphic. The first slice has three beats:

1. **Arrival:** A dry starting ledge faces a gap. One marked spot grows a vine-like route to the next ledge. The starting ledge is a recovery point while it remains safe. In solo play, water starts after the introduction; group inactivity must not stall the round indefinitely.
2. **The fork:** A raised checkpoint restores the basic seed. An optional, personal lily pickup is visible beside the main path. A longer basic route and a shorter lily bridge lead to the same upper landing. Show clear non-solid previews of unopened routes and make grown routes visibly walkable.
3. **Exit:** A broad final ascent leads to a visible rooftop exit. The two routes meet so friends can see each other again.

The vine and lily bridge are the only plant behaviors needed for this slice. A Fortnite character may not be able to climb a vine as imagined: verify movement and collision in UEFN, and use an approachable ramp or another readable traversal shape if necessary. Do not assume an animated plant or changing collision will work across the network until tested.

Water speed, platform dimensions, growth time and the recovery buffer are untuned. Give new controller players time to understand the routes. Use clear shapes and cues beyond color or sound; avoid tiny jumps, hidden rules and precision aiming.

## Seeds, rewards and fairness

The basic seed is a temporary run resource, capped at one and restored at the checkpoint or a safe water recovery. The first map needs at most one basic plant per section. The lily is a separate optional find. Walking through its pickup should collect one copy for that player; it remains available to other players. A player cannot collect a second copy of that pickup in the same round after spending it or falling.

At the fork, explain the outcomes plainly:

- **Grow:** make a shared bridge and record the lily in the book if you escape.
- **Carry:** bring the lily to the exit for a book entry and a garden plant.

Growing requires an explicit action. Carrying requires no extra confirmation; walking away leaves the choice open. If the bridge already exists, explain that it is open and do not spend another player's seed. A valid placement consumes one seed once. A rejected, repeated or out-of-range action consumes nothing and gives useful feedback. If two players attempt the same bridge simultaneously, only one seed is spent and the other player keeps theirs. A grown route stays until the shared round ends, including if its grower leaves.

| Outcome | Shared shortcut | Book after escape | Garden after escape |
|---|---|---|---|
| Grow and escape | Open for the round | Lily recorded | No new display lily |
| Carry and escape | Use the basic route or an existing shortcut | Lily recorded | One display lily |
| Fail or leave before escape | An already-grown shortcut remains for the others until round end | No new discovery from this attempt | No new display lily |

The result should show what actually happened. Permanent rewards must not be claimed as confirmed before the platform's save behavior has been verified. A prototype without persistence must clearly describe any rewards as session-only.

The biggest design risk is social fairness. If one player grows the bridge and both escape, the grower gets a book entry while the other can also bring home a plant. If both carry, both may earn a plant if the longer route remains safe. That may create a satisfying sacrifice or discourage helping. Compare a version where the grown plant leaves a collectible cutting. Do not add a currency or grind to force the choice.

## Recovery and shared rounds

Explain the water rule when it first appears: it returns a player to a safe point if one is available. A recovery point is only available while there is a tested buffer to regain control and move before the water reaches the vulnerable route. Warn before it becomes unavailable, without relying on color alone. If no safe recovery remains, the player can leave or spectate until the next group round; they cannot reset teammates. Solo players should be able to retry immediately.

One player finishing does not end the shared round while others are active. The round ends when active players have finished, failed or left, or when the clear flood deadline expires. Waiting spectators do not keep it open. Give groups a short, visible opportunity to start the next run together without requiring a full party or waiting indefinitely for an absent player. Test whether spectating is tolerable; if not, shorten the round or investigate an isolated retry before wider release.

Late joiners do not pause the active flood. Place them at a safe entry or offer the next round. If a first-time player misses the opening growth because another player already opened the route, explain the shared plant and let them use their own seed later; do not charge them to replay the tutorial.

In the initial design, disconnection ends the player's uncompleted attempt, and unbanked finds from that attempt are not guaranteed. Previously saved progress must not be overwritten. Test whether this is too punishing on real networks. Rejoining with restored run items is a later option only if it can be made reliable without duplication.

## The first playable test

Build one short UEFN slice with a basic plant route, rising-water hazard, one checkpoint, an exit and solo retry. Compare it with the same route opened by a conventional switch. If growing is understandable and enjoyable, add the fork and one optional lily, then test the choice solo and with a friend. Test the original reward and the cutting alternative with the same level and hazard.

Observe without coaching: can a player find the destination and grow or use the first plant? Do they understand the water and recovery? Which route do they take, and do they voluntarily retry? With pairs, does a friend use the bridge, do both understand their own rewards, and does the grower feel fairly treated? Ask what choices mean in a separate paused comprehension run so the question itself does not change the natural flood timing. Balance the order of switch and plant versions. A few testers can reveal friction; they cannot establish virality or market fit.

Only after the core interaction works should the island gain persistent discoveries, a small greenhouse or another map. Avoid a shop, economy, trading, paid random rewards, free-form construction and a large asset library in the first slice.

## UEFN feasibility and persistence

Use existing Creative devices where they can express the required behavior, adding Verse only for rules that actually need it after checking current APIs. Verify, rather than assume, shared route creation, animation and collision synchronization, per-player pickups, simultaneous placement, checkpoint recovery, late joiners, individual outcomes and non-disruptive group transitions. Test real Fortnite sessions on controller and keyboard/mouse, plus supported touch devices when practical.

Epic documents [per-player persistable data in Verse](https://dev.epicgames.com/documentation/en-us/fortnite/using-persistable-data-in-verse) and persistence devices. Persistent schema compatibility, data size and update order need deliberate design before public release. Epic states that an existing player's failed persistence load prevents them joining, to protect saved data; player data is inaccessible once that player has left the current session. Test new and existing data in both edit and playtest sessions, and do not promise a specific save-confirmation or reconnect behavior before verifying it.

For a future greenhouse, a player could display rescued species and invite friends to visit. Its placement, ownership, persistence, moderation and cross-session behavior remain design questions; it is not part of the first test. Island-specific rewards must not be represented as Fortnite Locker items, V-Bucks or account-wide cosmetics without verified support.

## Existing islands and discovery

[Flood Escape by goldspiral](https://www.fortnite.com/@goldspiral/1155-3462-2858) already describes rising water, puzzles, multiple maps and saved progression. [Flood Escape by mindofnick](https://www.fortnite.com/@mindofnick/8687-3970-1177) is another Fortnite comparison. The proposed opportunity is the seed that becomes either a route or a collectible, not the flood alone. These are public listing comparisons, not hands-on play, and they do not establish originality or demand.

Once there is a playable island, use [Epic's Project Analytics](https://dev.epicgames.com/documentation/fortnite/project-analytics-for-fortnite-games) and investigate the [Analytics device](https://dev.epicgames.com/documentation/fortnite/using-analytics-devices-in-fortnite-creative) where appropriate. Record starts, growth or use of a teammate's route, reaching the fork, the observed grow/carry/skip behavior, finish or failure, and voluntary replay. Separate late joins, devices and departures; a closed prompt does not reveal intent. Verify event behavior and denominators before trusting a dashboard. Epic's [Discover guidance](https://dev.epicgames.com/documentation/fortnite/how-discover-works-in-fortnite) describes engagement and social signals, but gives no guarantee this island will be promoted.

## Publishing and business

[UEFN is a PC application](https://dev.epicgames.com/documentation/fortnite/unreal-editor-for-fortnite). Epic's [publishing guide](https://dev.epicgames.com/documentation/en-us/fortnite/publishing-projects-in-unreal-editor-for-fortnite) says a publisher must be at least 18 and publication goes through Creator Portal, memory checks and moderation. This is a creator requirement, not an automatic 18+ player rating. Complete the [IARC questionnaire](https://dev.epicgames.com/documentation/fortnite/rating-screen-in-fortnite); the island's actual rating depends on its finished content.

Epic documents [playtest groups](https://dev.epicgames.com/documentation/en-us/fortnite/adding-playtesters-in-fortnite-creative) of up to 50, with adult age verification required to accept that type of invitation. Private-version testing is a separate flow; check its current access requirements before planning a test. No invitations have been sent.

[Engagement payouts](https://dev.epicgames.com/documentation/fortnite/engagement-payouts-in-fortnite-creative) are possible for eligible developers, subject to Epic's current program requirements. In-island purchases are optional and out of scope until the game is fun; check current Epic rules before designing any paid offer. No revenue or Discover placement is guaranteed.

No UEFN installation, asset download or game build was performed. Before downloading an individual file or batch over 100 MB, or an unknown download that could exceed it, follow the owner's storage-permission rule.

See [Fortnite research and platform notes](fortnite-game-research.md). The earlier Roblox version remains available as historical research.
