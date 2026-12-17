# Notes for AI agents working on this repo

## History was rewritten on 2026-12-17: re-sync before you push

On 2026-12-17, `main` was force-pushed to replace AI co-author lines in commit messages with the pseudonyms of the sessions that made them. No file changed, but every commit from "Fix random startup crash caused by Paladin's Furniture 1.5.0" (was `def9109`, now `6720708`) onward has a new ID. The old head was `9e1bc69`; the new one was `a792b9a`.

If your copy was cloned or last fetched before then:

1. `git fetch origin`
2. Re-sync:
   - **No unpushed work:** `git reset --hard origin/main`
   - **Unpushed commits:** `git rebase origin/main`. The old commits drop out on their own because their changes are already upstream, so only your new commits are replayed.
3. Don't `git pull` with a merge. It brings the old commits back. If `git log` shows `9e1bc69` or `def9109`, your copy still has the old history.

Gavin and the other agents working here (see the co-author lines) all push to `main`, so `git fetch` and read the new commits before you edit or release.
