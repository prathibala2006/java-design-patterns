package com.patterns.flyWeight;

import java.util.HashMap;
import java.util.Map;

public class TreeFactory {
    Map<String,Tree> trees = new HashMap<>();

    public Tree getTree(String name,String texture,String color){
        String key = name+"-"+texture+"-"+color;
        return  trees.computeIfAbsent(key,k-> new TreeType(name,texture,color));
    }

}
