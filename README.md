# Spring AI / MCP 实践项目

基于 Spring AI 的大模型应用开发实践仓库，重点探索 MCP（Model Context Protocol）工具调用的客户端与服务端实现，为企业级 AI 应用落地做技术验证。

## 模块说明

| 模块 | 说明 |
| --- | --- |
| `mcp-client-demo` | MCP 客户端示例：连接工具服务、发现工具并由大模型自动调用 |
| `mcp-sse-server-demo` | MCP 服务端示例（SSE 传输）：对外暴露可被 AI 调用的工具 |
| `mcp-stdio-server-demo` | MCP 服务端示例（STDIO 传输）：本地进程方式接入 |

## 技术栈

- Java、Spring Boot、Spring AI
- MCP（Model Context Protocol）：工具定义、注册与调用链路
- 大模型接入、提示词编排、RAG 检索增强

## 实践背景

相关技术已在真实企业项目中落地：在南方电网输电运维项目中，独立交付了基于 Spring Boot + Spring AI 的达梦数据库只读智能问数 MCP 服务（7 个工具），并将 5 类 MCP 工具接入 Dify 平台，支撑自然语言问数与运维数据查询场景。

## 作者

田永君 — Java 开发工程师（AI 应用方向）
