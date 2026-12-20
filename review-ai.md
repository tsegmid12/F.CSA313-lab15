# PR #1 — AI review

- Review date: 2026-12-18
- Review target: PR #1 head `9f2fcde1124054ca95196c6b5cb956380e6fc508`
- Reviewer: Copilot SDK assistant in VS Code
- Exact model/version: Not available in this session's metadata.
- Source checklist: `review-checklist.md`

## Prompt

Review the PR #1 diff against all six sections in `review-checklist.md` (correctness, tests, readability, security, design, and process). Report only concrete defects or useful questions, with file and line references. Separate required fixes from optional coverage suggestions. Do not invent issues or claim tests that were not run.

## AI output

### Correctness

No correctness blocker found in the reviewed diff. Division by zero throws the requested exception and message. Non-zero integer division follows Java's truncation-toward-zero semantics.

### Tests

1. `src/test/java/mn/edu/must/sqat/CalculatorTest.java:51`, `multiplyNegative`: positive, zero, and negative cases are present, but no `int` boundary value is explicit. Optional suggestion: add a harmless boundary case such as `Integer.MIN_VALUE * 1`.
2. `src/test/java/mn/edu/must/sqat/CalculatorTest.java:63`, `divideTruncatesTowardZero`: the negative numerator case is present, but a negative denominator is not. Optional suggestion: add `7 / -2 == -3` to make the sign/truncation behavior explicit.

Neither suggestion identifies a failed requirement or a production defect; both improve boundary coverage.

### Readability

The method and test names are descriptive, and the display names state the behavior under test.

### Security

No security concern identified for these primitive integer operations; no secrets or untrusted external input are introduced.

### Design

The new operations belong in `Calculator` and do not add unnecessary public types or dependencies.

### Process

The PR description contains what, why, and how-tested sections. At the time of this review, local verification had passed and GitHub's `build` check had succeeded for the reviewed head.

## Follow-up status

The coding assistant added the two optional boundary tests to the working tree and ran `mvn -B verify`: 12 tests passed, with zero Checkstyle violations and the JaCoCo gate met. This records the implementation follow-up, not a student-authored self-review or inline GitHub review. The student's explicit decision and required 2+ inline comments remain pending.


# PR #4 — AI review

- Review date: 2026-12-18 09:55 UTC
- Review target: PR #4 head `bdb4189b36c7ab7d30c825410ea377fe24a2828f`
- Scope: integer multiplication and division overflow handling
- Review status: two inline comments were posted on PR #4 at 2026-12-18 12:54:44 UTC after more than one hour from the review interval start; both were accepted, answered, fixed, resolved, and merged after green CI.

## AI findings and author decisions

| # | Location | AI finding | Decision | Action |
|---|---|---|---|---|
| 1 | `Calculator.java`, `divide` Javadoc and overflow guard | The Javadoc says an error is thrown for zero and overflow, but does not name the exception types. Callers need to know that zero produces `IllegalArgumentException` while an unrepresentable quotient produces `ArithmeticException`. | Accept | Added explicit `@throws` documentation for both cases in commit `8bbc603`. |
| 2 | `Calculator.java`, `divide` overflow exception | The new message `integer overflow` is English while the existing divide-by-zero message is Mongolian. Keeping user-facing errors consistent helps users understand failures. | Accept | Translated the message and asserted it in the overflow test in commits `8bbc603` and `bc1cb16`. |
| 3 | `Calculator.java`, divide-by-zero guard | Consider using `ArithmeticException` for division by zero to match the new overflow exception. | Reject | The existing method contract and regression test deliberately use `IllegalArgumentException` for a zero divisor. Changing that behavior is outside this overflow fix and would break the existing test/API behavior. |

## Review disposition

Two self-review inline comments were posted on the corresponding changed lines; the author replied to both. The accepted fixes are committed and merged after the PR build passed. The rejected suggestion and its rationale are recorded for traceability.
