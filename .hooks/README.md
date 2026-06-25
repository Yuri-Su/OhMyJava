# Hooks 目录

本目录包含项目构建和运行时的自动化钩子脚本。

## 功能说明

这些钩子脚本会在执行 Maven 或 Java 命令前，自动检查并切换到项目要求的 Java 25 版本。

## 文件说明

- `pre-build.sh` - 预构建钩子，检查并切换 Java 版本
- `mvn-wrapper.sh` - Maven 命令包装器
- `java-wrapper.sh` - Java 命令包装器

## 使用方法

### 方法 1: 使用包装器脚本（推荐）

```bash
# 编译项目
./.hooks/mvn-wrapper.sh clean install -DskipTests

# 运行测试
./.hooks/mvn-wrapper.sh test -pl ohmyjava-service

# 启动 Java 应用
./.hooks/java-wrapper.sh -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar
```

### 方法 2: 直接运行 pre-build hook

```bash
# 先执行 hook 切换版本
source ./.hooks/pre-build.sh

# 然后执行 Maven 或 Java 命令
mvn clean install -DskipTests
java -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar
```

### 方法 3: 设置 Shell 别名

在 `~/.zshrc` 或 `~/.bashrc` 中添加：

```bash
# OhMyJava 项目别名
alias mvn-ohmyjava='cd /Volumes/Workspace/Projects/JavaProjects/OhMyJava && ./.hooks/mvn-wrapper.sh'
alias java-ohmyjava='cd /Volumes/Workspace/Projects/JavaProjects/OhMyJava && ./.hooks/java-wrapper.sh'
```

然后使用：

```bash
mvn-ohmyjava clean install -DskipTests
java-ohmyjava -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar
```

## Hook 行为

1. 检查 SDKMAN 是否已安装
2. 获取当前 Java 版本
3. 如果不是项目要求的 25.0.2-zulu，自动切换
4. 显示切换状态信息
5. 执行原始命令

## 自定义

如需修改项目要求的 Java 版本，编辑 `pre-build.sh` 中的 `REQUIRED_JAVA_VERSION` 变量。

## 故障排除

如果 hook 执行失败：

1. 确保 SDKMAN 已安装并初始化
2. 确保 Java 25 已安装：`sdk install java 25.0.2-zulu`
3. 手动切换版本：`sdk use java 25.0.2-zulu`
4. 检查脚本权限：`chmod +x .hooks/*.sh`
