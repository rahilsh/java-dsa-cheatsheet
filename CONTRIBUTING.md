# Contributing

## Prerequisites

JDK 25 LTS (`java -version` should report 25). No Maven or Gradle is needed.

## Snippet conventions

- One topic per file under `collections/`, `graphs/`, `patterns/`, or `strings/`.
- No `package` declaration; use a top-level `void main()` and `import static java.lang.IO.println;`.
- Keep snippets self-contained and runnable directly with `java <path/to/File.java>`.
- Add a 1–2 line `/* ... */` comment above each helper method and record describing what it does, plus time/space complexity where relevant.
- Avoid duplicate top-level type names across files (all files share the default package).

## Formatting

Formatting follows **Google Java Format** (2-space indentation, static imports first, sorted imports). In IntelliJ IDEA, install the [google-java-format plugin](https://plugins.jetbrains.com/plugin/8527-google-java-format); it is already enabled for this project in `.idea/google-java-format.xml`. CI enforces v2.0.0 with `--dry-run --set-exit-if-changed`; to check locally with the same version:

```sh
curl -fsSL -o /tmp/gjf.jar \
  https://repo1.maven.org/maven2/com/google/googlejavaformat/google-java-format/2.0.0/google-java-format-2.0.0-all-deps.jar
java --add-exports jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED \
     --add-exports jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED \
     --add-exports jdk.compiler/com.sun.tools.javac.parser=ALL-UNNAMED \
     --add-exports jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED \
     --add-exports jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED \
     --add-exports jdk.compiler/com.sun.tools.javac.code=ALL-UNNAMED \
     -jar /tmp/gjf.jar --dry-run --set-exit-if-changed $(git ls-files '*.java')
```

Replace `--dry-run --set-exit-if-changed` with `--replace` to format files automatically.

## Golden expected output

Each snippet's expected stdout lives in `expected/<path/to/File>.out`. `./verify.sh` diffs actual output against that file, so CI catches wrong results even when a snippet runs without throwing. When you add a new snippet or intentionally change a demo's output, generate its golden file with:

```sh
java path/to/File.java > expected/path/to/File.out
```

On GitHub Actions, each snippet appears as a collapsible `::group::` with a final job summary.

## Adding or changing a snippet

1. Add or edit the `.java` file following the conventions above.
2. Add or update its `expected/` golden output file.
3. Add or update its row in the [README index](README.md) and link it from the matching Quick-Reference section.
4. Run `./verify.sh` to execute and verify every snippet, plus the formatting check above.

## Commits

Use concise conventional commit messages (e.g. `feat: ...`, `fix: ...`, `docs: ...`, `refactor: ...`, `ci: ...`).
