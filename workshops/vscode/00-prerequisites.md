# Module 00 — Prerequisites & Tooling (VS Code Track)

> **Goal:** Verify that every required tool is installed and working before the workshop begins.
> This track uses **VS Code + GitHub Copilot** as the primary interface.

---

## Required Tools

| Tool | Minimum Version | Install |
|------|----------------|---------|
| Java (JDK) | 17 or higher | https://adoptium.net |
| Maven | 3.9.x or higher | https://maven.apache.org |
| VS Code | Latest stable | https://code.visualstudio.com |
| GitHub Copilot extension | Latest | VS Code Marketplace |
| GitHub Copilot Chat extension | Latest | VS Code Marketplace |
| Extension Pack for Java | Latest | VS Code Marketplace |

---

## Step 00-A — Verify Java and Maven

Open a terminal and run:

```bash
java -version
```
Expected output: `openjdk version "17.x.x"` or higher.

```bash
mvn -version
```
Expected output: `Apache Maven 3.9.x` or higher.

> If Java is missing, download Eclipse Temurin JDK 17+ from https://adoptium.net and add `JAVA_HOME` to your environment variables.
> If Maven is missing, download from https://maven.apache.org/download.cgi and add `mvn` to your PATH.

---

## Step 00-B — Install VS Code Extensions

1. Open VS Code.
2. Click the **Extensions** icon in the sidebar (`Ctrl+Shift+X`).
3. Install all of the following:
   - **GitHub Copilot Chat** (signs you in to GitHub)
   - **Extension Pack for Java** (includes Language Support, Debugger, Test Runner)
4. Sign in with your GitHub account when prompted for Copilot.

Verify: the Copilot icon (✦) appears in the VS Code status bar.

---

## Step 00-C — Enable Playwright MCP in VS Code

The **Playwright MCP** server gives Copilot the ability to navigate web pages, click elements, take screenshots, and run JavaScript — all from the Chat panel.

1. In VS Code Settings (`Ctrl+,`), search for `chat.mcp.enabled`.
2. Set it to **true**.
3. Restart VS Code completely so the setting takes effect.

---

## Step 00-D — Create the MCP Config File

Install the Playwright MCP server via VS Code MCP gallery or add the following to your workspace MCP config (`.vscode/mcp.json`):

```json
{
  "servers": {
    "microsoft/playwright-mcp": {
      "type": "stdio",
      "command": "npx",
      "args": ["@playwright/mcp@latest"]
    }
  }
}
```

> **Prerequisite for MCP:** Node.js 18+ must be installed (`node --version`) so that `npx` can download and run the MCP server.

---

## Step 00-E — Install Playwright Browsers for Java

The Playwright for Java library ships without browsers. Install them once:

```bash
# From the project root (rode-runner-java/)
mvn dependency:resolve
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install chromium" -D exec.classpathScope=test
```

Alternatively, after running `mvn test` for the first time, Playwright will auto-download the required browsers.

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `java -version` prints JDK 17 or higher
- [ ] `mvn -version` prints Maven 3.9.x or higher
- [ ] VS Code has Copilot Chat extension active (✦ in status bar)
- [ ] VS Code has Extension Pack for Java installed
- [ ] MCP is enabled (`chat.mcp.enabled = true`)
- [ ] `.vscode/mcp.json` or workspace MCP config includes the Playwright MCP server

---

**Next:** [01 — Project Setup (VS Code)](./01-project-setup.md)
