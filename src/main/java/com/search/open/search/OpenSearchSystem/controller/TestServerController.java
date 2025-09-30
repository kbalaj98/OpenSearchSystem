package com.search.open.search.OpenSearchSystem.controller;

import com.adventnet.zoho.search.aggregation.TestDataGeneratorFactory;
import com.search.open.search.OpenSearchSystem.services.TestServerIndexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestServerController
{
    @Autowired
    TestServerIndexService service;

    @Autowired
    TestDataGeneratorFactory factory;

    @GetMapping("/opensearch/index/create")
    public ResponseEntity createAggIndex(@RequestParam("index") String storeName)
    {
        service.setAggregationTestDataGenerator(factory.getTestCaseGenerator("NUMERIC"));
        service.createIndex(storeName);

        service.setAggregationTestDataGenerator(factory.getTestCaseGenerator("GROUPBY"));
        service.createIndex(storeName);

        return new ResponseEntity<>(HttpStatus.OK);
    }
}
