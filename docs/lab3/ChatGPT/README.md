# 实验三：ChatGPT 独立测试组

## 测试目标

- 程序1：MC/DC 覆盖测试。
- 程序2：基本路径测试。
- 统一 package：`com.example.lab3`。
- JUnit 源代码采用 JUnit 5 / Jupiter API。

## 目录结构

- `src/main/java`：两个被测程序。
- `src/test/java`：两份 JUnit 5 测试类，共 11 个测试方法。
- `analysis`：覆盖准则、CFG、环形复杂度、独立路径分析。
- `test-cases`：测试用例表与预期结果。
- `diagrams`：DOT 源文件及 PNG 控制流图。
- `verification`：不依赖 JUnit 的独立 Java 功能核验器。
- `evidence`：实际编译/执行日志、环境信息和 SHA-256。
- `prompts`：ChatGPT 测试任务记录。
- `report`：完整 Word 实验报告。
- `comparison`：四种方法对比记录模板。

## 在本环境中已完成的验证

本执行容器具备 OpenJDK 21.0.12 和 javac 21.0.12，但没有 Maven 可执行程序，也没有 JUnit 依赖缓存。因此：

1. 两个被测类和独立 Java 验证器已用 javac 编译。
2. 独立验证器实际执行了 11 组输入。
3. 11 组输入的实际返回值均与手工推导的预期值一致。
4. 这不是 JUnit 框架执行结果，不能表述为“JUnit 11/11 已通过”。
5. 两份 JUnit 5 测试类已提供，需在配置了 Maven/JUnit 5 的环境运行。

## 在 VS Code / Maven 中执行 JUnit

确保当前项目 pom.xml 配置 JUnit Jupiter 5，然后在项目根目录执行：

```bash
mvn -Dtest=Program1Test test
mvn -Dtest=Program2Test test
mvn clean test
```

若你将本压缩包作为独立 Maven 项目打开，包内 pom.xml 使用 JUnit Jupiter 5.12.2 和 Java 21。

## 运行独立 Java 核验器

Windows：

```bat
verification\run-verification.bat
```

Linux/macOS：

```bash
bash verification/run-verification.sh
```

## 重要限制

本包是根据实验题目中提供的两个程序源码建立的独立测试项目，不是你本地 `software-testing` 仓库的完整副本。未收到你本地 pom.xml 的实际内容，因此没有覆盖或修改你现有 Maven 配置。未修改业务逻辑。
