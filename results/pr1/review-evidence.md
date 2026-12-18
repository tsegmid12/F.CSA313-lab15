# PR #1 — actual review status and required student action

PR: https://github.com/tsegmid12/F.CSA313-lab15/pull/1

Status: merged at the user's request by direct push to `main`.

GitHub review evidence checked on 2026-12-18: 0 submitted reviews and 0 inline review threads. The AI notes in [`../../review-ai.md`](../../review-ai.md) are not human review evidence.

## Suggested student-authored inline comments

These are questions based on the current code, not comments already submitted:

1. On `src/main/java/mn/edu/must/sqat/Calculator.java:22` (`multiply`):
   “What behavior do we expect for integer overflow, such as `Integer.MAX_VALUE * 2`? Java `int` multiplication wraps silently; please document the expected behavior or add an explicit test.”
2. On `src/main/java/mn/edu/must/sqat/Calculator.java:27` (`divide`):
   “Could we test `Integer.MIN_VALUE / -1`? Java returns `Integer.MIN_VALUE` for this overflow case; please document whether that Java behavior is intended.”

## How to submit

Open PR #1, select **Files changed**, click the relevant line, and use **Start a review** to submit both comments as inline review comments. Then record the student's actual response to each comment in the review. PR #1 is already merged, so GitHub may not allow a new review; if the inline-review controls are unavailable, ask the instructor how to document the required review rather than claiming that comments were submitted.
