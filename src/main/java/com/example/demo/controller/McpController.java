package com.example.demo.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class McpController {
// 用 my-mcp-server 的新增接口工具，新增一条数据，内容是测试
    @McpTool(description = "新增接口工具")
    public void mcpTest1(@McpToolParam(description = "通过mcp新增数据") String param) {
        log.info("新增数据开始:{}",param);
    }
    
    @McpTool(description = "删除接口工具")
    public void mcpTest2(@McpToolParam(description = "通过mcp删除数据") String param) {
        log.info("删除数据开始:{}",param);
    }

}
