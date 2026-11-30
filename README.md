# Static Code Analysis of a Java Program Containing Duplicate Code Statements Using SonarQube

## 1. Project Overview

**DuplicateCodeAnalysis** is a Java Maven project created for a Software Engineering / Static Code Analysis lab experiment. It intentionally embeds identical, multi-statement code blocks across multiple methods in a Java class so that **SonarQube Community Build** can scan the compiled bytecode and source files, detect code duplication, surface code smells, and report maintainability metrics such as Technical Debt and Duplicated Lines Density.

> **Note:** The duplicated code in `DuplicateCode.java` is left unrefactored intentionally in the initial version to demonstrate SonarQube's Copy-Paste Detector (CPD) and maintainability diagnostics.

---

## 2. Objective of the Experiment

- Configure a clean Java 17 Maven project integrated with a local SonarQube server.
- Demonstrate how SonarQube detects duplicated code blocks exceeding its Java statement/token threshold.
- Analyze static code analysis metrics: **Duplications (%)**, **Duplicated Lines**, **Duplicated Blocks**, **Code Smells**, **Technical Debt**, and **Maintainability Rating**.
- Refactor the duplicated logic into a reusable helper method and verify improvement by re-running the SonarQube scan.

---

## 3. Technologies Used

| Technology | Purpose |
| :--- | :--- |
| **Java 17 (LTS)** | Primary programming language |
| **Apache Maven 3.9+** | Build automation and project lifecycle management |
| **SonarQube Community Build** | Static code analysis platform (`http://localhost:9000`) |
| **SonarScanner CLI / Maven Sonar Plugin** | Executes local analysis and uploads reports to SonarQube |
| **Git & GitHub** | Version control and remote repository hosting |

---

## 4. Project Directory Structure

```text
DuplicateCodeAnalysis/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── sonar/
│                   └── analysis/
│                       ├── DuplicateCode.java
│                       └── Main.java
│
├── pom.xml
├── README.md
├── .gitignore
└── sonar-project.properties
```

---

## 5. Prerequisites

Ensure the following tools are installed and available on your `PATH`:

1. **JDK 17 or higher** (`java -version`)
2. **Apache Maven 3.8+** (`mvn -version`)
3. **SonarQube Community Build** running locally at `http://localhost:9000` (via Docker, Homebrew, or zip distribution)
4. **SonarScanner CLI** (`sonar-scanner -v`) **or** Maven Sonar Plugin (no separate CLI install needed)

---

## 6. Instructions to Compile and Execute the Java Program

From the `DuplicateCodeAnalysis` root directory:

1. **Compile the project:**
   ```bash
   mvn clean compile
   ```

2. **Package the JAR artifact:**
   ```bash
   mvn package
   ```

3. **Run the Java application:**
   ```bash
   java -jar target/duplicate-code-analysis-1.0.jar
   ```
   *(Alternatively, run directly with `java -cp target/classes com.sonar.analysis.Main`.)*

---

## 7. Instructions to Connect the Project with SonarQube

1. **Start SonarQube Community Build** and open `http://localhost:9000` in your browser.
2. **Sign in** to the SonarQube dashboard (default initial credentials on a fresh install are `admin` / `admin`, after which SonarQube prompts you to set a new password).
3. **Create a new local project:**
   - Click **Create Project** → **Manually**.
   - Set **Project display name** to `Duplicate Code Analysis`.
   - Set **Project key** to `duplicate-code-analysis` (matching `sonar-project.properties`).
   - Click **Set Up** → choose **Locally**.
4. **Generate an Analysis Token:**
   - Under **Provide a token**, enter a token name (e.g., `duplicate-code-local`) and click **Generate**.
   - Copy the generated token immediately. **Do not commit this token** into `sonar-project.properties` or `pom.xml`.
5. **Verify `sonar-project.properties`** already matches your project:
   ```properties
   sonar.projectKey=duplicate-code-analysis
   sonar.projectName=Duplicate Code Analysis
   sonar.projectVersion=1.0
   sonar.sources=src/main/java
   sonar.java.binaries=target/classes
   sonar.sourceEncoding=UTF-8
   sonar.host.url=http://localhost:9000
   ```

---

## 8. SonarQube Analysis Commands

Always run `mvn clean compile` before scanning so `target/classes` is up to date.

### Option A: Using SonarScanner CLI (uses `sonar-project.properties`)

```bash
mvn clean compile
sonar-scanner -Dsonar.token=<YOUR_SONARQUBE_TOKEN>
```

Or using an environment variable:

```bash
export SONAR_TOKEN=<YOUR_SONARQUBE_TOKEN>
mvn clean compile
sonar-scanner
```

### Option B: Using the Maven Sonar Plugin (no separate `sonar-scanner` CLI required)

```bash
mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
  -Dsonar.projectKey=duplicate-code-analysis \
  -Dsonar.projectName="Duplicate Code Analysis" \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=<YOUR_SONARQUBE_TOKEN>
```

---

## 9. How to Identify Duplicated Code in SonarQube

1. Open `http://localhost:9000` and select the **Duplicate Code Analysis** project.
2. Go to the **Measures** tab → expand **Duplications** in the left sidebar.
3. Click **Duplicated Lines (%)** or **Duplicated Blocks** and drill down into `src/main/java/com/sonar/analysis/DuplicateCode.java`.
4. Open the **Code** tab and select `DuplicateCode.java`:
   - Gray vertical bars along the left gutter indicate **duplicated blocks**.
   - Click any gray gutter bar to inspect the exact line ranges duplicated across `processRetailOrder`, `processWholesaleOrder`, and `processExpressOrder` (and jump directly between matching blocks).

---

## 10. How to Inspect Maintainability Metrics

1. Navigate to **Overview** → **Overall Code** to view the **Maintainability** card (Rating `A`–`E` and open Code Smells count).
2. Open the **Issues** tab and filter by **Software Quality → Maintainability** (or Type: **Code Smell**):
   - Expect rules such as:
     - `java:S106` — Replace `System.out` usage with a logger.
     - `java:S1192` — Define constants for duplicated string literals (e.g., `"%.2f"`).
     - `common-java:DuplicatedBlocks` (depending on Quality Profile) — Duplicated source blocks detected.
3. Open **Measures → Maintainability** to inspect:
   - **Technical Debt (sqale_index):** Estimated effort in minutes/hours to fix all maintainability issues.
   - **Technical Debt Ratio (sqale_debt_ratio):** Ratio of remediation cost to development cost.
   - **Maintainability Rating:** Grade derived from the Technical Debt Ratio.

---

## 11. How to Refactor Duplicated Code

To eliminate the duplication detected by SonarQube:

1. Extract the shared pricing, tax, shipping, loyalty points, and summary printing statements from `processRetailOrder`, `processWholesaleOrder`, and `processExpressOrder` into a private helper method, for example:
   ```java
   private void printOrderSummary(String orderType, String customerName, double unitPrice, int quantity) {
       System.out.println("=== " + orderType + " Order Processing ===");
       // Shared calculation and summary formatting logic here (written once)
   }
   ```
2. Update each public method to delegate to `printOrderSummary(...)`:
   ```java
   public void processRetailOrder(String customerName, double unitPrice, int quantity) {
       printOrderSummary("Retail", customerName, unitPrice, quantity);
   }

   public void processWholesaleOrder(String customerName, double unitPrice, int quantity) {
       printOrderSummary("Wholesale", customerName, unitPrice, quantity);
   }

   public void processExpressOrder(String customerName, double unitPrice, int quantity) {
       printOrderSummary("Express", customerName, unitPrice, quantity);
   }
   ```
3. *(Optional for full maintainability cleanup)* Extract repeated string formats like `"%.2f"` into a constant and replace `System.out` calls with `java.util.logging.Logger` or SLF4J.

---

## 12. How to Perform Analysis Again After Refactoring

After applying the refactoring changes in `DuplicateCode.java`:

1. Recompile and re-verify the build:
   ```bash
   mvn clean package
   ```
2. Run the program to confirm identical functional output:
   ```bash
   java -jar target/duplicate-code-analysis-1.0.jar
   ```
3. Re-run the SonarQube scan:
   ```bash
   sonar-scanner -Dsonar.token=<YOUR_SONARQUBE_TOKEN>
   ```
4. Refresh `http://localhost:9000` and compare the **Overview**, **Measures → Duplications**, and **Activity** graphs before and after refactoring.

---

## Expected Observations

| Metric | Before Refactoring (Initial State) | After Refactoring |
| :--- | :--- | :--- |
| **Duplicated Blocks** | `>= 3` blocks in `DuplicateCode.java` | `0` blocks |
| **Duplicated Lines** | `~60+` duplicated lines | `0` lines |
| **Duplication Density (%)** | High (`~40%–55%` across project) | `0.0%` |
| **Code Smells** | Multiple maintainability issues (`System.out`, duplicated literals, etc.) | Reduced significantly |
| **Technical Debt** | Higher remediation effort | Reduced |

---

## Screenshot Placeholders (For Lab Report)

Replace the placeholders below with actual screenshots captured from `http://localhost:9000` during the experiment:

1. **SonarQube Project Overview Dashboard (Before Refactoring)**
   `![SonarQube Overview Before Refactoring](docs/screenshots/01-overview-before.png)`
2. **Duplicated Code Gutter Highlights in `DuplicateCode.java`**
   `![Duplicated Code Detection](docs/screenshots/02-duplicated-blocks.png)`
3. **Maintainability Measures & Code Smells List**
   `![Maintainability Metrics and Code Smells](docs/screenshots/03-maintainability-issues.png)`
4. **SonarQube Overview Dashboard (After Refactoring)**
   `![SonarQube Overview After Refactoring](docs/screenshots/04-overview-after.png)`
