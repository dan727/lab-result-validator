# lab-result-validator

![CI](https://github.com/YOUR-USERNAME/lab-result-validator/actions/workflows/ci.yml/badge.svg)

A tiny Java project whose real purpose is to show a **GitHub Actions CI pipeline**.
The code flags a lab value as LOW / NORMAL / HIGH against a reference range (e.g. glucose 70–99 mg/dL).

## How the pipeline flows

```
push / pull_request / manual button
              │
              ▼
   ┌─────────── test (matrix) ───────────┐
   │  Java 17 runner     Java 21 runner  │   ← run in parallel
   │  checkout → setup-java → mvn test   │
   │  → upload surefire reports          │
   └─────────────────┬───────────────────┘
                     │ needs: test  (only if BOTH pass)
                     ▼
              package job
       mvn package → upload jar artifact
```

## Setup (about 15 minutes)

1. Create an empty **public** repo on GitHub called `lab-result-validator` (public repos get free Actions minutes).
2. From this folder:
   ```bash
   git init
   git add .
   git commit -m "Initial commit with CI pipeline"
   git branch -M main
   git remote add origin https://github.com/YOUR-USERNAME/lab-result-validator.git
   git push -u origin main
   ```
3. Open the repo's **Actions** tab and watch the run. Click into a job to see each step's logs.
4. Replace `YOUR-USERNAME` in the badge line at the top of this README and push again.

## Exercises (do these in order, about 1 hour total)

| # | Do this | What you learn |
|---|---------|----------------|
| 1 | Push and watch the green run. Download the `surefire-reports` artifact from the run summary page. | Triggers, jobs, steps, artifacts |
| 2 | Break it: in `LabResultValidator`, change `value > high` to `value >= high`. Push. | The `99 → NORMAL` boundary test fails; the run goes red; `package` is **skipped** because of `needs: test` |
| 3 | Fix it on a branch instead: `git checkout -b fix-boundary`, push, open a **Pull Request**. | `pull_request` trigger; the check shows up on the PR before merge |
| 4 | (Optional) Settings → Branches → add a rule for `main` that requires the CI checks to pass. | Branch protection: nobody can merge red code |
| 5 | Click **Actions → CI → Run workflow**. | `workflow_dispatch` (manual runs) |
| 6 | Add `'11'` to the matrix and push. | Java 11 fails to compile because the pom targets Java 17. Shows how a matrix catches compatibility issues. Then remove it. |

## Vocabulary to say confidently

- **Workflow**: the YAML file in `.github/workflows/`. A repo can have several.
- **Trigger (`on:`)**: the event that starts it, like push, pull_request, schedule (cron) or workflow_dispatch.
- **Job**: runs on its own fresh VM (**runner**). Jobs run **in parallel** by default; `needs:` makes them sequential.
- **Step**: either `uses:` (a reusable action, like `actions/checkout`) or `run:` (a shell command).
- **Matrix**: one job definition fanned out over several values (Java versions, browsers, OSes).
- **Artifact**: a file saved from a run (test reports, jars, screenshots) that you can download later.
- **Cache**: reuse downloaded dependencies (`~/.m2`) between runs to speed builds up.
- **Secrets**: `${{ secrets.DB_PASSWORD }}` are encrypted values stored in repo settings and masked in logs. Never hardcode credentials in YAML.
- **`if: always()`**: run this step even if an earlier step failed (essential for uploading failure reports).
