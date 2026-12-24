<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Kanban Task Manager: Captures task details/status/duration, generates IDs, searches, deletes and reports tasks in memory.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Captures task details/status/duration, generates IDs, searches, deletes and reports tasks in memory. It asks its questions in small pop-up windows and gives its answers in pop-up windows and in the console.

This is a full application.

## See it in action

<p align="center">
  <img src="docs/images/demo.webp" width="640" alt="Animated walkthrough: 33 windows and the printed result. The same steps are shown below.">
</p>

The walkthrough skips some repeated steps: it shows 23 of the 33 windows.

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-01.png" width="360" alt="Input window asking &quot;Welcome to EasyKanban! Please choose an option: Option 1). Add Tasks Option 2). Show report Option 3). Quit&quot; with &quot;1&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-03.png" width="360" alt="Input window asking &quot;How many tasks do you wish to enter?&quot; with &quot;2&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Welcome to EasyKanban! Please choose an option: Option 1). Add Tasks Option 2). Show report Option 3). Quit” Sample answer: <code>1</code></td>
    <td align="center"><b>Step 3.</b> It asks “How many tasks do you wish to enter?” Sample answer: <code>2</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-04.png" width="360" alt="Input window asking &quot;What is the Name of the task?&quot; with &quot;Login screen&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-29.png" width="360" alt="Message window: &quot;Task Report: Task Name: Reports, Developer: Alex Moyo, Task ID: 2, Duration: 8, Status: Doing&quot;"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 4.</b> It asks “What is the Name of the task?” Sample answer: <code>Login screen</code></td>
    <td align="center"><b>Step 29.</b> It answers: “Task Report: Task Name: Reports, Developer: Alex Moyo, Task ID: 2, Duration: 8, Status: Doing”</td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-31.png" width="360" alt="Message window: &quot;Exiting the program...&quot;"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-33.png" width="360" alt="Message window: &quot;Goodbye!&quot;"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 31.</b> It answers: “Exiting the program...”</td>
    <td align="center"><b>Step 33.</b> It answers: “Goodbye!”</td>
  </tr>
</table>

What it prints:

```text
The status of the tasks description is true
The status of the tasks description is true
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Main features

- Capture tasks with 50-character description limit and positive duration
- Generate task ID from task name, counter and developer first name
- Dynamic in-memory task arrays
- Display done tasks and longest duration
- Search task name or developer
- Delete first matching task by name
- Full task report and batch total hours

## Build and run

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

## Known limitations

- No persistence or authentication. Arrays expand dynamically. Stored integer report ID is total requested task count, whereas immediate display uses generated string ID; repeats across batches. Cancel/non-numeric inputs not handled. Description is displayed but not retained in report arrays.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE Swing/AWT. Build system: Maven. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
