package com.table.codeskeletongenerator.controller;

import com.table.codeskeletongenerator.service.TableApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/generateSkeleton")
public class TableApiController {

    @Autowired
    TableApiService tableApiService;

    @GetMapping
    public String generateCode(@RequestParam String tableName) {
        return tableApiService.generateCode(tableName);
    }
}
