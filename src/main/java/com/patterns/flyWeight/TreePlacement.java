package com.patterns.flyWeight;

public class TreePlacement {

    private final Tree tree;
    private final int x;
    private final int y;

    public TreePlacement(Tree tree, int x, int y) {
        this.tree = tree;
        this.x = x;
        this.y = y;
    }

    public void render(){
        tree.render(x,y);
    }
}
