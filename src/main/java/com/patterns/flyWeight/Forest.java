package com.patterns.flyWeight;

import java.util.ArrayList;
import java.util.List;

public class Forest {
    private final TreeFactory factory = new TreeFactory();
    List<TreePlacement> trees  = new ArrayList<>();

    public void addTree(String name , String texture , String color,int x, int y){

        Tree tree = factory.getTree(name,texture,color);

        TreePlacement placement = new TreePlacement(tree,x,y);

        trees.add(placement);
    }

    public void renderForest(){
        for(TreePlacement tree : trees){
            tree.render();
        }
    }

}
