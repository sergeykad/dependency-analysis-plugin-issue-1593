# Dependency Analysis Plugin - Issue #1593 Reproducer

Minimal reproducer showing the plugin skips modules with base `java` plugin.

## Structure

- `module-java-library` - uses `java-library` plugin
- `module-java-only` - uses only `java` plugin

Both have the same unused dependency (`commons-lang3`).

## Run

```bash
./gradlew buildHealth
cat build/reports/dependency-analysis/build-health-report.txt
```

## Expected

Both modules should report unused `commons-lang3` dependency.

## Actual

Only `module-java-library` appears in the report. `module-java-only` is silently skipped.

Verify:
```bash
grep "^Advice for :" build/reports/dependency-analysis/build-health-report.txt
# Shows only 1 module (should be 2)
```
