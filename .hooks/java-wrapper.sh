#!/bin/bash

# Java wrapper: 自动切换 Java 版本后执行 Java 命令
# 使用方法: ./java-wrapper.sh [java-arguments]

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(dirname "$SCRIPT_DIR")"

# source pre-build hook（在当前 shell 中执行，确保环境变量生效）
source "$SCRIPT_DIR/pre-build.sh"

if [ $? -ne 0 ]; then
    echo "Pre-build hook 执行失败，中止执行"
    exit 1
fi

# 执行 Java 命令
echo ""
echo "执行 Java 命令: java $@"
echo "----------------------------------------"
java "$@"
