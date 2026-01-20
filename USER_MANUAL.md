# 📖 User Lab Manual - EvoEasyDSA

Welcome to the **EvoEasyDSA** Lab Manual. This guide will help you master Data Structures and Algorithms using the SDK created by **Daksha Dubey**.

## 🚀 Getting Started

EvoEasyDSA turns complex DSA logic into simple, human-readable commands.

### 1. Solving LeetCode Problems
You don't need to worry about input parsing or boilerplate. Just ask `EasyDSA` to solve it.

```java
// Two Sum
int[] nums = {2, 7, 11, 15};
LeetSolution res = EasyDSA.solve("two sum", nums, 9);
System.out.println("Indices: " + res.getResult());
```

### 2. The Power of "Explain"
Stuck on a problem? Use the `explain` mode to see how the algorithm thinks, step-by-step.

```java
// Logic tracing for Coin Change
EasyDSA.explainSolve("coin change", new int[]{1, 2, 5}, 11);
```

### 3. Beautiful Visualizations
Visualize Trees, Graphs, and Arrays directly in your console.

```java
EvoTree tree = EasyDSA.tree(1, 2, 3, 4, 5);
EasyDSA.show(tree);
```

**Output:**
```text
    1
   / \
  2   3
 / \
4   5
```

## 🛠 Supported Commands

| Category | Command Examples |
| :--- | :--- |
| **Arrays** | `two sum`, `max subarray`, `merge intervals`, `3sum` |
| **DP** | `coin change`, `climbing stairs`, `house robber`, `word break` |
| **Graphs** | `number of islands`, `course schedule` |
| **Trees** | `level order`, `lca` |
| **Strings** | `longest substring`, `valid anagram`, `longest palindrome` |
| **Misc** | `n queens`, `kth largest`, `single number`, `valid parentheses` |

---
Designed for excellence by **Daksha Dubey**.
