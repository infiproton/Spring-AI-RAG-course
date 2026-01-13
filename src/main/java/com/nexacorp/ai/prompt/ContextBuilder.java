package com.nexacorp.ai.prompt;

import com.nexacorp.ai.chunking.model.Chunk;
import com.nexacorp.ai.prompt.model.PromptContext;
import com.nexacorp.ai.retrieval.model.RetrievalResult;

public class ContextBuilder {

    public PromptContext build(RetrievalResult retrievalResult) {
        StringBuilder sb = new StringBuilder();

        int index = 1;
        for (Chunk chunk : retrievalResult.getChunks()) {
            sb.append("Context ").append(index++).append(":\n");
            sb.append(chunk.getContent());
            sb.append("\n\n");
        }

        return new PromptContext(sb.toString().trim());
    }
}
