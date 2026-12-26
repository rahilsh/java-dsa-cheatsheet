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

Formatting follows **Google Java Format** (2-space indentation, static imports first, sorted imports). In IntelliJ IDEA, install the [google-java-format plugin](https://plugins.jetbrains.com/plugin/8527-google-java-format); it is already enabled for this project in `.idea/google-java-format.xml`. From the command line, check formatting with `google-java-format --dry-run --set-exit-if-changed <files>` when the CLI is installed.

## Adding or changing a snippet

1. Add or edit the `.java` file following the conventions above.
2. Add or update its row in the [README index](README.md) and link it from the matching Quick-Reference section.
3. Run `./verify.sh` to execute every snippet with the same loop used by CI.

## Commits

Use concise conventional commit messages (e.g. `feat: ...`, `fix: ...`, `docs: ...`, `refactor: ...`, `ci: ...`).
