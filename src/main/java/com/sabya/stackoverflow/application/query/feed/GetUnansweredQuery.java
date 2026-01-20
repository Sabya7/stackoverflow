package com.sabya.stackoverflow.application.query.feed;

import lombok.Data;

@Data
public class GetUnansweredQuery {
    private Integer page;
    private Integer size;
}