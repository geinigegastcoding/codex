**Historical version:** This project has moved to Fortnite. See [the current Fortnite island design](fortnite-game-design.md). Roblox-specific details below no longer apply.

# Grow Above the Flood — Roblox game concept

**Status:** provisional concept, 14 November 2026. Research and design only; no prototype or player test has been completed. “Grow Above the Flood” is a working title, not a cleared name.

## The pitch

The water is rising. Rescue unusual seeds, then choose: grow one into an escape route now, or carry it out to add it to your garden. Climb to safety alone or with friends; another player can use the route you grow.

The idea combines familiar collecting, growth and escape play. Its potential signature is that a seed can be both a collectible and the tool that creates a route at the moment of danger. We need to establish through playtesting that this trade-off and the growth action are more interesting than pressing a switch to reveal an ordinary platform.

This is the current lead because the objective can be shown quickly, the seed choice links collection to the moment-to-moment action, and a friend can benefit from a route without being required. A small version is feasible to investigate before committing to a large game. The biggest weaknesses are its close neighbors, the possibility that the choice has an obvious best answer, and the lack of evidence that players will replay it.

## Who it is for

Players who like accessible parkour, close calls and helping friends through a shared environment. The first public audience must be enjoyable for age-checked players 16 and older; Roblox currently has additional requirements before many new games can reach users under 16. Design touch-first while supporting keyboard and controller. Coordination must work without voice or text chat; Roblox's [chat availability](https://en.help.roblox.com/hc/en-us/articles/43611824582292-How-to-chat-on-Roblox) depends on age checks, age groups and other settings. These audience and device assumptions still need validation with players.

## Core loop

1. Spawn in an overgrown, partly flooded location with a visible destination and one basic run seed.
2. Plant a seed to create a climbable route. Choose how to spend seeds at visible forks, then climb while the flood rises.
3. Reach a checkpoint, replenish basic run seeds and find an optional specimen seed. Grow it for a fast, broad shared shortcut, or carry it to the exit as a discovery to display at home. A player carrying it can take the longer basic route or use a shortcut someone else already grew.
4. Reach the exit or retry. Players keep previously saved progress. Solo players can immediately retry; in a group, a finished or failed player can wait for the next shared run or leave without resetting their teammates.
5. If players already enjoy repeating this loop, introduce new route choices and a small optional greenhouse where earned specimens can be displayed. The greenhouse is a possible progression layer, not a substitute for fun traversal.

Players can climb each other's plants. Each player retains their own seed allowance, and planting adds a route instead of removing another player's route. Disable player-to-player body blocking during the escape so a stranger cannot obstruct a narrow interaction or push someone off a ledge. Nobody needs another person or a paid item to finish. Start by testing one and two players; a later group size of up to four is a design target, not a tested limit.

## A first run

The player starts on a dry ledge with one marked planting spot directly in front of a gap. The starting ledge is the initial recovery point while it remains safe; the later checkpoint replaces it. A single interaction grows a vine to the next ledge. The player climbs it; only then does a solo first run introduce rising water. In a group, an inactivity fallback can start the flood so one absent player cannot stall everyone. A checkpoint replenishes the player's basic seeds. Just beyond it, a specimen seed and two routes are visible: a broad, slower route grown with a basic seed, and a shorter leaf bridge grown with the specimen.

A friend can follow the first player's introductory vine. At the later fork, a player with the appropriate seed can grow the other route without overwriting an existing one. Both receive credit for their own finish. The specimen choice is to grow it for the shortcut or keep it for the greenhouse. The basic route remains available while safe, so carrying a specimen does not create a resource soft-lock; the flood can still end the attempt. In a group, the first player reaching the opening ledge must not immediately strand teammates who are still learning at the start; test a visible warning and a generous recovery buffer. In an already-running group session, late players do not pause the flood for everyone; join behavior must place them at a safe entry or clearly offer the next run. A first-time player who missed the opening, including a late joiner, needs a brief planting cue rather than an assumption that they saw it. If another player has already grown the first route, explain that it is a shared plant and show where the newcomer can use their own seed next; do not consume a seed just to replay the tutorial or block the group. If no useful planting spot remains in the current round, let them finish or wait and teach the action at the next start.

The exact flood speed, route lengths, growth time and reward values remain unset until actual tests. The safe route must be comfortably possible for a first-time touch player; avoid hard jumps and hidden information.

## World and first map

The setting is a flooded botanical observatory: warm glass rooms, broken walkways, fast-growing vines and water climbing through the building. The player is a seed rescuer, and the plants they grow visibly change the route through each room. The tone is adventurous and playful, with tension from the rising water rather than realistic disaster or graphic horror.

The first map needs only three beats: learn to grow and climb a vine; reach a fork where a safe basic route and a shorter specimen-powered route are both visible; then make a final climb to the exit. The exit should be visible early enough to orient the player. This is a level-design brief, not a finished map or a promise that three sections will be the right length.

For the first test, limit plant behavior to a climbable vine and a wide leaf bridge:

| Plant | How it is obtained | In the escape | If carried out |
|---|---|---|---|
| Basic vine | Free run allowance, replenished at checkpoints | Grows a reliable climbing route | Run resource only; it does not fill the collection |
| Lily specimen | One visible, optional pickup per player in the first map | Grows the shared leaf shortcut; records discovery after escape | Adds a lily the player can place in the greenhouse after escape |

These are design proposals, not tuned content or implemented items. Add new plant types only when each creates a decision that these two cannot. A later bouncy mushroom is one possible experiment, but it must offer an understandable trade-off and work on touch controls before it enters the core design.

The first-session pacing target is to interact with a seed almost immediately, understand the rising water immediately after the first climb, encounter one grow-or-save decision, then reach an ending quickly enough to want another attempt. These are targets rather than measured times. On a second run, the player can take the other branch or help a friend; a later version can introduce another map. The initial slice does not need an elaborate lobby or a dialogue sequence.

### First-map construction brief

- **Arrival room:** a dry platform faces an obvious gap and a higher ledge. The only nearby planting spot grows a vine to that ledge. A player can reach and climb it using ordinary controls, with no narrow jump. In a new solo run, the rising water starts after this introduction. A group also has an inactivity fallback; an active round never waits for a late joiner.
- **Fork room:** the checkpoint sits on a raised landing before the route choice. The optional lily pickup sits beside, not across, the mandatory path; it is visible from the landing and belongs independently to each player. The longer basic-vine path and shorter lily bridge begin in view, pass through different spaces, and reconnect at an upper landing. Before either plant grows, use a clear non-solid preview or marker to show its destination without suggesting it is already walkable; make a grown route visually distinct. The basic path can still be grown even when another player grows the bridge.
- **Exit room:** a broad final climb leads from the shared upper landing to the visible rooftop exit. Players who followed different paths can see one another converge. The water should provide urgency without making the first encounter a precision jump or hiding the route.

The checkpoint, start of each path and exit need distinct shapes and legible lighting. Use broad ledges and clear silhouettes; communicate water and route state with more than color or sound. Leave the layout, safe timing and any additional hazards to actual phone and co-op testing. The map is a construction brief for the real project when development starts, not a built level.
Some players discussing [Flood Escape 2](https://www.reddit.com/r/roblox/comments/1v6sc7r/flood_escape_2_is_really_fun_to_play_but_why_it/) describe getting lost, struggling to practice and waiting to retry; others enjoy its difficulty. These are anecdotes, not representative research. They reinforce testing readable routes and fast retries while keeping optional mastery for players who want a challenge.

If the first map succeeds, two candidate follow-ups can reuse the same tools rather than require new systems:

- **Broken aqueduct:** a broad, safe path wraps around a flooded gap; planting the specimen creates a shorter crossing visible to the whole group.
- **Canopy tower:** two routes wind around the same structure and meet at shared ledges, making it possible to see another player's plant and decide whether to follow it.

Both are ideas for later level design, not committed launch content. Avoid locking friends out of playing together just because their map progress differs.

## Failure, fairness and control

Explain when water is first introduced that it returns the player to a safe point if one is available. A fall into the water returns a player to a safe checkpoint with enough free seeds to continue. A checkpoint counts as safe only if there is a conservative, tested buffer for a player to regain control and move onward before the water reaches the vulnerable section. The buffer must be based on observed touch-player recovery and include network variation; do not assume every player moves at the same speed. When the player reaches it, explain that it is a recovery point only while the area stays safe; show a clear cue before recovery becomes unavailable, using more than color alone. If no safe entry remains, the player can leave the attempt or spectate until the next group run instead of spawning into repeated failure. Starting a separate run early is an optional later convenience that requires an isolated session; it must never reset a teammate's run. Solo retry should be immediate. A restart does not erase progress saved from previous runs.

For the first slice the basic-seed cap is one, and each section needs at most one basic plant. On entering a checkpoint, restore the basic-seed allowance to its cap; passing through the same checkpoint repeatedly cannot increase that cap. After a water recovery, restore it to the same cap again, so a player is not stranded by a missing basic seed. Previously grown routes stay in place until the shared run ends. Bound each planting location so retries cannot create unlimited plants or awards.

A valid placement spends one seed once. An invalid or out-of-range placement spends nothing and explains the issue. If someone has already grown the chosen route, another player can use it without spending a seed. Planting either route never removes the other; limit the number of plants per location so repeated inputs cannot fill the map. A plant remains available to teammates if its creator disconnects and is cleared when the shared run ends. In the first version, a disconnect ends that player's uncompleted attempt; previously saved progress remains, and unbanked finds from the interrupted attempt are not guaranteed. Explain this on return and test whether mobile connection loss makes the rule too punishing. Rejoining an in-progress attempt with restored items is a later option only if it can be handled without duplication. Touching the finish twice in the same attempt must award completion only once; a legitimate later attempt can earn its own result. The server must verify the player's actual attempt and finish before granting a reward, rather than accepting a client's claim by itself. Rewards from different legitimate attempts must not overwrite one another if their saves complete out of order. If a collection fails to load, show that it is temporarily unavailable and do not overwrite it with an empty default. If saving fails, show that progress is uncertain instead of silently claiming it was saved.

If two players try to grow the same shared shortcut at nearly the same time, accept one placement and keep the other player's specimen. The second player must see that the route was already opened; never silently spend both seeds. The actual implementation must handle simultaneous and repeated requests safely, not rely on the order in which screens update.

Waiting after failure is a known social risk: observe whether an eliminated player is willing to watch until the next round. If waiting causes people to leave, shorten the round or test an isolated retry before a wider release rather than treating spectator mode as a proven solution.

One player reaching the exit does not end the shared run or remove plants while others are still climbing. A run ends when all active participants have finished, failed or left, or when the clearly communicated flood deadline expires. Spectators and players waiting for the next run do not keep it open; a disconnecting player is removed from the active count. Players who finish early can see their result and wait for the group. A separate early restart is optional only if it does not interrupt the active group run.

A minimal shared-round lifecycle keeps those rules consistent:

1. **Start:** One player is enough to begin. New players can join while there is a safe entry; nobody is required to wait for a full group.
2. **Introduction:** The first route can be learned on dry ground. The flood starts when the first participant reaches the opening ledge. A group has an inactivity fallback so one absent player cannot stall everyone; new arrivals cannot pause an active flood.
3. **Escape:** Water rises for the whole round. Each participant keeps their own resources and outcome, while plants are shared. A player who can no longer recover becomes a spectator or leaves; active teammates continue.
4. **Resolution:** When no participants remain active or the deadline is reached, clear the shared map and offer the next run. In a group, show a brief, visible start window so friends can finish reading their results and join together; do not require a full group or let an absent player hold everyone indefinitely. Tune that window in testing. A pending reward save must not be silently abandoned or shown as confirmed merely because the map resets.
At the first specimen, describe the consequences in plain language: **Grow: make a bridge; add the lily to your book if you escape** and **Carry: reach the exit with the lily for a book entry and a garden plant**. Growing requires an explicit interaction; carrying it needs no separate confirmation. Walking away or dismissing the prompt leaves the choice open until the player grows the seed or ends the attempt. Show the basic alternative route and the flood before asking. If another player already grew the shortcut, say it is already open and do not offer an action that silently spends a second specimen. In a separate paused comprehension test, ask players what each outcome means; revise the wording or interaction when it is misunderstood.

The intended feel of growing is quick and readable: after a valid placement is accepted, the seed leaves the player's carried resources, the plant unfolds from its marked patch, and its destination becomes a solid route that the player and teammates can use. While a slow request is pending, give immediate feedback; if it fails, retain the seed and say what happened. The visual and collision states must agree: never show a bridge as ready while a player can fall through it. Keep camera movement optional and support the feedback visually as well as with sound. Tune growth time and input response with players, especially on mobile and with latency.

The first test uses predictable planting spots and large, readable platforms. A later variant could allow a player to ride a sprout upward or choose from several previewed positions. Those versions might feel more creative but bring control and networking risks. Test them before promising free-form construction.

On a phone, one nearby interaction should offer the grow action and clearly explain the carry alternative; do not depend on precisely aiming the camera at overlapping prompts. The player can leave the prompt without making a commitment. The waterline, a plant's resulting shape, and the chosen route need visible cues that work without sound or color alone. Leave room for Roblox's default movement controls, support reduced camera motion, and test with different avatar sizes and network conditions.

Basic run seeds and optional specimen seeds have different purposes and clear labels. Basic seeds replenish at checkpoints and keep a solo route available while the water has not made it unsafe; they cannot guarantee escape after the flood deadline. Each player's specimen pickups are independent, so a friend cannot take away their opportunity. Growing a specimen spends that run's copy, creates an optional shared route, and records a discovery if its owner completes the run; carrying it out instead also provides a display specimen. A fall followed by a checkpoint recovery retains unbanked specimens; abandoning or failing the player's attempt loses only that attempt's unbanked finds. Existing saved collections are never spent. These rules are a hypothesis to test, especially for whether a player who grows a shortcut feels rewarded when friends also use it.

In the first map, walking through the visible lily pickup collects one personal specimen automatically; it remains available to other players who have not collected their own. Each player can claim that map pickup only once per round, even if they spend the seed or recover at a checkpoint, so revisiting it cannot duplicate the reward. Show the player what they are carrying with a clear, unobtrusive cue, alongside whether their one basic vine seed is available. Do not introduce a currency or inventory menu for this first choice. The pickup is optional, and a player who misses it can finish along the basic route. This avoids adding another precision tap or a full inventory screen to the first interaction test.

For example, a player finds a glowing lily seed above the waterline. Growing it makes a broad leaf bridge that anyone in the group can cross and records that lily in the grower's book after a successful escape. Keeping it earns a lily for the greenhouse after escape; the player can take the longer basic-seed path or use a bridge already grown by someone else. The choice and its consequences must be visible before planting. The longer route should be comfortable for someone who reaches it promptly; if a player has lost time, the shortcut can offer a safer way to stay ahead of the water. A friend using the bridge can keep their own lily; that collaboration is optional, and one person's choice never spends someone else's copy. The grower receives the immediate shortcut and a discovery, but not the display specimen: if testers feel unfairly penalized for helping, revise the rewards or remove the trade-off.

A two-player thought experiment exposes the main fairness risk: if one player opens the bridge and both escape, the grower gets a book entry while the other can also bring home a garden plant. If both carry, neither opens the bridge, but both can bring home a plant if the longer route is still safe. Test whether players experience that difference as a satisfying choice or a penalty for helping.

The moment to look for in testing is simple: a player falls behind, a friend grows a bridge, and both visibly make it across as the water approaches. That sequence could be easy to share if it arises naturally, but it needs to happen through play rather than a scripted cutscene or a forced invitation.

The expected outcome for one player's specimen is:

| Decision and result | Shared route | Book after the attempt | Greenhouse after the attempt |
|---|---|---|---|
| Grow the lily and escape | The shortcut remains usable for the run | Lily discovery | No new display lily |
| Carry the lily and escape | The player uses an existing or basic-seed route | Lily discovery | One display lily |
| Grow or carry it, then fail or abandon | A grown shortcut remains for other players until the shared run ends | No new discovery from this attempt | No new display lily |

The result should show the outcome in plain language: escaped without the lily, escaped after growing it, escaped while carrying it, or attempt ended without escape. Show when a reward is still saving, and only display it as permanent after its save is confirmed. If the player leaves while saving is unresolved, explain that the new reward may not have been saved. In a temporary prototype, label any result as session-only. Offer the appropriate solo retry or group waiting option from the same result.

Previously saved discoveries and plants stay intact in every case. A teammate crossing a plant does not spend their own specimen or automatically claim the planter's discovery.

Three situations must be checked in the playable slice:

- **Solo:** a player can save the lily and complete the longer basic route; using the lily gives a quicker route with the stated trade-off.
- **With a friend:** one player can grow a lily bridge while the other keeps their independently collected lily. Both can finish, and each sees the outcome they chose.
- **Recovery:** a player who falls keeps their unbanked lily through a checkpoint recovery. If that player's attempt ends without escape, only that attempt's unbanked find is lost; the player sees the available retry or waiting option, and the rest of the group can keep playing.

## Why players might return

- **Mastery:** choose a safer route, improve a shortcut, or reach the exit after a close call.
- **Discovery:** encounter a small set of plant abilities that change how a map is navigated.
- **Shared stories:** grow a route that helps a friend or make different route choices and meet again at a checkpoint.
- **Optional collection:** bring back a specimen for a greenhouse, if players want a persistent place for their discoveries.

These are hypotheses, not proven retention drivers. Avoid adding daily streaks, passive income, rarity rolls or a large collection until the action itself earns repeat play.

If the basic escape passes testing, the first progression experiment is a **specimen book** and a small greenhouse for finds carried out successfully. A second rescued lily could be another plant the player places, rather than a duplicate entry in the book. Existing saved discoveries are never removed by a failed run. An unbanked specimen collected during a run becomes permanent only after the player finishes and its save is confirmed; the game must state that before the player takes the optional risk. Repeat play is a specific concern: once the lily is already in the book, growing another copy gives no new permanent item under the current rule, while carrying it can add a display lily. Depending on whether players value another display plant, the choice may become one-sided. Compare a version where the grown plant leaves a collectible cutting, and revisit the rule if either choice feels obviously better or helping feels costly. Do not add artificial scarcity to force the decision. A few free, clearly described plant abilities can introduce different routes over time, but the starter abilities must remain useful and no paid ability should be required to complete a map.

For the full game, the greenhouse is a personal collection space: rescued specimen types have distinct appearances, and the player can place successful finds to create a garden that friends can visit. Unlock new specimens through visible locations and in-game challenges, not paid random rolls. A specimen's role in an escape should be understandable before choosing whether to grow it. The garden should support expression and pride without generating compulsory passive income or affecting another player's collection.

The proposed arc is a quick first escape, a second run exploring an alternate route, then a later session returning to try a different map or show a friend a discovery. This depends on players finding the routes fun enough to revisit; a collection screen alone cannot establish that. Build the greenhouse only after the core escape and grow-or-save decision earn another play, and keep its initial furniture and placement tools small.

## Existing games and honest differentiation

[Grow a Obby!](https://www.roblox.com/games/132408124067006/Grow-a-Obby) already describes cooperative plant-grown paths. [Flood Escape 2](https://www.roblox.com/games/738339342/Flood-Escape-2) already combines rising water and cooperative parkour. A [listing for Escape Tsunami to Grow Plants](https://medal.tv/games/roblox/experiences/1b95beRVTRcUfZ/escape-tsunami-to-grow-plants) describes collecting plants while avoiding waves and growing them at a base. [Grow Home](https://en.wikipedia.org/wiki/Grow_Home) uses plants as traversal outside Roblox. This concept combines familiar elements; we cannot claim it invents any of them. The proposed opportunity is a fast, solo-friendly flood escape in which choosing and growing the route is the central action. Public descriptions have been reviewed, but no direct play comparison has yet been completed.

## Smallest worthwhile prototype

Start with one short map, a basic vine, rising water, one checkpoint, one exit and immediate solo retry. First test whether growing and climbing the vine is fun; then extend the same map with the fork, two distinct routes and one optional specimen with a visible grow-or-save choice. Once solo play is understandable, test two players sharing plants and moving between rounds without disrupting one another. Use placeholder geometry inside the real project when implementation starts. Do not build an economy, shop, persistent greenhouse, full free-form editor, procedural levels, trading or extensive asset library before the core interaction is fun.

Compare against the same route with ordinary fixed platforms or switches. Then separately test whether the specimen's grow-or-save decision changes behavior and feels worthwhile. In an early test without persistent saving, label the result clearly as valid for the test session only; never promise a permanent greenhouse reward that the prototype cannot save. A temporary result can test comprehension, but testing whether players value permanent collection requires a real saved reward later. If players do not notice the choice, always pick the same option, do not use one another's paths, or prefer the simpler version, change or abandon the relevant mechanic. If simple, rideable, and water-triggered growth variants all fail to make the escape meaningfully more enjoyable or understandable than the switch baseline, reconsider the game concept instead of adding progression to cover up the weakness. Observe phone and PC players without coaching; track where they get stuck, their route choices, failures and whether they request another attempt. In a separate paused comprehension run, ask what players expect to keep before they choose; leave the natural first attempt uninterrupted so the question itself does not distort flood timing. A small group can identify obvious friction but cannot prove market fit or virality.

Once a real test exists, observe: start a run, grow or use the first plant, reach the fork, encounter the optional specimen, grow it, carry it or skip it, finish or fail, and voluntarily start another run. Do not count a dismissed prompt or an attempt that ended before a choice as a final carry decision. A player who follows a teammate's vine has progressed even if they did not grow it personally. Count each outcome against the players who could actually reach or see that decision, and record departures or disconnects separately from in-game failures without assuming why someone left. Do not put optional choices and alternative routes into one ordinary linear funnel: [Roblox fills skipped funnel steps as complete](https://create.roblox.com/docs/production/analytics/funnel-events). Use separately counted events or evaluate its [branching journey events](https://create.roblox.com/docs/production/analytics/journey-events) for alternatives; keep any linear funnel to genuinely required, ordered stages. Compare solo and co-op and touch and non-touch sessions with their sample sizes, and keep late joiners separate. Use Roblox's aggregate analytics where practical, and do not collect chat contents or personal information for this experiment. Longer session time alone does not establish enjoyment.

## From design to a real game

1. **Core interaction:** build the one-map slice and establish that growing and climbing a route is enjoyable on a phone. Fix input, checkpoints and fail/retry behavior before adding more systems.
2. **The central decision:** introduce a single optional specimen and compare growing it with carrying it out. Test alone and with a friend; only keep the trade-off if both choices make sense and helping feels fair.
3. **A reason to return:** if the first two stages work, add persistent discoveries, the smallest useful greenhouse, and a second route or map that meaningfully changes the decision. Verify saves, duplicate completion, disconnections and progression before opening the test further.
4. **Audience and launch:** gather opt-in feedback from eligible players, examine first-session and return behavior by device, and fix the biggest problems. Check current publishing eligibility, ratings and platform rules before any public launch or spending. Add cosmetics only if they fit a game people already want to play.

These are decision gates, not estimates of a delivery date. Each stage can lead back to a simpler version or a different idea if testing reveals the core is weak.

## Launch and business constraints

Roblox's [Kids and Select documentation](https://create.roblox.com/docs/production/publishing/kids-and-select) currently describes a 16+ initial trial, standard evaluation involving 250 qualifying players in a 60-day window, and additional verification, rating, publishing and review conditions for younger audiences. Roblox [announced a planned reduction from 250 to 100 in November 2026](https://devforum.roblox.com/t/making-publishing-easier-our-vision-and-whats-coming/4865780); the documentation still says 250, so verify the live Creator Dashboard before planning launch.

Roblox says qualifying players do not need to spend in our game; its current definition includes account, playtime and recent platform-spend criteria. Monitor the dashboard rather than introducing purchases just to meet the threshold. Its [publishing guide](https://create.roblox.com/docs/production/publishing/publish-games-and-places) currently lists a refundable 1,000 Robux standard publishing fee as an option if the creator does not meet the two-month Plus or Premium subscription requirement. Refund details differ between official pages, so check current terms before spending. Roblox also documents an expedited review for a refundable 50,000 Robux fee, subject to its rules; this is an optional, costly alternative to investigate only if relevant, not a launch expense we are recommending.

For a future private playtest, Roblox documents an [early-tester preview](https://create.roblox.com/docs/production/publishing/publish-games-and-places) for up to 10 eligible friends before public release. Eligibility depends on the creator and tester accounts, ages and other restrictions. Inviting testers sends them an invite; no one has been invited. This preview is separate from eligibility for broad public access.

Before public launch, prepare a custom thumbnail that honestly shows the implemented game. Roblox currently says a default thumbnail alone makes a game ineligible for Home recommendation impressions, and mismatched or copied metadata can reduce visibility. Verify the current [discovery guidance](https://create.roblox.com/docs/discovery) at release; a thumbnail does not guarantee recommendations. This is a later publishing requirement, not an asset to create before the core game works.

If the game earns an audience, optional directly purchased cosmetics are a possible later business model. Avoid paid advantages in an escape intended to feel fair. Any eventual paid random rewards would need to comply with Roblox's [paid random items policy](https://create.roblox.com/docs/production/monetization/paid-random-items), including probability disclosures and per-player restrictions. No revenue, virality or timeline is guaranteed.

For alternatives, evidence, closest competitors, experimental variants, and detailed acceptance scenarios, see [the working research](roblox-game-research.md).
