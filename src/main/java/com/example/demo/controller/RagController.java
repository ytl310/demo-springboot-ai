package com.example.demo.controller;

import com.example.demo.dto.RagRequestDTO;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.RagService;

/**
 * @author ytl
 * @date 2026/6/30 16:35
 * @description TODO
 */
@RestController
public class RagController {

    private final RagService ragService;

    //注入的地方还是要使用标识来区分哪一个模型的，这里使用@Qualifier
    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody RagRequestDTO dto) {
        return ragService.ask(dto);
    }

    @GetMapping("/embed")
    public EmbeddingResponse getEmbedding(@RequestParam String text) {
        return ragService.getEmbedding(text);
    }

    // 或者返回检索到的文档及其向量
    @PostMapping("/search")
    public String search(@RequestBody RagRequestDTO dto) {
        return ragService.search(dto);
    }

    @PostMapping("/load")
    public Boolean loadDocuments() {
        return ragService.loadDocuments();
    }

}
