# Reflection: AI-Assisted Development

## Project 4 — Generic Bag Container

---

### What went well

Using AI to scaffold the `Bag` class was noticeably faster than writing it from scratch. The first prompt produced a working skeleton immediately — the class structure, generic type parameter, `ArrayList` backing field, and all five `Container` methods were correct on the first pass. The AI also handled the iterator inner class well, including the `NoSuchElementException` on exhaustion, which is easy to forget.

Generating tests was where AI assistance felt most valuable. Writing thorough unit tests is tedious, and the AI covered categories I might have deprioritized under time pressure — like null element handling, duplicate removal semantics, and concurrent iterators. Having a full suite ready to refine rather than build from zero saved significant time.

---

### What required human judgment

The AI's output was not simply copy-paste ready. A few areas needed my attention:

**Remove semantics with generics.** I wasn't immediately sure whether `items.remove(item)` would call `ArrayList.remove(Object)` or `ArrayList.remove(int)` when `E` is `Integer`. I had to prompt the AI specifically about this and then write a dedicated test to confirm the behavior. The AI explained it correctly, but it only surfaced the issue when I asked — it would not have flagged it unprompted.

**Test naming.** The initial test names used a generic `test` prefix (`testAdd`, `testRemove`) that gives no information about expected behavior. I renamed them to read as sentences (`addDuplicatesAreAllowed`, `removingDuplicateOnlyRemovesOneInstance`) so a failing test name alone tells you what broke.

**Null action guard in forEach.** The first draft threw a bare `NullPointerException` without a message. I updated it to include a descriptive message, which is better practice for debugging.

---

### What I learned about prompt engineering

Being specific pays off. My first instinct was to write a broad prompt ("make a Bag class"), but the requirements were precise enough that vague prompts would have required many rounds of correction. Instead, I listed concrete constraints up front: the interface to implement, the required backing structure, the iterator strategy, and the desired package. The result was much closer to correct immediately.

Asking follow-up questions for edge cases is valuable. The `remove` / generics issue didn't come up in the initial generation — I had to prompt for it explicitly. This taught me that AI tools are good at producing the "happy path" but may not volunteer subtle gotchas unprompted.

---

### Honest assessment of AI assistance

AI made me faster but not less responsible. I still had to read every line of generated code, reason about correctness, and make targeted edits. Treating the AI output as a first draft requiring review — rather than a finished product — led to better results than accepting it blindly would have. The skill being practiced here isn't "how to get AI to write code for you"; it's "how to collaborate with AI effectively while staying in control of quality."