package com.example.demo.service;

import com.example.demo.dto.RagRequestDTO;
import org.springframework.ai.embedding.EmbeddingResponse;

/**
 * @author ytl
 * @date 2026/6/30 16:35
 * @description TODO
 */
public interface RagService {

    String ask(RagRequestDTO dto);

    EmbeddingResponse getEmbedding(String text);

    String search(RagRequestDTO dto);

    Boolean loadDocuments();
}