package com.nexacorp.ai.lifecycle.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class KnowledgeRequest {
    private final SourceType sourceType;
    private final String name;
}
