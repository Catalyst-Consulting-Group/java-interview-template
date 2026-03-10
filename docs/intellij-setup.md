# Project Setup — IntelliJ

Please follow these steps to get the project running in IntelliJ IDEA before your interview.


---

## Prerequisites


### 1. IntelliJ IDEA

- **Community Edition** (free) is sufficient for this project:
  👉 https://www.jetbrains.com/idea/download/
- Install and launch IntelliJ IDEA.

### 2. Apache Maven

IntelliJ IDEA ships with a bundled Maven, so **no separate Maven installation is required**.

### 3. Amazon Corretto JDK 1.8
IntelliJ should allow you to download and install the JDK from within the IDE, however if this needs
to be done manually please follow these steps. 

1. Download **Amazon Corretto 8** from the official page:
   👉 https://docs.aws.amazon.com/corretto/latest/corretto-8-ug/downloads-list.html
2. Select your OS and download the **JDK** installer (not JRE).
3. Run the installer and complete the setup.
4. Verify the installation by opening a terminal/command prompt and running:
   ```
   java -version
   ```
   You should see output similar to:
   ```
   openjdk version "1.8.0_xxx" ... Corretto ...
---

## Step 1 — Open the Project

1. On the **Welcome screen**, click **Open** (or go to **File → Open** if a project is already open).
2. Navigate to the root folder of the project (the folder containing `pom.xml`).
3. Select the folder and click **OK / Open**.
4. When prompted *"Open as Project?"* or *"Trust and Open?"*, click **Trust Project** (or **Open as Maven Project** if shown).
5. IntelliJ will index the project and begin downloading Maven dependencies. Wait for the progress bar in the bottom status bar to complete.

---

## Step 2 — Configure Corretto JDK 1.8

### Set the Project SDK

1. Go to **File → Project Structure** (shortcut: `Ctrl+Alt+Shift+S` / `⌘;` on macOS).
2. Under **Project Settings → Project**, click the **SDK** dropdown and select `Download JDK...`.
3. Under the **Version** dropdown choose `1.8`
4. Under the **Vendor** dropdown choose `Amazon Corretto`
5. Click **Download**
6. Set **Project language level** to **8 - Lambdas, type annotations, etc.**
7. Click **Apply** then **OK**.

### (Optional) Set the Maven JVM if JDK was installed outside of IntelliJ

1. Go to **File → Settings** (macOS: **IntelliJ IDEA → Preferences**).
2. Navigate to **Build, Execution, Deployment → Build Tools → Maven → Runner**.
3. Under **JRE**, select your Corretto 8 JDK.
4. Click **Apply** then **OK**.

---

## Step 3 — Reload Maven Dependencies

1. Open the **Maven** tool window on the right sidebar (click the **m** icon, or go to **View → Tool Windows → Maven**).
2. Click the **Reload All Maven Projects** button (circular arrows icon) at the top of the Maven panel.
3. Wait for all dependencies to download and resolve.

---
## Step 4 — Run the Application

1. In the **Project** panel, expand `src/main/java/com/catalyst/interview` and locate `Application.java`
2. Click the **green play button** (▶) in the gutter next to the class declaration, then select **Run**.

   *Alternatively:* Open the **Run** menu → **Run…** → select the main class.

3. The **Console** view will open. Wait for a line similar to:
   ```
   Started Application in x.xxx seconds
   ```
4. The application is now running. Open a browser and navigate to:
   ```
   http://localhost:8080
   ```
5. You should see an unordered list:
    ```
   1 -- Welcome to Catalyst!
   ```
---

If you run into any issues, please reach out before the interview so we can help you get set up.
