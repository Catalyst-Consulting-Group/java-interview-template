# Project Setup — Eclipse

Please follow these steps to get the project running in Eclipse before your interview.

---

## Prerequisites

### 1. Amazon Corretto JDK 1.8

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
   ```

### 2. Eclipse IDE

- Download **Eclipse IDE for Enterprise Java and Web Developers**:
  👉 https://www.eclipse.org/downloads/packages/release/2025-12/r/eclipse-ide-enterprise-java-and-web-developers
- Extract and launch Eclipse.

### 3. Apache Maven

Eclipse ships with a bundled Maven (m2e plugin), so **no separate Maven installation is required**.

---

## Step 1 — Add Corretto JDK to Eclipse

1. Open Eclipse and go to **Window → Preferences** (macOS: **Eclipse → Preferences**).
2. Navigate to **Java → Installed JREs**.
3. If you see `Amazon Corretto\jdk1.8.0_xxx` proceed to **step 7** 
4. Click **Add…** → Select **Standard VM** → click **Next**.
5. Click **Directory…** and browse to your Corretto 8 installation folder.
    - **Windows (typical):** `C:\Program Files\Amazon Corretto\jdk1.8.0_xxx`
    - **macOS (typical):** `/Library/Java/JavaVirtualMachines/amazon-corretto-8.jdk/Contents/Home`
    - **Linux (typical):** `/usr/lib/jvm/java-8-amazon-corretto`
6. Click **Finish**.
7. Check the checkbox next to the newly added Corretto 8 JRE to make it the **default**.
8. Click **Apply and Close**.

---

## Step 2 — Import the Project

1. Go to **File → Import…**
2. Select **Maven → Existing Maven Projects** and click **Next**.
3. Click **Browse…** and navigate to the root folder of the project (the folder containing `pom.xml`).
4. Eclipse will detect the project. Ensure the checkbox next to `pom.xml` is ticked.
5. Click **Finish**.
6. Wait for Eclipse to resolve dependencies (watch the progress bar in the bottom-right corner). This may take a few minutes on first import.

---

## Step 3 — Confirm Java 8 Compiler Settings

1. Right-click the project in the **Package Explorer** → **Properties**.
2. Go to **Java Compiler**.
3. Ensure **Compiler compliance level** is set to **1.8**.
4. If it was changed, click **Apply** and allow Eclipse to rebuild the project.

---

## Step 4 — Run the Application

1. In the **Package Explorer**, expand `src/main/java/com/catalyst/interview` and locate `Application.java` 
2. Right-click it → **Run As → Java Application**.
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
