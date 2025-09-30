package com.search.open.search.OpenSearchSystem.services;

import org.opensearch.action.index.IndexRequest;
import org.opensearch.action.index.IndexResponse;
import org.opensearch.client.RequestOptions;
import org.opensearch.client.RestHighLevelClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class OpenSearchIndex
{
    RestHighLevelClient client;

    public OpenSearchIndex(@Autowired RestHighLevelClient client)
    {
        this.client = client;
    }

    public void indexData() throws IOException
    {
        Map<String ,Object> jsonMap = new HashMap<>();
        jsonMap.put("title","desk");
        jsonMap.put("content","Spring boot data");
        jsonMap.put("timestamp",System.currentTimeMillis());

        IndexRequest request = new IndexRequest("newimplone_11111")
                .id("1").source(jsonMap);

        IndexResponse  response = client.index(request, RequestOptions.DEFAULT);
        System.out.println("response index id :: "+response.getId());

    }

    public void createIndex(String storeName)
    {

    }

}
