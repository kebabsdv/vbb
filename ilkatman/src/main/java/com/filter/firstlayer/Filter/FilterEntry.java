package com.filter.firstlayer.Filter;

import java.util.List;
public class FilterEntry {
    private final FilterMethod method;
    private final List<String> words;
    public FilterEntry(FilterMethod method, List<String> words) {
        this.method = method;
        this.words = words;
    }
    public FilterMethod getMethod() { return method; }
    public List<String> getWords() { return words; }
}