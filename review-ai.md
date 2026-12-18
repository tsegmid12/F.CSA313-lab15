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
