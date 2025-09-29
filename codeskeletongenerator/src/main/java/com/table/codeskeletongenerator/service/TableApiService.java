package com.table.codeskeletongenerator.service;

import org.springframework.stereotype.Service;

@Service
public class TableApiService {

    public String generateCode(String tableName) {
        return """
                @Entity
                @TableName(name = "#tableName")
                @Data
                public class #tableName {
                    @Id
                    private String id;
                }""";
    }
}
