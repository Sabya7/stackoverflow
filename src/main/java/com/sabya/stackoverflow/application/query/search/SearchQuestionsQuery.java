package com.sabya.stackoverflow.application.query.search;

import lombok.Data;

import java.util.List;

@Data
public class SearchQuestionsQuery {
    private String query;
    private List<String> tags;
    private String sort;
    private Integer page;
    private Integer size;
}