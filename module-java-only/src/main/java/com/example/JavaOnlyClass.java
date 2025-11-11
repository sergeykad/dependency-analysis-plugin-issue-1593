package com.example;

import com.google.common.collect.ImmutableList;

public class JavaOnlyClass {
    public ImmutableList<String> getItems() {
        return ImmutableList.of("item1", "item2");
    }
}