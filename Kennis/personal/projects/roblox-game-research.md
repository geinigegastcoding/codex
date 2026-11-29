**Historical version:** This project has moved to Fortnite. See [the current Fortnite research](fortnite-game-research.md). Roblox-specific details below are retained as earlier research only.

# Roblox game research and concept development

Status: ongoing research, 14 November 2026, Amsterdam time. The objective is a distinctive, buildable Roblox game with a clear core loop and social appeal. Nothing here proves future popularity; concepts must be tested with players.

**Current position:** The working lead is a flood escape in which a rescued seed can be grown into a shared route or carried out as a collectible. This combines existing ideas, with close comparators including Grow a Obby!, Flood Escape 2, and Escape Tsunami to Grow Plants. The main unanswered question is whether the grow-or-save decision and growing action produce meaningful choices and cooperation. Earlier entries below document superseded directions; Candidate A was downgraded after a close competitor was found. No prototype or player test has been completed.

## Design constraints

- The user wants the strongest idea rather than a preferred theme, and intends to build the game together from scratch.
- A first-time player should understand the central action quickly, and the game should remain entertaining without a large live server.
- Prototype the distinctive interaction before adding collection systems, content volume or monetization.
- Assume a small team and mobile support until the user specifies otherwise. These are design assumptions, not confirmed requirements.

## Market observations

Snapshots are not stable rankings or causal evidence. Independent tracking sites can contain inaccuracies, so check the underlying experience when making decisions.

- A 1 November chart snapshot lists Steal An Egg, Brookhaven, Blox Fruits, Murder Mystery 2, Adopt Me and 99 Nights among the most played. Their commonalities are less useful than the range of motives they serve: ownership and collection, social roleplay, mastery, tension and cooperation. [Snapshot](https://kikomii.com/roblox/most-popular-roblox-games/)
- A filtered list of newer experiences includes DONT SPLASH and other recent breakouts; the list excludes some maturity categories and is not an overall ranking. [Method and snapshot](https://nigelstump.com/top/new-roblox-games/)
- Roblox says recommendations use per-user engagement signals and consider play days and playtime across D1, D2–7, and D8–28, with intentional co-play among other signals. It does not promise reach to any particular concept. [Discovery](https://create.roblox.com/docs/discovery), [2026 update](https://about.roblox.com/newsroom/2026/06/optimizing-discovery-great-games-reach-millions-players-roblox)

## Initial concept collision checks

- Rescue collectibles from a dangerous area, return to a personal habitat: very close to [Rescue Animals from Disasters](https://www.roblox.com/games/123439717324666/Rescue-Animals-from-Disasters) and [Surf and Rescue](https://allthings.how/surf-and-rescue-how-to-play-on-roblox-full-guide/). Rejected as a lead idea in that plain form.
- Players choose or create a hazard that the group survives: [Survive Your Ideas](https://bloxodes.com/wiki/survive-your-ideas) already does player-submitted words becoming stacked hazards. Do not present this as an original hook.
- Sneak past or collect sleeping creatures without waking them: close to [Don't Wake the Animals](https://www.roblox.com/games/102027933875853/Dont-Wake-the-Animals), [Don't Wake the Kitty](https://dontwakethekitty.wiki/guides/getting-started/), and other titles. Rejected as a lead idea in that plain form.
- Feed and grow a creature that threatens players: overlaps with [Parasite.exe: REBORN](https://www.roblox.com/games/116319882239815/Parasite-exe-REBORN). A distinct player decision and result would be required.

Searches cannot establish that an idea is unique. The aim is a compelling combination with a concrete, visible difference, then test it.

## What still needs work

A provisional lead and test plan are documented in the main design. The highest-value outstanding work is first-hand comparison with close competitors, then a playable slice and independent player tests of growing, fairness and repeat play. No players have tested this concept yet. The candidate entries below preserve historical reasoning and may contain mechanics since revised in the main design.

## Launch constraint discovered

The [current Roblox Kids and Select documentation](https://create.roblox.com/docs/production/publishing/kids-and-select) describes an initial age-checked 16+ trial and, for standard evaluation, 250 unique plays by qualifying highly engaged age-checked players within 60 days, plus a safety review. Broader publishing also has identity, 2FA, content-rating, and fee-or-subscription requirements. An expedited review is an option with a substantial refundable fee and conditions. None of this guarantees approval. The [publishing documentation](https://create.roblox.com/docs/production/publishing/publish-games-and-places) and Kids and Select page give different refund timing details, so recheck the current dashboard and terms before budgeting or spending. The practical implication is that the concept must appeal to players aged 16+ on its own; design for mobile and eventual younger audiences without relying on children as the initial audience.

## Additional ideas ruled out in their basic form

- A shared train that players build and defend overlaps heavily with [Build a Train to Survive](https://www.roblox.com/games/71869574506990/Build-A-Train-To-Survive) and [Dead Rails](https://bloxodes.com/wiki/dead-rails).
- A physical obstacle course that players build for one another already appears in [Party Chaos](https://www.roblox.com/games/86832525327994/Party-Chaos).
- A towering, wobbling stack of loot carried home is described by the creator of [Egg Stack Heist](https://note.com/jaden87/n/n961bc81b770d?hl=en) and other games. This is a mechanic to learn from, not a distinctive premise on its own.

## Another challenger checked: cooperate with your past self

A time-loop escape where a player's recorded past actions help them complete the next attempt has an appealing solo hook, but similar Roblox experiences already describe it. [Echo Runner](https://medal.tv/games/roblox/experiences/1aRJapqNG9R74E/echo-runner-bata-mobile) describes rewinding to a checkpoint while a clone repeats your steps; [Rewind Heist](https://medal.tv/games/roblox/experiences/1beajg4XRNOtIr/rewind-heist) describes replay ghosts helping with a heist. Reliable movement and action replay would also add a technical challenge. These are public descriptions, not hands-on comparisons; do not treat this basic pitch as a distinctive replacement for the current lead.
## Candidate A: Bad Idea Lab (working title)

**Pitch:** Build a ridiculous creature by choosing what it can do, release it, then work together to capture the thing you just made.

**What the player actually does:** In a compact lab, select a body and a behavioral attachment; watch the creature assemble; release it into an arena; dodge its attacks while luring it through an active trap; capture it and record the combination. Higher-risk choices are worth more if the capture succeeds. Play alone or with a small group; each run is short enough to retry immediately.

**Example:** Select a rolling body and a sticky trail. The creature charges, leaves a short-lived slowing trail, and turns the direct route to its trap into a hazard. A player baits the charge into the trap's marked zone, then triggers it during the creature's recovery. In co-op, one player can bait while the other operates the trap, but either action is possible alone.

**Why it deserves further investigation:** It brings creation, understandable consequences, social mishaps and a collectible record into one loop. The monster is identifiable as the result of a player choice. It could produce short, legible moments without relying on other players being online.

**Serious objections:** A pursuit alone may be repetitive; choices could be superficial skins; a round structure could make creation feel like a slow menu; control and AI quality could be expensive; and a custom creature editor could be too much work. These are hypotheses to disprove early. There are related creature-building and lab games, including [Create Your Monster](https://www.roblox.com/games/7142577313/Create-your-Monster) and [Parasite.exe](https://www.roblox.com/games/116319882239815/Parasite-exe-REBORN); a player also describes an older build-a-monster-and-survive game in [this thread](https://www.reddit.com/r/roblox/comments/12uw2iu). No claim of novelty or market gap is warranted yet.

**Smallest fun test:** One arena; one rolling creature; one sticky attachment; one trap; one player; a single button prompt and no saving, monetization, currencies, procedural generation or creature editor. Compare a normal roll against the sticky roll and observe whether each creates a different readable decision. Add a second player only after solo interaction is fun. This is a proposed experiment, not a test result.

**Disconfirming evidence:** Reject or rework the concept if people cannot see how their choice changed behavior, fail to connect their actions to capture, or play the second run only for the reward. Ask testers to describe the next creature they would make and why. Do not use numeric targets as proof with a handful of testers.

## Candidate B: fragile delivery relay

Carry a living, unstable parcel through shifting obstacles; its own behavior changes the route and creates cooperative handoffs. There is a strong immediate physical comedy hook, but ordinary carrying, rescue, and extraction games already occupy this space. Open question: can a small set of parcel behaviors create meaningful decisions rather than annoyance? Compare with Candidate A before investing.

## Candidate C: one-room disaster workshop

Players add devices to a shared room to complete a goal, but each device changes the next challenge. It offers visible causality and social negotiation. It risks becoming another build-to-survive game or a complicated building interface. Search and test for a more specific, intuitive action before advancing.

All three concepts are provisional design hypotheses; none has been built or player-tested.

## Candidate A: first-play experiment, version 1

The aim is not to validate the entire business or decide final values. It is to find out whether players can cause and read a threat they chose, and want to try again.

1. Spawn facing a transparent test chamber and a machine with a single large, visible lever. A premade creature is visible inside. The player can release it without reading a tutorial or waiting for others.
2. The creature rolls toward the player, clearly winds up, and charges on a straight line. A painted containment zone is visible on the ground. A short prompt asks the player to get the creature into the zone and trigger the trap. Both the tell and the zone are visible without relying on sound or color alone.
3. If the creature hits the player, it bumps them away; they can recover immediately. There is no irreversible loss. If the trap catches it, display the clear cause and effect, and immediately offer another test.
4. On the next test let the player choose between the plain creature and a creature with a sticky-trail attachment. Show both the visual attachment and its effect before confirming. Its trail makes the previous route riskier; it does not change the charge's tell. Let players remove the attachment before release.
5. Test the same scenario with two people. The trap must support a single player, so one player can bait and trigger it. A teammate may trigger it when ready, but cannot cancel or steal the result. Decide beforehand who selects the creature: initially a single host chooses; other players see the choice and join the test. Try alternating selection in a later test if host control is unpopular.

**Prototype questions:** Can a new player discover the lever and connect the zone to the trap? Is the charge avoidable on touch controls? Does the sticky trail make the player route differently? Is a second attempt interesting without a reward? Does a teammate make a recognizable contribution without mandatory voice or requiring simultaneous precision? Is it clear who decides what to test?

**Observable signals:** time to release, time to first capture, number of captures and retries, each selected variant, unassisted explanation of how the trap works, and which moment made the player smile or quit. Ask open questions after observation; do not call planned tests completed. Record device and solo/co-op separately. With a tiny sample, inspect behavior rather than treat percentages as reliable.

**Cut or revise:** If the clean creature is not enjoyable after a few tests, change the chase/trap interaction first. If sticky merely feels like a penalty rather than a new choice, redesign it before adding more parts. If cooperation is only duplicated solo play, try an optional nonessential assist action; do not force a second player. Only after both solo and co-op tests work should we add persistent collection, an economy, art production or a launch schedule.

**Platform notes:** Roblox says most sessions are mobile, so touch input and readability are core requirements, not final polish ([mobile input](https://create.roblox.com/docs/input/mobile)). Its [onboarding guide](https://create.roblox.com/docs/production/game-design/onboarding) and [analytics guide](https://create.roblox.com/docs/production/analytics) support observing the first session and return behavior. Defer monetization until there is evidence of a fun loop. Direct cosmetic purchases are an initial option; if paid randomness is ever considered, Roblox requires disclosed odds and applicable per-player restrictions ([policy](https://create.roblox.com/docs/production/monetization/paid-random-items)).

## Design review: why the lab idea could fail

The current lead is provisional, not chosen by market data. Its nearest strategic competitor is not only a monster game: [Survive Your Ideas](https://allthings.how/survive-your-ideas-starter-guide-how-writer-turns-and-hazards-work/) also makes players cause their own threats. Our proposed difference would have to be observable: the same creature is assembled from visible parts, exhibits the selected behaviors, and is actively lured into a trap rather than simply avoided until the round ends. If this does not create a substantially different decision, we should discard it.

- **Why create a harder enemy?** At the moment the answer is weak. Proposed framing: players are testers trying to earn a lab safety certification for each combination. A harder option can unlock a new test assignment, but never makes a weak core interaction fun. Test whether players choose the risky attachment *before* introducing rewards.
- **Why capture an animal we just made?** The mood should be goofy and humane: it is an unruly toy/robot that escaped its test rig, and capture means safely switching it off. Avoid cruel framing and character designs.
- **What prevents button mashing?** The trap only works when the toy is in its visible capture zone; the player must recognize a telegraphed charge and position for it. Waiting safely should not be a winning strategy: the trap cannot be reached or triggered from a permanent safe zone.
- **What happens when a player fails?** A missed trap resets after a short, visible cooldown; a collision knocks the player back but does not remove their controls for long. If a toy gets stuck, use a clearly communicated reset back to its test position. No permanent loss for a prototype failure.
- **How do we keep the round from dragging?** Have a generous safety timeout that returns the player to the console with a retry option, and record timeouts. Exact seconds are tuning variables. Instant replay is more valuable than a punishment timer.
- **Who owns a co-op result?** All participating players receive the test completion. No leader gets exclusive progress, and someone joining partway through should be told whether they will be credited before entering.
- **How do we prevent grief?** Start with no friendly fire, no theft, no collision-based blocking, and no ability to restart somebody else's test. Limit each session to one active test and make the session host explicit. Joining, leaving, and the host leaving must have defined behavior in implementation.
- **How do we prevent complexity snowballing?** A first test can be implemented with one deterministic creature and a single positional trap. No physics-heavy construction, custom text inputs, procedural creature generation, trading, PvP, premium boosts, or live event system are needed to validate the central fun.

## Comparison to keep honest

| Criteria | A: build and recapture | B: living parcel | C: changing room |
|---|---|---|---|
| Immediate visible action | Release and lure toy | Carry and deliver parcel | Place a device and use it |
| Distinct promise | You choose the threat that pursues you | Your cargo changes the journey | Your earlier choices reshape the next challenge |
| Solo viability | Plausible; trap timing must work alone | Plausible; interaction must work on touch | Plausible; may become a puzzle |
| Social moment | Bait and trigger together | Clear path or take a handoff | Negotiate changes to shared space |
| Build risk | AI and readable capture logic | Carry controls and collision/network behavior | Placement UX and combinatorial interactions |
| Main objection | Similar to other player-created-threat games; chase could get dull | Similar to existing rescue/delivery games; fragile cargo may frustrate | Closest to generic build/survive without a sharper premise |
| Original status at comparison time | Early lead, subsequently downgraded | Challenger, needs sharper hook | Hold until one-sentence hook improves |

This is a reasoning aid, not a statistical ranking. We have not played these prototypes or observed an audience.

## Prototype interaction revision: pre-arm the trap

Reviewing the initial test revealed a solo-play problem: if the creature races through the capture zone while the player must simultaneously reach a separate button, the timing could be impossible or unfair. Change the interaction: the player can arm the trap *before* the creature arrives. A clearly visible timed window then captures the creature when it crosses the zone. After a missed activation, the trap visibly resets; exact duration and cooldown need actual tuning. The central decision is when to arm it and where to stand to bait the telegraphed charge. All timing windows, lane widths, and safe recovery times must be measured on phone and PC before deciding difficulty.

**Player-readable causality:** preview the attachment and describe the effect plainly, show the creature using it, show the temporary hazard on the ground, then let the player change their route. Do not rely on a random rare roll to deliver the distinctive interaction. One attachment must change a real decision, not just a number or the appearance.

**Anti-optimal-play check:** If standing beside the trap and pressing its button every cooldown wins every test with no meaningful threat, the loop has collapsed. Try layouts and timing that require positioning without making the trap unreliable. If players must perform awkward camera gymnastics or twitch timing on mobile to win, change the layout and timing, not simply the tutorial. If the second player only watches, allow them to bait or arm, with equal credit; compare this to solo play before inventing dedicated roles.

**World fiction:** candidate tone is mischievous toy testing, not harming living pets. The capture puts the runaway toy to sleep and returns it to the machine. The tone and final name remain open.

## Important competitor discovered: reassess Candidate A

[Build a Boss and Slay It](https://newgame.co.jp/metaverse/en/roblox/126855185188044/build-a-boss-and-slay-it/) describes almost the same headline loop: build a boss with a team, wake it, and defeat it, with solo and co-op support. Its described combat is different from the proposed nonviolent toy-luring interaction, but we cannot treat the build-your-own-enemy premise as distinctive. Its reported snapshot is small, which proves neither market demand nor lack of demand. I have not played it directly. Downgrade Candidate A until a meaningfully different hook can be stated and tested; do not select it just because the capture replaces fighting.

## Candidate D: Grow Your Escape (historical draft; see main design for current rules)

**Pitch:** The flood is rising. Plant strange plants to grow your own route to safety, and help other players climb what you grow.

**Core action:** Each player starts with two quick-growing seeds. At a marked planting socket, select one seed and a climbable plant sprouts within a second. Climb it to a ledge, collect another seed, choose the next planting socket, and keep moving toward a visible exit as the water rises. Another player can use your plant without spending their own seed. The challenge is choosing the next useful route and moving through it, rather than waiting for plants to mature.

**Prototype plant choices:** a vine gives a predictable vertical route; a broad leaf gives a short horizontal crossing. Both use pre-authored sockets so planting works on touch and cannot block the exit. The first experiment should contain one vine and one gap; introduce the second plant only if a single plant is readable and enjoyable. Place collectibles where they encourage an optional, visible risk, rather than random hidden grinding.

**Why this might be stronger than A:** Growing a route is visible from the first interaction, can produce spontaneous helping without voice chat, and combines platforming with player-created geography. The smallest version needs a rising plane, a short map, fixed growth animations and ordinary character movement instead of creature AI. It is still a hypothesis: the action must create more agency than choosing the only available socket, or it is just a themed obby.

**Constraints and risks:** Ability to use teammates' plants may make seed decisions irrelevant; conversely, shared limited seeds may let strangers block everyone. Avoid building the prototype around a shared pool, place duplicate viable routes, and retain a no-purchase recovery route or fast retry. Avoid precision planting and narrow leaves on mobile. Let late joiners enter an accessible stage or start their own run rather than wait through a long round. Do not promise procedural or persistent growing until the basic mechanic works.

**Known precedents:** [Grow Home](https://en.wikipedia.org/wiki/Grow_Home) uses grown plants as traversal; the Roblox project [tree-growing obby prototype](https://www.reddit.com/r/RobloxPlaytesting/comments/1x9i8zt/looking_for_playtesters_grow_a_massive_tree_to/) describes growing and climbing a tree, while [Flood Escape 2](https://www.roblox.com/games/738339342/Flood-Escape-2) established rising-water escape. These show substantial adjacent ideas, so this is a recombination and no claim of uniqueness or commercial validation. Search results cannot establish that no closer Roblox game exists.

**Specific tests:** Observe whether players naturally plant, climb, understand rising water, and identify an alternate route. Watch whether they choose plant placement for a reason, help one another without prompting, and deliberately retry. Compare one-player and two-player sessions. Check whether there is a viable route with every player down to zero seeds, and whether a player can enter at any reasonable time without getting stranded. If there is no meaningful choice, consider a fixed obby instead; if the fixed obby is equally fun, the gardening layer is unnecessary.

## Candidate D: design challenge and revised prototype

The closest player-created example found so far is the [tree-growing obby project](https://www.reddit.com/r/RobloxPlaytesting/comments/1x9i8zt/looking_for_playtesters_grow_a_massive_tree_to/): players plant a seed, carry the resulting log up their tree and place it, and other players can climb their trees. Separately, the existing game [Grow Your Way Out](https://franopx.itch.io/grow-your-way-out) grows bushes into platforms; do not use that exact title. The proposed rising flood and in-run seed placement appear different in the descriptions, but we have not performed hands-on competitor comparisons.

**One meaningful choice to test:** At the first branch, one socket can grow either a vine up to a safe but longer route or a leaf across to an exposed shortcut with a collectible. The same seed count can reach the exit via either route. The flood makes the shortcut more tempting when the player has delayed, but it should never require perfect jumps. The choice needs to be legible from the ground, without memorizing a menu. The second seed is available later; do not soft-lock the player if it is spent on the first socket. Show the resulting shape before confirming and never charge for an invalid placement.

**Joining and cooperation:** In a small test, a player can climb a teammate's sprout, but each player's run-critical seed supply is independent. If two players reach the choice together, either can create a route for the other; both are credited for reaching the finish and optional group rewards must not penalize solo players. To prevent false social validation, observe whether players actually help or simply share a shortcut. Exact server and matchmaking architecture is unresolved; avoid promising seamless late joins before a prototype demonstrates them.

**Failure:** Touching the water returns the player to the most recent safe ledge with a short recovery buffer and enough seeds to continue; already earned permanent items are not lost. If water has already overtaken that checkpoint, restart the run with a clear explanation rather than spawning into unavoidable damage. A timed run must end naturally and restart immediately on demand. Verify these states rather than relying on the idea that players will always keep up.

**First minute:** Player spawns on a dry ledge facing a glowing soil patch and an obvious high ledge. A single prompt grows a vine and shows it reaching the ledge. The water begins to rise after the player understands the action, with a fallback automatic start for inactivity. The player climbs, sees the shortcut choice and makes it. An optional second player can climb the same plant. This is a proposed sequence, not an observed session.

**Kill criteria:** If people just place every plant at every socket, positioning never matters, co-play changes nothing, or it feels slower than a normal obby, do not pad with more seed rarities or idle income. Revise or abandon the concept. Only add persistent gardens if players first enjoy repeated escapes without them.


## Candidate D: complete loop hypothesis

### The play loop

1. Begin a short escape on a partially flooded overgrown structure. Each player starts with the same core tools.
2. Spend a renewable run seed at a marked socket. Its chosen plant grows into a physical route other people can also use.
3. Choose between a safer longer route and an exposed shortcut with a visible collectible. Reach checkpoints, replenish run seeds, and climb toward the exit while the water rises.
4. Finish or retry; show the path taken and the collectibles obtained. If the run fails, keep previously secured account progress, then offer an immediate retry.
5. Later, if testing justifies a progression layer, add a small personal greenhouse in the safe hub. Discoveries from successful play can become decorative specimens; functional seed choices should be clearly explained and available without paid advantages. The greenhouse is optional until the escape is fun by itself.

### Why return? Three distinct motivations to test

- **Mastery:** take the optional shortcut with fewer mistakes, improve at a familiar map, or try another route. A fast time is optional, not the only definition of success.
- **Discovery:** identify new route possibilities from a small number of clearly differentiated plant effects and handcrafted layouts. Novelty must come from interaction, not merely rarity labels.
- **Social stories:** grow a route a friend uses, recover together after a mistake, or choose different paths and meet at the next ledge. A successful cooperative run should be easy to describe afterward.

No claim that these will sustain retention until players have returned voluntarily. Do not add streaks, time-gated stock or passive rewards merely to manufacture a reason to reopen the game.

### Inventory and fairness rules for a first multiplayer implementation

- Each player has their own current run seeds and checkpoint state. One person cannot spend another's inventory.
- A planted route is usable by everyone. Planting should add a route rather than remove an existing one, so a stranger cannot strand others by replacing their path. If two choices share a socket, the prototype must either support both without obstructive overlap or offer separate adjacent sockets; do not assume a single-owner socket is fair.
- Resetting, abandoning or failing one player must not destroy another player's route. Limit active objects per session and clean them up only when the run ends or they are no longer needed.
- Checkpoints grant enough free run seeds to guarantee a route onward. If the water is above the checkpoint, restart the run in safety, not an immediate damage loop. Session rewards apply once per player and run; a disconnect should never delete previously saved progress.
- Keep co-op optional, with no bonus that makes solo play materially inferior. Give all eligible finishers credit; collectible ownership is individual unless a later test finds a clearer, fair shared system.
- Route geometry, plant placement, touch controls and interruption behavior are unverified. Treat all these rules as implementation acceptance criteria, not established facts.

### First short-form pitch to test

“Grow a path above the flood. Take the shortcut, or grow a safer route for you and your friends.”

This is a testable statement, not an advertisement or a promise of virality. Ask players to explain what they expect and whether they would want to try it before producing any marketing assets.

## Candidate D: resolve the first design contradictions

### A meaningful but fair fork

At the first real decision, both routes must be visible and reachable before committing. The vine goes upward to a wider, slower path; the leaf crosses a shorter, narrower gap with an optional specimen. Each costs exactly one run seed. Replenish at the next checkpoint regardless of which route was taken. The safe route must remain traversable at the intended entry time with a comfortable buffer before the water reaches it; the fast route offers extra reward or time savings in exchange for a clear movement challenge. If the slow path is always drowned before a competent beginner can finish it, it isn't a real choice. If the fast path is always safer and more rewarding, revise the layout.

**Design tuning check:** For each stage, measure water-arrival time at the next safe ledge and compare it to observed slow-route traversal time for new touch players, including plant selection and recovery. Set a generous margin from observed runs rather than assuming a walk speed is sufficient. This is a design check to perform after the game exists, not a measurement already made.

### Joining an ongoing group

The earlier idea of waiting for an inactive player to start the flood conflicts with a group whose flood is already running. Limit that pause to a brand-new solo or newly created group run. A late joiner cannot pause other players; they enter at an available safe checkpoint with their own run seeds and a clear indication of the current goal. If no safe checkpoint exists, offer a new run or spectator entry and an immediate next run, rather than trapping them in a flooded spawn. The exact group creation and joining experience still needs a tested implementation.

### Testable state transitions

- On valid placement, spend one seed exactly once, create a usable plant, and make it available to the other players. Invalid, duplicate or out-of-range requests spend nothing.
- At a checkpoint, save the checkpoint for that run and restore the seed allowance exactly once for that visit; revisiting cannot generate unlimited account rewards.
- When touched by water, respawn on a checkpoint only if that point remains safe; otherwise restart or join a safe new run. No respawn loop.
- A player's disconnect does not remove routes another player still needs. When the run ends, temporary plants are cleaned up; previously awarded progress remains.
- A successful finish awards the player once even if the finish trigger fires repeatedly. Joining and leaving mid-run have explicit eligibility rules.

These are proposed rules, not a finished technical implementation. The priority is that the player always sees why a choice worked or failed.

## Planned player research and decision gates

This is a plan, not a report of completed testing. Do not spend money, recruit, or contact anyone without a separate authorized action.

### Gate 1: can people understand the promise?

Describe each of the lab and flood concepts in one sentence, with wording of similar length and no pictures or leading claims. Ask a small set of Roblox players aged 16+ to explain what they expect to do and which they would choose with a friend. Rotate the presentation order. Record confusion as well as preference. This is a quick filter; a short pitch preference does not establish fun, demand or retention.

### Gate 2: does the plant add anything?

When implementation begins, build two small versions of the same route: A uses the growing-seed choice; B uses ordinary fixed platforms or switches. Keep the flood, layout, timing, rewards and controls as comparable as possible. With a small, balanced group of new testers on phone and PC, alternate which version they play first. Watch without coaching, then ask which one they would replay and what choice they remember. A handful of participants can expose obvious problems, not establish statistical significance; their comparisons and the raw observations matter more than a headline percentage.

Capture: first interaction and completion times; each route selected; water hits and restarts; where players stop or get stuck; whether plants planted by one person are used by another; whether either player voluntarily helps; whether the player asks to replay. Record platform and first-play status. Get explicit consent for any recordings and use notes instead if declined.

If ordinary platforms are as enjoyable and understandable, change or remove the plant mechanic. If mobile testers repeatedly cannot place or climb plants, fix those controls before adding content. If players do not notice each other's routes, test a clear optional save or assist opportunity rather than making teamwork mandatory.

### Gate 3: will people come back?

After the interaction works, add just enough variety for a meaningful second session. Track new-user cohorts for D1 and D7, completed first runs, voluntary second runs, co-play sessions and session time using Roblox's [analytics](https://create.roblox.com/docs/production/analytics/retention) and [event types](https://create.roblox.com/docs/production/analytics/event-types). Track in-game outcomes after success, not button clicks as if they were successes. Report sample sizes, acquisition source and device; do not interpret small cohorts as reliable or treat longer playtime as proof of enjoyment. Compare versions only after the same kind of audience can reach them.

### Gate 4: can a small team operate it?

Before expanding scope, validate the first-session mobile frame rate, join/leave, concurrent planting, checkpoints, flood catch-up, and no duplicate awards or irreversible loss. A single well-tested map beats a large set of untested maps. Actual implementation estimates depend on the team's skills and the outcomes of these checks.

### Closer plant-path competitor

[Grow a Obby!](https://www.roblox.com/games/132408124067006/Grow-a-Obby) explicitly describes two players using plant power to grow paths and beat parkour stages. This is much closer to Candidate D than a generic farming game. The proposed flood, optional solo play, route choice and temporary plants may distinguish the play experience, but they do not make plant-grown co-op paths original. The page describes the premise only; we have not played it, and its current activity cannot be inferred from a cached page. Reassess whether the flood changes the game enough to merit pursuing this concept, and keep exploring other options.

## Positioning and release design if Candidate D survives testing

**Audience assumption:** Target an accessible co-op platforming game that players 16+ would enjoy immediately; broader access can follow if current Roblox publishing requirements and reviews are met. An inviting art direction does not imply a particular maturity rating or eligibility. Test on real mobile hardware and PC, and do not rely on in-game voice or chat to communicate the objective.

**One-screen promise:** Show a real player-grown path and the rising water in the actual game. The description and any eventual thumbnail must accurately show available gameplay. A flood alone is not a unique feature, and growing co-op paths is also present in [Grow a Obby!](https://www.roblox.com/games/132408124067006/Grow-a-Obby); do not use inaccurate originality claims. This note is a positioning requirement, not a request to produce a mock-up.

**Potential early audience:** players who enjoy co-op parkour, survival escapes, and expressive building. Reach first testers through the owner's existing network or other permitted channels when authorized; no unsolicited messages have been sent. Avoid assuming that a younger-targeted loop can bootstrap itself before younger users have access.

**Monetization later:** Start with no paid advantages in the core escape. If players enjoy the game and show interest, test directly purchased, clearly described optional cosmetics such as character effects or greenhouse decorations; do not sell shorter recovery, faster flood immunity, or forced teammate interference. These are possibilities, not finalized prices or guarantees of revenue. Paid randomness would require its own eligibility and probability handling under the [Roblox policy](https://create.roblox.com/docs/production/monetization/paid-random-items); we can avoid that complexity in the initial release. Respect regional pricing and platform terms if a shop is added.

**Do not infer the game will go viral:** Roblox describes long-term engagement, co-play, satisfaction and other signals as relevant to discovery, but no public source establishes that this concept will achieve them. [Official discovery guidance](https://create.roblox.com/docs/discovery) is an input to testing, not a performance forecast.

## Interaction variants worth comparing

The first design uses fixed planting sockets because that is easy to teach and test, but there is a serious risk that it feels like an ordinary button-controlled obby. Compare these only after a minimal playable baseline exists:

1. **Socket choice:** approach a soil patch and select a visible vine or leaf. Low control burden and predictable map design; limited creative expression.
2. **Grow-and-ride:** stand on a large seed and activate it to ride a sprout upward before jumping off. Stronger visible fantasy, but moving players on moving geometry must work reliably on mobile and across network latency. A static vine remains the fallback.
3. **Bounded placement:** choose among a few previewed positions on a soil strip, allowing players to create alternate routes. Greater agency, but more controls, more level exploits, and more opportunities to block a teammate. Do not build a full free-form editor for the first experiment.

For each version ask: can players explain where the route came from, use it without an instruction wall, and choose an action that changes their outcome? Compare replay desire and unintended failure modes. A visually impressive growth animation is not evidence of a good interaction.

Roblox supports proximity prompts across touch, keyboard and gamepad ([documentation](https://create.roblox.com/docs/ui/proximity-prompts)); they are a candidate for testing rather than a guarantee that adjacent prompts will be clear. Roblox's [network-ownership guidance](https://create.roblox.com/docs/physics/network-ownership) explains why physics and client authority need special care. For an initial prototype prefer predictable static end positions and validate successful placements on the server; test moving surfaces before making them the core promise.

## Variant to test: plants affect the flood

A possible stronger hook is that each successfully planted seed temporarily changes the water, so the grow action and the disaster are connected rather than separate systems. For example, a plant might absorb water and briefly slow the rising flood for everyone. A clearly shown limited allowance prevents planting the same patch repeatedly to stop the timer. This could make a late rescue feel like a genuine shared contribution while preserving solo play.

The competing version is that growing raises the flood, making every plant a costly choice. That has a clear cause-and-effect hook but creates a strong griefing and free-riding risk: a stranger can make the game harder for everyone, and helping may feel punished. Do not adopt it without a bounded prototype that demonstrates fairness. Neither behavior should be added just to make the pitch sound novel; compare both with the simple flood and reject whichever does not make moment-to-moment decisions clearer and more enjoyable.

## What to learn from reference games, without copying their loops

- [Grow a Garden](https://www.roblox.com/games/126884695634066/Grow-a-Garden) makes a player's choices visible through a personal collection and plants that grow. Its appeal includes an unhurried pace and offline growth. The flood concept borrows a visible growth action, not that relaxed pacing; we cannot assume it will attract the same audience.
- [Flood Escape 2](https://www.roblox.com/games/738339342/Flood-Escape-2) uses a rising hazard, traversal, and teammates operating switches. The prospective difference is that a player's chosen plant creates or changes traversable geometry. If that turns out to be only a different-looking switch, we have not differentiated the loop.
- [Grow a Obby!](https://www.roblox.com/games/132408124067006/Grow-a-Obby) already advertises plant-powered cooperative paths. The prospective flood adds time pressure and replay choices, but this remains a close neighbor. Investigate its actual play before deciding how close, and credit it as a comparator rather than claiming an invented genre.
- Roblox describes [99 Nights in the Forest](https://about.roblox.com/newsroom/2026/09/2026-roblox-innovation-awards) as camp building, gathering, rescuing and survival. Its persistent group goal offers a useful lesson in players having multiple ways to contribute; copying the entire content scope would be unsuitable for a first prototype.
- [DONT SPLASH](https://www.roblox.com/games/92747855551719/DONT-SPLASH-Play-as-the-MONSTER) is a similarly named listing describing an unusually legible rule: splashing reveals the player to a listening monster. It is not established here that this listing is the top-charted game rather than a similarly named experience. The design lesson is that an audience can quickly understand a visible cause and consequence; our prototype needs the same clarity, including visual cues for players without sound.

This comparison is descriptive and based on publicly available pages, not first-hand play. It cannot explain why any game succeeded.

## Playable-slice acceptance scenarios (not yet implemented)

These scenarios turn the design into checks we can run later. They do not assert that any work has been built.

| Situation | Player-observable expected result |
|---|---|
| New player starts alone | They can grow the first plant, climb it and identify the next objective without a purchase or another player. |
| A first-time player follows an already-grown vine | They receive a brief shared-route cue and can continue without spending a seed for an existing plant; a later usable planting spot remains understandable. |
| A player revisits their already-claimed specimen | They cannot claim a second copy during that round, even after spending it or recovering. Another player who has not claimed theirs still can. |
| Two valid options at a fork | The basic route consumes a basic run seed; the shortcut consumes the grower's specimen. Each creates the described route, and the basic route remains viable when the specimen is saved. |
| Player tries an invalid or too-distant spot | No plant appears and no seed disappears; the player receives understandable feedback. |
| Two players plant near the same fork | Their choices both remain usable without one overwriting the other or charging twice for one successful action. |
| A player who grew a route leaves | The remaining player can still use it until the shared run is over. |
| Someone reaches a checkpoint | Their basic run seed restores up to the cap of one. Re-entering cannot raise the cap, duplicate account rewards, or create unlimited plants. |
| Player falls into water below a safe checkpoint | They return to safety with enough run seeds to continue and a clear recovery cue. |
| Flood has passed the checkpoint | The game does not repeatedly respawn the player in water; the failed player can leave or wait for the next group run without resetting teammates. Solo players can immediately retry. |
| Last active participant finishes, fails or leaves | The current round can end; spectators and next-round waiters cannot keep it open, and a departing grower does not remove a route while others still need it. |
| Late player joins an active run | They start at an eligible safe entry and see the current goal; they cannot pause or restart the others' run. If no safe entry exists, the UI clearly offers the next run. |
| Finish is touched more than once or the network retries | Only one finish award is recorded; the player does not lose the award if the same request repeats. |
| Saved collection cannot load | The player sees that it is unavailable; no empty default is written over the previously saved garden. |
| Player loses connection while a reward is being saved | Previously saved progress remains intact, and uncertain saving is surfaced rather than shown as a confirmed award. Reconnection does not grant duplicate rewards. |
| A test runs on a phone | Prompts are reachable, readable, and not obscured by movement controls. Players can act without an external keyboard, voice, or precise camera aiming. |

The timer is a tuning parameter. During playtests, measure new-player time to each safe ledge and water-arrival time, including retries, instead of hard-coding a desired difficulty before any observation. Performance, input latency and network conditions can change the outcome; test the actual target devices.

## Small timing thought experiment

I checked a deliberately simplified timing model, not Roblox gameplay. Assume water makes the fork's exit unusable at 30 seconds, the longer route takes 18 seconds, and the shortcut takes 9 seconds; the clock starts on entering the fork. At a 0-second decision delay, both routes finish in time. At 12 seconds, the longer route arrives exactly as the water reaches the exit and is treated as unsafe, while the shortcut still succeeds. At 23 seconds, neither route succeeds. A short Python check confirmed these arithmetic outcomes.

The model illustrates why the choice could be relevant, but also where it becomes unfair: a player who needs 23 seconds to read and select has no good option. Real water intersects a 3D path continuously, player movement varies, and latency and recovery matter; this model ignores all of them. Do not use the numbers as game settings. In actual tests, ensure first-time players have enough time to understand and select a route, measure when water reaches each vulnerable segment, and present a clear recovery when both routes are no longer viable.

## Older-player launch reality

Roblox's [April 2026 announcement](https://about.roblox.com/en-au/newsroom/2026/04/roblox-fuels-high-fidelity-games-over-18-players-increases-qualifying-devex-rate-42) reported growth in its US 18–34 audience and said it sees demand for deeper play and distinctive visuals. This is a platform-wide statement about a particular geography, not evidence that our concept appeals to that audience or qualifies for any incentive. It reinforces testing the seed trade-off with actual age-eligible players rather than assuming cheerful plants alone will attract them.

The design's meaningful decision is therefore not a stack of idle multipliers: a player decides whether to use an unbanked find for a shared shortcut or bring it out. Both outcomes should feel defensible. Deepening the decision must not require difficult jumps, a costly content pipeline, or exploitation of a child audience.

## Further neighboring concepts

The developer of [Grow a Garden Flooded!](https://www.reddit.com/r/robloxgamedev/comments/1l982jm/reddit_hated_the_game_i_made_so_i_made_it_way/) described a game using seed packs as checkpoint teleporters, collectable fruit, and a tsunami timer. This is another overlap with the botanical-flood theme; the post does not establish whether the game has the proposed grow-or-save resource choice or plant-created routes. [Escape a Garden](https://newgame.co.jp/metaverse/en/roblox/133356782383463/escape-a-garden/guide/) has also been described as garden collection plus escape, but that page timed out when opened, so treat its exact mechanics as unverified. Direct comparisons in Roblox are still outstanding.

### Eligibility update and source conflict

The official [Kids and Select documentation](https://create.roblox.com/docs/production/publishing/kids-and-select) currently says 250 qualifying players, whereas Roblox's [September announcement](https://devforum.roblox.com/t/making-publishing-easier-our-vision-and-whats-coming/4865780) scheduled a reduction from 250 to 100 for November 2026. The announcement is visible in web search indexing, but the forum page did not open directly in the research tool. As of this research, do not assume the reduction has rolled out: confirm the actual requirement in the Creator Dashboard before launch. Refund timing also differs between the two Roblox documentation pages already linked above.

## Simultaneous planting rule: model check

A small Python thought experiment enumerated both orderings of two players trying to grow the same shared lily shortcut. Under the proposed atomic rule, the first accepted action consumes one seed and opens one route; the other receives an already-open result and keeps their seed. Both A-then-B and B-then-A satisfied that invariant in the model. This does not test Roblox networking or implementation; real concurrent requests, duplicate delivery and client feedback still need tests after code exists.

## The grow-or-save decision: competing reward designs

The current version asks the player to give up a display specimen to create a shortcut for everyone. This gives the choice a real cost, but it may discourage generosity and make the longer route the obvious choice when there is plenty of time. A friend keeping their own specimen while the grower gives theirs up may feel unfair. We have no player evidence that the trade-off is enjoyable.

Compare these variants with the same level and hazard, using actual observable rewards and asking what players expected before showing the result:

1. **Current: spend the find.** Grow for a shared shortcut and record the discovery on escape, or carry the find out to receive the garden specimen. Clearest tension; strongest risk that helping feels punished.
2. **Take a cutting:** Growing the specimen creates a bridge and leaves a visible cutting that can be carried out. Carrying the intact seed earns a different, explicitly described cosmetic form, not a stronger ability. This avoids a complete collection loss for helpers but may make both routes feel equivalent. The cutting must be actual testable content, not a promised future reward.
3. **No collection trade-off:** The player always keeps the discovery on a successful escape, and instead chooses where or when to grow it. This eliminates the social penalty and tests whether the route itself is enjoyable; it also removes the title idea's strongest immediate dilemma. Avoid adding a currency to manufacture a cost.

Test first with solo players who can see both routes, then with pairs who can see one another's actions. Ask each player independently whether the choice was clear, fair and worth making, and whether they would choose differently on a retry. Observe whether both players wait for the other to spend a specimen, whether the basic route remains understandable during that delay, whether the bridge actually changes the outcome, and whether the grower understands their reward. Small tests diagnose problems; they cannot establish which variant will retain a market. If the route is only a decorated switch, or if the cost makes help feel bad, prefer a simpler working rule or reconsider the entire concept.

A prototype with no persistent collection must say the reward lasts for the test session. It can test whether players understand and care about an immediately visible result; it cannot establish whether a permanent greenhouse motivates return visits. Test genuine persistence later before claiming to have tested long-term progression.

## Shared-session scope

Immediate retry is essential for solo learning. In a group, one player's failure or early finish must not reset the active route or water for other players. The minimum group version can let the player spectate or leave and join the next group attempt. Independent immediate restart would require a separate isolated run and is a possible future convenience, not a prerequisite for the first prototype. Do not imply that a single shared map simultaneously supports different flood timers without designing and testing the isolation.

## Benchmark and friend-joining cautions

[GameAnalytics' 2026 Roblox benchmark](https://www.gameanalytics.com/cn/reports/2026-roblox-report) is based on more than 500 titles that reached at least one million monthly active users during its study period. Its reported distributions describe selected, established games, not the performance of a typical launch. Do not use their median as a launch requirement or present it as evidence that our first version will succeed. For early playtests, record what players actually do and say, with participant counts; once there is sufficient traffic, compare similarly sourced new-player cohorts over time and review Roblox's [retention dashboard](https://create.roblox.com/docs/production/analytics/retention).

Roblox says its [default matchmaking](https://create.roblox.com/docs/matchmaking/scoring) strongly prefers eligible servers containing a friend. This helps with discovery but is not a guarantee that a friend can enter an active run: a server may be full, unavailable, or no longer safe to join. Clearly distinguish joining a server from joining its active round, and show the next-run option when joining late is not safe. Do not create a complex custom party or matchmaking system in the first playable slice. If we later add separate rounds or early independent restarts, Roblox documents [reserved servers](https://create.roblox.com/docs/projects/teleport-private-servers), but their player experience and failures require hands-on verification before promising the feature. Roblox now supports [TeleportAsync tests in Studio](https://create.roblox.com/docs/projects/teleport), although its documented test behavior differs from production for some private-server IDs and VIP teleports.

Roblox's [2025 search review](https://about.roblox.com/newsroom/2025/12/roblox-replay-decoded-search-style) reports interest across roleplay, simulation, horror, survival, sports and other genres. This historical search data supports evaluating several directions rather than treating one hit's genre as a formula; it does not establish demand for our specific combination in late 2026.

## A closer water-and-garden neighbor

A third-party listing for [Escape Tsunami to Grow Plants](https://medal.tv/games/roblox/experiences/1b95beRVTRcUfZ/escape-tsunami-to-grow-plants) describes running into a danger zone to grab plants, dodging repeated waves, then bringing the plants to a base to grow and sell them. It overlaps our flood, rescue and garden framing. Its listing does not describe plants growing into escape routes or a grow-versus-carry choice, but absence from a listing is not proof the feature is missing. We have not played it or checked its player count. The stronger reason to test our concept is the route-changing interaction, not a claim that plant collection plus water escape is new.

A developer also describes a game in which players [grow a large tree and climb the obby they create](https://www.reddit.com/r/robloxgamedev/comments/1x9hg5v/looking_for_playtesters_grow_a_massive_tree_to/). That is additional evidence that plant-created climbing routes are not a fresh premise by themselves. The post describes a different progression and does not establish whether it has our proposed hazard or trade-off; direct play remains outstanding.

## Two-player reward stress test

This is a thought experiment, not a player test. Assume both players pick up their own lily, reach the fork in time to use either route, and escape successfully. They know that a grown bridge is shared.

| Player A | Player B | Shared result | Individual collection outcome |
|---|---|---|---|
| Grow | Carry | Bridge opens | A gets the book entry; B gets the book entry and a display plant. |
| Carry | Grow | Bridge opens | A gets the book entry and a display plant; B gets the book entry. |
| Grow | Grow at nearly the same time | One request opens the bridge; the other reports it already open and keeps its seed | The grower gets the book entry; the other player can carry their seed for a display plant. |
| Carry | Carry | Neither opens the bridge; both take the basic route | Each gets the book entry and a display plant, if both escape. |

The consequence is asymmetric: the group receives a faster route, but the grower gives up the display plant while the other player can keep theirs. It may produce a satisfying rescue or feel like a tax on helping. If the basic route is safe, both may simply carry; if it is too difficult, one may feel forced to sacrifice their find. The table makes the trade-off visible but does not show how real people will value it.

Compare the current outcome with the cutting alternative using the same map and visible rewards. Ask both players independently whether they understood the outcome and whether the contribution felt fair; observe whether they volunteer or wait for each other. If generosity feels punished, prefer a version that rewards both outcomes over adding another currency. If both versions make one action obviously best, revisit the shortcut or the underlying premise.
## Repeat-run incentive check

Consider a solo player who has already recorded the lily. Suppose their only valued persistent outcome from this run is adding another lily to the greenhouse, and there is no other unbanked reward. Under the current rule, growing the specimen gives no additional lily even on a successful escape. Carrying it gives a lily if the player succeeds. Under those narrow assumptions, growing cannot produce a better persistent collection outcome: it may produce a fun escape, but it does not compensate the player in that objective. If the longer route is impossible, the two choices can both yield zero collection progress; if it remains possible, saving has the higher expected collection payoff. This is a reasoning example, not a prediction of player preferences.

That means the grow-or-save idea needs more than a dramatic pitch. Before committing, compare it against the cutting variant above, where a successful planter can also bring back a visibly different display specimen. The variant rewards helping and creates a real collection outcome, but shifts the decision from sacrificing a plant to choosing between cosmetic forms and routes. It could also make the safer shortcut an obvious choice. Do not add an economy or claim either version works until players make the choice for a real, understood reward. The next build decision should depend on whether players enjoy the act of growing a route even before collection is added.

## Later route-choice experiment: protect a second find

If the first escape works but the single-specimen trade-off becomes flat, a later map could offer two distinct optional finds before the fork. The player may grow the lily shortcut to increase their chance of carrying the other find out, or try the longer route while keeping both. This gives the shortcut a potential personal collection benefit without making one user's action spend another's items. Keep the first map's one-specimen onboarding; do not add an inventory screen or random rarity just to test this idea.

The test must verify that both finds and the consequences fit clearly on a phone, that the shorter path actually makes a difference when the player is delayed, and that losing the lily to help friends still feels fair. A second find can increase cognitive load and can make the longer route obviously optimal when there is ample time. It is a later hypothesis, not a reason to enlarge the first prototype.
## First playtest script

This is a plan, not a test already run. Start with a few eligible people unfamiliar with the concept, including phone players, then recruit more if the first round reveals and fixes basic confusion. Do not send invitations or collect participant details without the owner's direction. Explain the prototype and whether rewards save; do not teach the mechanics during the first attempt unless the participant becomes stuck or wants help.

- Let the player start without an explanation or interruption. Note whether they see the destination and can grow and climb the first plant without coaching. Ask them to describe the goal after the attempt, or during a separate paused comprehension run.
- On an uninterrupted first attempt, record the actual choice, whether the route is usable, and whether water arrives while they are still reading. In a separate comprehension run, pause the test clock at the fork and ask what each option will do and what they expect to keep before they choose. Do not interpret this paused interview as a natural timing measurement.
- After the attempt, ask what was enjoyable or frustrating, then give them a genuine option to retry. Observe whether they do so; avoid equating politeness with demand.
- Separately compare the plant interaction against the same route opened with a conventional switch. Balance which version people see first, since familiarity can distort the second attempt. This comparison is a diagnostic for the interaction, not a statistically valid claim about market preference from a handful of players.
- Test pairs after solo play is understandable. Observe whether one person grows a route that another uses, whether both understand their own rewards, and whether either player feels disadvantaged. Repeat the same-route placement case and joining after a run starts.

Record participant count, device, solo or pair, whether they began at the start, where help was needed, and technical failures separately from gameplay frustration. Avoid recording chat contents or unnecessary personal data. Do not infer day-one or day-seven retention from a single session; use actual later cohorts if there are enough players and appropriate platform analytics.


## Candidate interaction: the flood grows the plant

The current concept may feel like an obby with plant-shaped switches. One way to make the flood and growth meaningfully connected is a bounded experiment: a specimen is planted on a marked patch above the current waterline; the rising water reaches the patch and the plant opens into a broad, usable leaf bridge. A player can instead take the basic route immediately. Everyone can use the bridge after it opens; one person's placement never blocks the basic route. The growth cue must make it clear that water triggers it, and the bridge must open early enough that a patient new player can cross without having to stand in danger.

This could produce an easy-to-understand anticipation moment: "I planted a bridge, but I need the water to reach it." It could also feel like waiting for a switch, punish people who do not understand the trigger, or cause a fail state if growth timing is too close to the hazard. It adds no value merely by looking botanical. Compare it with instant growth at the same location, keep the map, controls and rewards fixed, and observe whether players understand the cause and enjoy the timing. Test individual and shared rounds. If water-triggered growth is confusing or slow, use instant growth or abandon the variant. This remains an untested candidate, not a promised feature of the game.


## Co-op friction reported by players

In a [Roblox discussion of two-player obbies](https://www.reddit.com/r/roblox/comments/1j1icts), some commenters describe frustration when one person does most of the work or a checkpoint behaves differently from what they expected. In a separate [lobby discussion](https://www.reddit.com/r/roblox/comments/1iv556t/can_we_stop/), some describe people leaving just before a group starts. These are self-selected comments, not representative research or evidence about our concept. They suggest concrete questions for our own tests: does each participant have something meaningful to do, does a checkpoint behave as its label promises, and can the game still be enjoyed if someone leaves? This supports a solo-capable route, independent recovery, and persisted shared plants, but those decisions still need testing with players.

## Early private playtesting

Roblox's [publishing documentation](https://create.roblox.com/docs/production/publishing/publish-games-and-places) describes inviting up to 10 eligible friends as early testers before a game is publicly released or fully rated. Eligibility varies with creator and tester ages and trusted-friend status; parents can restrict some access. Roblox's [October announcement](https://devforum.roblox.com/t/a-simpler-path-to-publish-plus-invite-early-testers/4930524) also describes restrictions for group-owned experiences and unsupported regions. The preview is useful for an initial usability test but does not remove the separate conditions for broad public access. Adding testers sends them an invitation, so no one should be added until the owner explicitly directs that outreach. No invites have been sent.

## Analytics correction: optional paths are not a linear funnel

Roblox says a [funnel automatically counts skipped earlier steps as complete](https://create.roblox.com/docs/production/analytics/funnel-events). Therefore a single funnel containing "picked up specimen", "grew specimen" and "finished" would falsely imply that a player completed earlier optional steps when they finish without doing them. A late joiner can also legitimately miss the introduction, and a teammate may follow an existing vine without growing it. Treat the actual events separately or investigate Roblox's [journey events](https://create.roblox.com/docs/production/analytics/journey-events), which support branches and reconvergence. Count one terminal result per attempt; distinguish growing, carrying out, passing the fork without a pickup, and ending while still holding the specimen. A closed prompt or a failed attempt while carrying does not prove what the player intended. Record finish, in-game failure, and departure or disconnect as separate outcomes without assuming why someone left. Use the number of players who could actually make each choice as its denominator. A linear funnel is appropriate only for genuinely required ordered stages.

Roblox also says [funnel events](https://create.roblox.com/docs/production/analytics/funnel-events) are sent from the server in published games, not from the client or Studio. For the initial Studio-only tests, rely on direct observation and deliberately recorded test notes; validate any dashboard instrumentation in an eligible published test before relying on its counts. Publishing a test and making it publicly accessible are separate decisions.

Small playtests remain observational. Roblox notes that games below 1,000 daily active users may struggle to get useful statistical evidence from its [experimentation tool](https://create.roblox.com/docs/production/experiments); this is not a publishing requirement or a threshold at which we must start using it. Avoid describing a handful of playtesters as a conclusive A/B result.





## Local readiness for a later build

On the laptop used for this research, a Roblox Studio executable was present in the standard per-user Roblox versions folder. Studio was not launched, its version or account access was not checked, and no Roblox Studio-specific tools were exposed in the current tool inventory. This is a point-in-time observation, not proof the eventual build environment is ready. Do not download updates or assets exceeding the user's storage limit without the required permission.
