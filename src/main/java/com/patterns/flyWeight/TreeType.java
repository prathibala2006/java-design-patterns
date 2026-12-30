package com.patterns.flyWeight;

public class TreeType  implements Tree {

    private final String name ;
    private final String texture;
    private final String colour;


    public TreeType(String name, String texture, String colour) {
        this.name = name;
        this.texture = texture;
        this.colour = colour;
    }


    @Override
    public void render(int x, int y) {
        System.out.println(name + "at (" + x +"," + y +")");
    }
}
