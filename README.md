# ☕ Java for Students

A beginner-friendly collection of Java examples and exercises, from the basics up to object-oriented programming. Each topic has explained code you can run, change, and learn from.

> **Who is this for?** Students who are new to Java or programming in general. No prior experience needed.

---

## 📑 Index

1. [What You'll Learn](#-what-youll-learn)
2. [Repository Structure](#-repository-structure)
3. [Prerequisites](#-prerequisites)
4. [Setup Guide](#-setup-guide)
   - [Step 1: Install Java (JDK)](#step-1-install-java-jdk)
   - [Step 2: Install an IDE](#step-2-install-an-ide)
   - [Step 3: Get This Repository](#step-3-get-this-repository)
   - [Step 4: Run Your First Program](#step-4-run-your-first-program)
5. [How to Use This Repo](#-how-to-use-this-repo)
6. [Built With](#-built-with)
7. [Troubleshooting](#-troubleshooting)
8. [Contributing](#-contributing)
9. [License](#-license)
10. [Contact](#-contact)

---

## 📚 What You'll Learn

<!-- Edit this list to match your actual topics. Link each one to its folder. -->

| #   | Topic              | What it covers                                            | Folder                                       |
| --- | ------------------ | --------------------------------------------------------- | -------------------------------------------- |
| 01  | Basics             | Hello World, variables, data types, input/output          | [`01-basics`](src/01-basics)                 |
| 02  | Operators          | Arithmetic, relational, logical, assignment               | [`02-operators`](src/02-operators)           |
| 03  | Control Flow       | `if`/`else`, `switch`, loops (`for`, `while`, `do-while`) | [`03-control-flow`](src/03-control-flow)     |
| 04  | Methods            | Defining methods, parameters, return values, recursion    | [`04-methods`](src/04-methods)               |
| 05  | Arrays & Strings   | 1D/2D arrays, common `String` methods                     | [`05-arrays-strings`](src/05-arrays-strings) |
| 06  | OOP Basics         | Classes, objects, constructors, `this`                    | [`06-oop-basics`](src/06-oop-basics)         |
| 07  | OOP Pillars        | Encapsulation, inheritance, polymorphism, abstraction     | [`07-oop-pillars`](src/07-oop-pillars)       |
| 08  | Exception Handling | `try`/`catch`/`finally`, custom exceptions                | [`08-exceptions`](src/08-exceptions)         |
| 09  | Collections        | `ArrayList`, `HashMap`, `HashSet`, iteration              | [`09-collections`](src/09-collections)       |
| 10  | File Handling      | Reading and writing files                                 | [`10-file-handling`](src/10-file-handling)   |

---

## 🗂 Repository Structure

```
java-for-students/
├── src/
│   ├── 01-basics/
│   ├── 02-operators/
│   ├── ...
│   └── 10-file-handling/
├── exercises/          # Practice problems for each topic
├── .gitignore
├── LICENSE
└── README.md
```

---

## ✅ Prerequisites

- A computer running Windows, macOS, or Linux
- About 2 GB of free disk space
- Basic familiarity with opening folders and using a terminal (we'll guide you)

---

## 🛠 Setup Guide

### Step 1: Install Java (JDK)

This repo uses **JDK 21** (any version 17 or newer will also work).

1. Download the JDK from [Adoptium (Eclipse Temurin)](https://adoptium.net/). It's free.
2. Run the installer and keep the default options.
   - **Windows:** tick **"Set JAVA_HOME variable"** and **"Add to PATH"** if asked.
3. Check that it worked. Open a terminal (Command Prompt on Windows) and run:

   ```bash
   java -version
   javac -version
   ```

   You should see version numbers. If you get "command not found", see [Troubleshooting](#-troubleshooting).

### Step 2: Install an IDE

An IDE is the app you write code in. Pick **one**:

- **[IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/)** (recommended, free)
- **[VS Code](https://code.visualstudio.com/)** + the **Extension Pack for Java**
- **[Eclipse](https://www.eclipse.org/downloads/)**

### Step 3: Get This Repository

**Option A: With Git**

```bash
git clone git remote add origin https://github.com/kalamrohit/Java.git
cd java-for-students
```

**Option B: Without Git**

Click the green **Code** button at the top of this page → **Download ZIP**, then unzip it.

### Step 4: Run Your First Program

**From your IDE:** open the project folder, open `src/01-basics/HelloWorld.java`, and click the green ▶ Run button.

**From the terminal:**

```bash
cd src/01-basics
javac HelloWorld.java
java HelloWorld
```

You should see:

```
Hello, World!
```

🎉 You're all set!

---

## 📖 How to Use This Repo

1. Go through the topics **in order**. Each one builds on the last.
2. **Read** the comments in each file before running it.
3. **Run** the code and check the output.
4. **Change** something and run it again. Breaking things is how you learn!
5. Try the matching problems in the `exercises/` folder.

---

## 🧰 Built With

<!-- Replace with what you actually used. -->

| Tool                    | Version | Purpose                     |
| ----------------------- | ------- | --------------------------- |
| Java (JDK)              | 21      | Programming language        |
| IntelliJ IDEA Community | 2026.x  | Code editor / IDE           |
| Git & GitHub            | —       | Version control and hosting |

---

## 🩺 Troubleshooting

**`java` or `javac` is "not recognized" / "command not found"**
Java isn't on your PATH. Reinstall the JDK and tick "Add to PATH", or restart your terminal (or computer) after installing.

**`Error: Could not find or load main class`**
Make sure you're in the same folder as the file, and run `java HelloWorld`, not `java HelloWorld.java` or `java HelloWorld.class`.

**IDE shows red errors everywhere**
Your IDE may not know which JDK to use. In IntelliJ: **File → Project Structure → SDK** and select your installed JDK.

---

## 🤝 Contributing

Found a mistake or have an improvement? You're welcome to help!

1. Fork this repository
2. Create a branch: `git checkout -b fix-typo`
3. Commit your changes: `git commit -m "Fix typo in loops example"`
4. Push and open a Pull Request

You can also open an [Issue](../../issues) to report a problem or ask a question.

---

## 📄 License

This project is licensed under the **MIT License**. See the [LICENSE](LICENSE) file for details. You're free to use it for learning and teaching.

---

## 📬 Contact

Made by **Rohit Kalam**

- GitHub: [@kalamrohit](https://github.com/kalamrohit)

⭐ If this helped you, consider giving the repo a star!
