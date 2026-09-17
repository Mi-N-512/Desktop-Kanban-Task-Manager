# Desktop-Kanban-Task-Manager

Captures task details/status/duration, generates IDs, searches, deletes and reports tasks in memory.

This is a full application. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Capture tasks with 50-character description limit and positive duration
- Generate task ID from task name, counter and developer first name
- Dynamic in-memory task arrays
- Display done tasks and longest duration
- Search task name or developer
- Delete first matching task by name
- Full task report and batch total hours

## Stack and structure

Java SE; Java SE Swing/AWT. Build system: Maven. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Maven 3.8+. Run from this repository root.

```text
mvn test package
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "target/classes;lib/*" com.mycompany.poe_code_fix.POE_Code_Fix
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `com.mycompany.poe_code_fix.POE_Code_Fix`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

## Verification

Build passed. Interactive application flow was not exercised. 

## Known limitations

- No persistence or authentication. Arrays expand dynamically. Stored integer report ID is total requested task count, whereas immediate display uses generated string ID; repeats across batches. Cancel/non-numeric inputs not handled. Description is displayed but not retained in report arrays.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
