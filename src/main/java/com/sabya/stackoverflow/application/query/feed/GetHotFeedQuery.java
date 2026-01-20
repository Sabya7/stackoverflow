package com.sabya.stackoverflow.application.query.feed;

import lombok.Data;

@Data
public class GetHotFeedQuery {
    private String sort;
    private Integer page;
    private Integer size;
}