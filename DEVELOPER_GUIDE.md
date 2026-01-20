# 🛠 Developer Guide - EvoEasyDSA

Welcome to the internal engineering guide for **EvoEasyDSA**, created by **Daksha Dubey**. This document explains the architecture, design philosophy, and how to extend the SDK.

## 🏗 System Architecture

EvoEasyDSA is built on a **Layered & Decoupled Architecture**:

```mermaid
graph TD
    A[EasyDSA Facade] --> B[ExecutionEngine]
    A --> C[SolveEngine]
    A --> D[AutoSelector]
    
    C --> E[ProblemRegistry]
    E --> F[Algorithm Classes]
    
    F --> G[StepTracer]
    F --> H[Evo Structures]
    
    B --> I[VisualizerFactory]
    I --> J[ASCII Visualizers]
```

### Core Components
1. **`api.EasyDSA`**: The only public entry point. It delegates to internal engines.
2. **`core.SolveEngine`**: Orchestrates the execution of LeetCode solution classes.
3. **`core.ProblemRegistry`**: A thread-safe registry (`ConcurrentHashMap`) mapping human-language strings to algorithm classes.
4. **`explain.StepTracer`**: A lightweight state capturer used to record algorithm internals without impacting performance in non-explain modes.

## ➕ How to Add a New Algorithm

To add a new problem (e.g., "Median of Two Sorted Arrays"):

1. **Create the Algorithm Class**:
   Create a class in the appropriate package (e.g., `algorithms.array`) that implements a `solve(Object[] inputs)` method.
   ```java
   public class MedianAlgorithm {
       public LeetSolution solve(Object[] inputs) {
           // logic here
       }
   }
   ```

2. **Register the Class**:
   Add it to the static initializer of `com.evofu.evodsa.core.ProblemRegistry`:
   ```java
   register("median arrays", MedianAlgorithm.class);
   ```

3. **Add Steps (Optional)**:
   Use `solution.addStep(...)` within your algorithm to enable `explainSolve()`.

## 🧠 Design Philosophy
- **Zero Reflection in Hot Paths**: Registries are pre-populated or cached to avoid repeated reflective lookups.
- **Thread-Safety**: All registries and engines are stateless or use concurrent primitives.
- **Human-First API**: Using `CommandNormalizer` to handle variations like "Two Sum", "two-sum", or "TWO_SUM" automatically.

## 🧪 Testing
- Run `mvn test` to execute the JUnit 5 suite.
- Ensure 90%+ coverage for all new algorithms.

---
Created by **Daksha Dubey** © 2026.
