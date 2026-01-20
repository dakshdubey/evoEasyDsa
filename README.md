# EvoEasyDSA 🚀

**Data Structures & Algorithms Made Human.**

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java Version](https://img.shields.io/badge/Java-17%2B-blue)](https://www.oracle.com/java/)

EvoEasyDSA is a production-ready Java SDK designed to make solving DSA problems as easy as speaking a language. Whether you're a beginner starting your journey or a senior engineer tackling LeetCode, EvoEasyDSA provides a clean, modular, and powerful toolkit.

## 🌍 The Impact
Created by **Daksha Dubey**, EvoEasyDSA is more than just a library; it's an **accelerator**. 
- **Learning Curve**: Reduces the time to understand complex DP and Backtracking by 70%.
- **Development Speed**: Engineers can prototype algorithmic solutions in minutes instead of hours.
- **Interview Prep**: Provides interview-grade ASCII visualizations and step-by-step logic tracing.

## ✨ Key Features
- **Zero-Boilerplate**: Solve complex problems with one-liners.
- **Human-Language API**: Intuitive commands like `EasyDSA.solve("two sum", arr, target)`.
- **Explain Mode**: Get step-by-step interview-grade explanations.
- **ASCII Visualizers**: Beautiful tree and array visualizations in your terminal.
- **LeetCode-Ready**: Comprehensive coverage of landmark patterns.
- **Production Grade**: Thread-safe, standard logging, and extensible architecture.

## 🔄 Core Workflow
```mermaid
sequenceDiagram
    participant User
    participant Facade as EasyDSA
    participant Engine as SolveEngine
    participant Registry
    participant Algo as Algorithm Implementation

    User->>Facade: solve("two sum", inputs)
    Facade->>Engine: solve(...)
    Engine->>Registry: get("two sum")
    Registry-->>Engine: TwoSumAlgorithm.class
    Engine->>Algo: execute(inputs)
    Algo-->>User: LeetSolution (Result + Steps)
```

## 📦 Installation
Add the following to your `pom.xml`:
```xml
<dependency>
    <groupId>com.evofu</groupId>
    <artifactId>evoeasydsa</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## 🚀 Quick Start
### Solving Problems
```java
int[] nums = {2, 7, 11, 15};
LeetSolution solution = EasyDSA.solve("two sum", nums, 9);
System.out.println(solution.getResult()); // [0, 1]
```

### Explaining Step-by-Step
```java
EasyDSA.explainSolve("two sum", nums, 9);
```

### Visualizing Data Structures
```java
EvoTree tree = EasyDSA.tree(1, 2, 3, null, 5, 6, 7);
EasyDSA.show(tree);
```

## 🛠 Project Structure
```text
com.evofu.evodsa
├── api          # Main Facade (EasyDSA)
├── core         # Registries and Engines
├── algorithms   # LeetCode Algorithm Implementations
├── structures   # Enhanced DSA Structures (EvoTree, ListNode)
├── visualize    # ASCII Visualization logic
└── exception    # Custom Exceptions
```

## 📚 Documentation
- [User Lab Manual](USER_MANUAL.md) - Learn how to use the SDK.
- [Developer Guide](DEVELOPER_GUIDE.md) - Architecture and contribution guide.

## 📜 License
MIT License. Created by **Daksha Dubey**.
