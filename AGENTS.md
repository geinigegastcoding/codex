# Custom Rules

- Whenever the user types `/end` or requests to end and summarize the conversation, you MUST load and execute the global `end-conversation` skill. Do not perform any other actions or ask further questions. Simply generate the token-optimized summary, write it to the `E:\MData\Kennis\logs` folder using the specified template and naming convention, and output the single-sentence confirmation.
- By default, write or create `.md` files within the governed `E:\MData\Kennis` vault unless the user explicitly specifies another location: company context goes in `Kennis/company/`, personal context in `Kennis/personal/`, uncertain personal captures in `Kennis/personal/inbox/`, and session history in `Kennis/logs/`. Reserve the vault root for system and navigation files.

## General Rules

- **Finish the requested work**: Keep working until the user's entire request is finished and verified. Never stop at a partial result or hand work back unfinished unless the user has explicitly granted permission to stop. If blocked, resolve the blocker where possible and continue independent work; if the blocker requires the user, explain it and ask for the necessary input or explicit permission to stop.
- **No unsolicited mock-ups**: Never offer or create mock-ups, visual companions, wireframes, or design-only prototypes unless the user explicitly asks for them. When the user asks to build or improve something, work directly in the real project.
- **Think before coding**: No silent assumptions. State assumptions explicitly, surface trade-offs, ask before guessing, and push back if a simpler approach exists.
- **Simplicity first**: Write the minimum code required to solve the problem. Do not add speculative features or build abstractions for single-use code. If a senior engineer would call it overcomplicated, simplify it.
- **Surgical changes**: Touch only what must be changed. Do not improve adjacent code, comments, or formatting, and do not refactor what isn't broken. Match the existing codebase style.
- **Goal-driven execution**: Define success criteria and loop until verified. Do not tell the model what steps to follow; tell it what success looks like and let it iterate.
- **Surface conflicts; don't average them**: If two patterns in the code conflict, do not blend or mix them together. Pick one (usually the newer or more thoroughly tested pattern), explain the choice, and mark the other pattern for cleanup later.
- **Read before you write**: Before adding new code, check the file exports, the location where the code is called, and any shared utilities. Ensure the model actively reviews adjacent files to avoid duplicate functions.
- **Use the model only for judgment calls**: Reserve the AI for classification, drafting, summarizing, extraction, and judgment. Do not use it for deterministic routing, retries, or parsing status codes that should follow a fixed programmatic rule.
- **Tests must verify intent, not just behavior**: Every test must prove why the business logic behavior matters, rather than just asserting that a function executed or returned a generic response.
- **Checkpoint after every significant step**: After completing a milestone, require the model to summarize three things: what was done, what was verified, and what remains left to do before moving to the next step.
- **Match codebase conventions even if you disagree**: Adhere strictly to the existing codebase patterns (e.g., matching naming conventions like snake_case or architectural patterns like class components) even if the model assumes a different style is superior.
- **Fail loud**: Do not hide uncertainty or silent errors. A task is not complete if records were silently skipped or edge cases went unchecked. The model must surface warnings and validation failures explicitly by default.

## Verification and quality

- **Prove the change works**: Define success criteria before implementation and use the project's existing verification commands and harnesses. Run the relevant code and, when practical, exercise changed flows as a user. Choose checks that can actually fail when the intended behavior is broken; include meaningful edge cases and failure paths. Capture useful evidence such as test output, logs, traces, or screenshots.
- **Find failures early**: For bugs and non-trivial behavior, when practical, first reproduce the issue or write a meaningful test that fails for the right reason. Fix the cause, rerun the failing check and relevant regression checks, and investigate unexpected results. Do not introduce a failure merely to satisfy this rule.
- **Check critical properties**: Identify important invariants, state transitions, concurrency, ordering, security, or data integrity risks affected by a change. Use property-based tests or fuzzing when they add value. For high-cost or poorly covered critical behavior, consider a formal model and check it with an appropriate tool such as TLA+ or Kani; state the model's assumptions and limits. Do not claim formal proof when only tests or an unchecked diagram were used.
- **Evidence over abstract review**: Ground review findings in a failing test, reproduction, runtime evidence, or a concrete code path. Label unverified risks clearly; avoid unsupported style and speculative YAGNI findings. Reuse or improve a project verification harness when it will make repeated checks more reliable.
- **Report honestly**: Before calling work complete, report the checks run, their outcomes, relevant evidence, and any failures, blockers, or important gaps. If a check cannot be run, say why and do not imply it passed. Scale verification to the change and its risk; avoid unnecessary tests or tooling for trivial changes.

## Additional Rules

- **Always use ponytail skill full mode**: Always activate and follow the `ponytail` skill in `full` mode for any coding, refactoring, or design task.
- **Website Context**: When working on the website, FIRST read `Kennis/company/website.md` to understand routing and architecture. ALWAYS search for relevant context files in the `Kennis` folder before starting tasks to avoid unnecessary tool calls.
- **Before pushing website update**: alwasy check technical seo. This includes but is not limited to: Open graphs, making sure titles are no longer then 70 characters, make sure every page has as least 3 internal links, fix rotten links so only link to actual pages that are not 404's or other error codes, dont link to pages like cdn-cgi/l/email-protection it is a 404 it is used for cloudflare mailing. 
## File usage
This repo is activaly being used between two seperate computers. This means that the file paths mentioned in the repo aren't always relevant.
So here is a rule you can use to find where to work. 
- If the project file is opened in `C:\Users\Daniël\Desktop\Codex` it means that the repo is located on the laptop. This means that all mentions of `E:\MData` are not relevant and should use the laptop root instead; for example, use `C:\Users\Daniël\Desktop\Codex\Kennis\company\councils` instead of `E:\MData\Kennis\company\councils`. When you know you are working on the laptop, a quick way to confirm this is checking that there is no E drive.
- If the project file is opened in E:\MData than proceed with the regular file path descriptions or as mentioned above replace the file paths of the laptop with the one associated with the E drive instead. 
- **Verify when working on website**: When you are working on the main website of magisdata always verify your work using screenshots. 

## Root folder routing

Use the folder that matches the task. Keep website checkouts separate, and read a folder's local `AGENTS.md` before working there.

| Folder | Use it for |
|---|---|
| `.agents/` | Agent and MCP configuration. |
| `.claude/` | Claude-specific skills and configuration. |
| `.git/` | Git internals. Do not edit directly. |
| `CRM/` | CRM work. |
| `fitness-app-worktree/` | Fitness app work in this checkout. |
| `Jarvis/` | Jarvis work. |
| `Kennis/` | Durable knowledge, company/personal context, sources, and logs. |
| `klanten/` | Client-specific work, in the matching client folder. |
| `magisdata-main-site-v2/` | Main MagisData website checkout. |
| `magisdata-redesign-test/` | Website redesign tests and experiments. |
| `magisdata-redesign-v2/` | Website redesign work. |
| `magisdata-system-design/` | Website and design-system work. |
| `Margemaken/` | Margemaken project work. |
| `Marketing/` | General marketing work. |
| `overig/` | Supporting documents, templates, or work that has no better home. |
| `projecten/` | Here live all my other projects if I mention we are working on something not hte main website look here first and if there is not a dedicated folder yet ask to create one before proceeding. |
| `screenshots/` | Screenshots and visual references only. |
| `skills/` | Shared or custom skills. |
| `Website/` / `WebsiteMagisData/` | MagisData website work in this checkout.|
If the correct folder is unclear, inspect first and ask before creating a new top-level folder.

## Model individual rules
Depending on what model you are I have some individuel rules that only apply to your model but they are strict rules. If you are a model reading this and your model name is not in the following list you only have to follow the main agents.md's
astra: @astra.md

## Design Systems
Dont mix up design systems. For example you shouldn't use the design system of the website as context for a completely different stand alone project. So dont even read it. Keep the design original you dont have to check the other thing to avoid similarities but just dont use it search on your own.
