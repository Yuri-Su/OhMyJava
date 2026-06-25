#!/bin/bash

# Pre-build hook: 确保使用 Java 25
# 在执行 Maven 或 Java 命令前自动切换到项目要求的 Java 版本

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 项目要求的 Java 版本
REQUIRED_JAVA_VERSION="25.0.2-zulu"

# 检查 SDKMAN 是否已安装
check_sdkman() {
    if [ -z "$SDKMAN_DIR" ]; then
        echo -e "${RED}错误: SDKMAN 未安装或未初始化${NC}"
        echo "请先安装 SDKMAN: curl -s 'https://get.sdkman.io' | bash"
        exit 1
    fi
}

# 获取当前 Java 版本
get_current_java_version() {
    if command -v java &> /dev/null; then
        # 从 java -version 输出中提取版本信息
        java -version 2>&1 | head -n 1 | awk -F '"' '{print $2}'
    else
        echo "未安装"
    fi
}

# 检查是否需要切换版本
need_switch() {
    local current_version=$(get_current_java_version)
    local current_sdkman=$(sdk current java 2>/dev/null | grep -o '[0-9]*\.[0-9]*\.[0-9]*-[a-z]*' || echo "unknown")

    # 如果 SDKMAN 当前版本不是目标版本，则需要切换
    if [ "$current_sdkman" != "$REQUIRED_JAVA_VERSION" ]; then
        return 0  # 需要切换
    else
        return 1  # 不需要切换
    fi
}

# 切换 Java 版本
switch_java_version() {
    echo -e "${YELLOW}正在切换 Java 版本...${NC}"

    # 使用 SDKMAN 切换版本
    sdk use java "$REQUIRED_JAVA_VERSION"

    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ 已切换到 Java $REQUIRED_JAVA_VERSION${NC}"
    else
        echo -e "${RED}✗ 切换 Java 版本失败${NC}"
        echo "请手动执行: sdk use java $REQUIRED_JAVA_VERSION"
        exit 1
    fi
}

# 主函数
main() {
    # 初始化 SDKMAN（总是初始化以确保 sdk 命令可用）
    if [ -n "$SDKMAN_DIR" ] && [ -f "$SDKMAN_DIR/bin/sdkman-init.sh" ]; then
        source "$SDKMAN_DIR/bin/sdkman-init.sh"
    elif [ -f "$HOME/.sdkman/bin/sdkman-init.sh" ]; then
        source "$HOME/.sdkman/bin/sdkman-init.sh"
    else
        echo -e "${RED}找不到 SDKMAN 初始化脚本${NC}"
        exit 1
    fi

    # 检查 SDKMAN
    check_sdkman

    # 检查是否需要切换
    if need_switch; then
        echo -e "${YELLOW}检测到 Java 版本不符合项目要求${NC}"
        echo -e "项目要求: ${GREEN}$REQUIRED_JAVA_VERSION${NC}"
        echo -e "当前版本: ${RED}$(sdk current java 2>/dev/null | grep -o '[0-9]*\.[0-9]*\.[0-9]*-[a-z]*' || echo 'unknown')${NC}"
        echo ""

        # 切换版本
        switch_java_version
        echo ""
    else
        echo -e "${GREEN}✓ Java 版本已正确: $REQUIRED_JAVA_VERSION${NC}"
    fi
}

# 如果直接运行此脚本（非 source），则执行主函数
if [[ "${BASH_SOURCE[0]}" == "${0}" ]]; then
    main
else
    # 如果被 source，则自动执行主函数
    main
fi
