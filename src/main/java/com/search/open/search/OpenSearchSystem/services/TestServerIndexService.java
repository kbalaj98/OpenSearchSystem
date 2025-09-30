package com.search.open.search.OpenSearchSystem.services;

import com.adventnet.zoho.search.aggregation.AggregationTestData;
import com.adventnet.zoho.search.aggregation.generator.AggregationTestDataGenerator;
import com.adventnet.zoho.search.newimplservice.DocInfoObject;
import org.opensearch.action.index.IndexRequest;
import org.opensearch.action.index.IndexResponse;
import org.opensearch.client.RequestOptions;
import org.opensearch.client.RestHighLevelClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class TestServerIndexService
{
    Logger logger = LoggerFactory.getLogger(TestServerIndexService.class);

    @Autowired
    RestHighLevelClient client;
    AggregationTestDataGenerator aggregationTestDataGenerator;


    public  void setAggregationTestDataGenerator(AggregationTestDataGenerator testDataGenerator)
    {
        this.aggregationTestDataGenerator = testDataGenerator;
    }

    public void createIndex(String storeName)
    {
       List<AggregationTestData> aggTestCases =  aggregationTestDataGenerator.generate(storeName);

        for(AggregationTestData testCase:aggTestCases) {
            logger.info("going  create aggregation index for ::" + testCase.getDesc());

            List<DocInfoObject> docInfoList = testCase.getDocsToIndex();

            if (!docInfoList.isEmpty())
            {
                createIndex(storeName, docInfoList);
            }
        }
    }

    public void createIndex(String storeName,List<DocInfoObject> docInfoList)
    {
        IndexRequest request = new IndexRequest(storeName);

        for(int i = 0; i < docInfoList.size(); i++)
        {
            DocInfoObject docInfoObj = docInfoList.get(i);
            processDocInfoObject(storeName,docInfoObj);

            //HashMap pkmap = docInfoObj.getPkMap();

            HashMap changeMap = docInfoObj.getChangeMap();

            request.id(docInfoObj.getEntity_id()).source(changeMap);

            try
            {
                IndexResponse response = client.index(request, RequestOptions.DEFAULT);

                logger.info("Indexed "+response.getId());
            }
            catch (Exception e)
            {
                logger.error("Index failed "+docInfoObj.getEntity_id());
            }
        }
    }

    private void processDocInfoObject(String storeName, DocInfoObject docInfoObject)
    {
        if (docInfoObject.getZsoid() == null || docInfoObject.getZsoid().equals(""))
        {
            docInfoObject.setZsoid(storeName);
        }

        docInfoObject.addToChangeMap("CREATEDTIME", "" + System.currentTimeMillis());

        if(!docInfoObject.getChangeMap().containsKey("MODIFIEDTIME"))
        {
            docInfoObject.addToChangeMap("MODIFIEDTIME", "" + System.currentTimeMillis());
        }
    }
}
