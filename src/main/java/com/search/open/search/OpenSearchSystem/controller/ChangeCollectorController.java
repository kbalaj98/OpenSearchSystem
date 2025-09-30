package com.search.open.search.OpenSearchSystem.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@CrossOrigin("*")
@RestController
public class ChangeCollectorController
{

    Logger logger = LoggerFactory.getLogger(ChangeCollectorController.class);

    @PostMapping({"/changecollector","/searchtestchangecollector"})
    public ResponseEntity changeCollections(@RequestParam("bulkChgArr") String bulkPushAction)
    {
        if(bulkPushAction!=null && !bulkPushAction.isEmpty())
        {
            logger.info("Indexing data into opensearch... ");

            byte[] decodedBytes = Base64.getUrlDecoder().decode(bulkPushAction);
            bulkPushAction = new String(decodedBytes, StandardCharsets.UTF_8);

            logger.info(bulkPushAction);

            return new ResponseEntity<>(HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

}
