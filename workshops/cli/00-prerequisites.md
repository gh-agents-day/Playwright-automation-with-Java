# Module 00 — Prerequisites & Tooling (Copilot CLI Track)

> **Goal:** Verify that every required tool is installed and working before the workshop begins.
> This track uses **GitHub Copilot CLI** as the primary interface alongside VS Code.

---

## Required Tools

| Tool | Minimum Version | Install |
|------|----------------|---------|
| Java (JDK) | 17 or higher | https://adoptium.net |
| Maven | 3.9.x or higher | https://maven.apache.org |
| Node.js | 22 or higher | https://nodejs.org (required for Copilot CLI) |
| GitHub Copilot CLI | Latest | `npm install -g @github/copilot` |
| VS Code | Latest stable | https://code.visualstudio.com (optional — for file viewing) |
| GitHub Copilot extension | Latest | VS Code Marketplace (optional) |

---

## Step 00-A — Verify Java and Maven

```bash
java -version
```
Expected: `openjdk version "17.x.x"` or higher.

```bash
mvn -version
```
Expected: `Apache Maven 3.9.x` or higher.

---

## Step 00-B — Verify Node.js

```bash
node --version
```
Expected: `v22.x.x` or higher (required for Copilot CLI).

> Download from https://nodejs.org if missing.

---

## Step 00-C — Install GitHub Copilot CLI

```bash
npm install -g @github/copilot
```

Verify the installation:

```bash
copilot --version
```

**Windows alternative (WinGet):**
```bash
winget install GitHub.Copilot
```

**macOS/Linux (Homebrew):**
```bash
brew install copilot-cli
```

---

## Step 00-D — Authenticate with GitHub

Start an interactive Copilot CLI session:

```bash
copilot
```

At the prompt, enter:
```
/login
```

Follow the on-screen OAuth prompts to sign in with your GitHub account.

> You will only need to do this once. Your credentials are cached locally.

---

## Step 00-E — Confirm Trust for the Project Directory

When you start Copilot CLI in the project directory for the first time, you will be asked:

> "Do you trust the files in this directory?"

Type `yes` to allow Copilot to read your project files.

---

## Step 00-F — Test the CLI

Exit the interactive session (`Ctrl+C`) and test the non-interactive flag:

```bash
copilot -p "Give me an overview of this Maven project. What is pom.xml used for?"
```

Expected: A concise explanation of the Maven project structure.

---

## Step 00-G — Install Playwright Browsers for Java

```bash
mvn dependency:resolve
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI \
    -D exec.args="install chromium" \
    -D exec.classpathScope=test
```

---

## Key CLI Shortcuts

| Shortcut | Action |
|----------|--------|
| `copilot` | Start interactive session |
| `copilot -p "PROMPT"` | One-shot non-interactive query |
| `copilot -sp "PROMPT"` | Silent one-shot (response only) |
| `@filename` | Mention a file in context |
| `/help` | Show all slash commands |
| `Esc` | Cancel current operation |
| `Ctrl+L` | Clear screen |

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `java -version` prints JDK 17 or higher
- [ ] `mvn -version` prints Maven 3.9.x or higher
- [ ] `node --version` prints v22 or higher
- [ ] `copilot --version` prints the CLI version
- [ ] `/login` inside `copilot` completed successfully
- [ ] `copilot -p "overview"` returns a response

---

**Next:** [01 — Project Setup (CLI)](./01-project-setup.md)
