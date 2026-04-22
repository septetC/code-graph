# 2026-04-22 更新日志

## 项目：code-graph

### 修改内容

1. **修复了 code-graph-admin 项目的依赖问题**：
   - 移除了不存在的 `com.rqx:code-graph-redis` 依赖
   - 添加了 `spring-boot-starter-validation` 依赖，解决了 `NotBlank` 注解无法解析的问题
   - 添加了 `code-common-base` 依赖，解决了 `Response` 和 `BusinessException` 无法解析的问题

2. **修复了 code-graph-scanner 项目的配置问题**：
   - 修正了 groupId 的拼写错误，从 `com.qrx.sanner` 改为 `com.qrx.scanner`

3. **成功构建了 code-graph 项目及其子项目**：
   - 解决了依赖问题
   - 成功编译并安装了所有模块到本地 Maven 仓库

### 验证结果

- 构建成功：`mvn clean install` 命令执行成功
- 所有模块编译通过，无错误
