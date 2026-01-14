package com.nexacorp.ai.lifecycle;

import com.nexacorp.ai.lifecycle.model.KnowledgeRequest;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeLifecycleService {

    public void ingest(KnowledgeRequest request) {

        String identity = KnowledgeIdentity.from(request);

        // TODO: to be implemented
    }

    public void delete(KnowledgeRequest request) {

        String identity = KnowledgeIdentity.from(request);

        // TODO: to be implemented

    }

}
