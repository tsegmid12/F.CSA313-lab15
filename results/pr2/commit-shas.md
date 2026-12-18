# PR #2 — commit and GitHub Actions evidence

PR: https://github.com/tsegmid12/F.CSA313-lab15/pull/2

The PR remains open and unmerged.

| Stage | Commit SHA | GitHub Actions run | Actual result | Log |
|---|---|---|---|---|
| 1 — deliberate Checkstyle violations | `78a154aa7c953f92798f6904614ad18ade8ebea2` | [Run 50259266151](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50259266151) | Failure: 6 Checkstyle violations; Maven stops in `validate` | [`01-checkstyle-failure.txt`](01-checkstyle-failure.txt) |
| 2 — style fixed, tests unchanged | `98f1a6cd42c2d2f48d65f3d37306fd4c5b3281fb` | [Run 50259439293](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50259439293) | Checkstyle passes; 12 tests pass; JaCoCo fails at 0.70 against 0.80 | [`02-jacoco-failure.txt`](02-jacoco-failure.txt) |
| 3 — percentOf tests added | `ac71c0f2b3e18d53b7a4faa705c0396988c640cb` | [Run 50259638444](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50259638444) | Success: 14 tests pass, Checkstyle passes, JaCoCo threshold met | [`03-final-success.txt`](03-final-success.txt) |

Local command outputs are separately identified as local runs:

- [`01-checkstyle-local.txt`](01-checkstyle-local.txt)
- [`02-jacoco-local.txt`](02-jacoco-local.txt)
- [`03-final-success-local.txt`](03-final-success-local.txt)

No human review or approval has been recorded for PR #2; it has not been merged.

## Additional verification/documentation commit

Commit `42245c45fd817e895febe55c0248b764012f3d4c` records the initial evidence and README update. Its GitHub Actions run [50260203644](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50260203644) completed successfully. A subsequent fresh clone of remote `feature/percent` at that exact HEAD passed `mvn -B clean verify`; the actual output is [`clean-clone-verify.txt`](clean-clone-verify.txt).
